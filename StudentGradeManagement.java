import java.util.Scanner;

public class StudentGradeManagement {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] studentNames = new String[5];
        int[][] grades = new int[5][3]; // 5 students, 3 subjects

        // Step 1: Enter student names and grades
        System.out.println("Enter names of 5 students:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();
        }

        System.out.println("\nEnter grades for each student (3 subjects):");
        for (int i = 0; i < 5; i++) {
            System.out.println("Grades for " + studentNames[i] + ":");
            for (int j = 0; j < 3; j++) {
                System.out.print("Subject " + (j + 1) + " (0-100): ");
                while (true) {
                    try {
                        int grade = scanner.nextInt();
                        scanner.nextLine(); // consume newline
                        if (grade >= 0 && grade <= 100) {
                            grades[i][j] = grade;
                            break;
                        } else {
                            System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.nextLine();
                    }
                }
            }
        }

        // Main Menu
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- All Students ---");
                    for (int i = 0; i < 5; i++) {
                        System.out.println((i + 1) + ". " + studentNames[i]);
                    }
                    break;

                case 2:
                    System.out.println("\n--- Grades ---");
                    for (int i = 0; i < 5; i++) {
                        System.out.print(studentNames[i] + ": ");
                        for (int j = 0; j < 3; j++) {
                            System.out.print(grades[i][j] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.print("Enter student name to search: ");
                    String searchName = scanner.nextLine();
                    boolean found = false;
                    for (int i = 0; i < 5; i++) {
                        if (studentNames[i].equalsIgnoreCase(searchName)) {
                            System.out.println("\n--- " + studentNames[i] + " Grades ---");
                            for (int j = 0; j < 3; j++) {
                                System.out.print("Subject " + (j + 1) + ": " + grades[i][j] + " ");
                            }
                            System.out.println();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    int passedCount = 0;
                    for (int i = 0; i < 5; i++) {
                        boolean passed = false;
                        for (int j = 0; j < 3; j++) {
                            if (grades[i][j] >= 50) {
                                passed = true;
                                break;
                            }
                        }
                        if (passed) passedCount++;
                    }
                    System.out.println("Number of passed students: " + passedCount);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
