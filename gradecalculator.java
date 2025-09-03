import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Student Grade Calculator =====");

        // Take input for number of subjects
        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        int[] marks = new int[subjects];
        int total = 0;

        // Take marks input
        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + " (out of 100): ");
            marks[i] = sc.nextInt();

            // Validation: check valid marks
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("❌ Invalid marks entered. Please enter between 0 - 100.");
                return; // Exit program if invalid marks
            }

            total += marks[i];
        }

        // Calculate average and percentage
        double average = (double) total / subjects;
        double percentage = (total * 100.0) / (subjects * 100);

        // Determine grade
        String grade;
        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display results
        System.out.println("\n===== Result =====");
        System.out.println("Total Marks : " + total + " / " + (subjects * 100));
        System.out.println("Average     : " + String.format("%.2f", average));
        System.out.println("Percentage  : " + String.format("%.2f", percentage) + "%");
        System.out.println("Grade       : " + grade);

        sc.close();
    }
}