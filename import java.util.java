import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter first number: ");
        float a = scanner.nextInt();
        
        System.out.print("Enter second number: ");
        float b = scanner.nextInt();
        
        System.out.println("Sum: " + (a + b));
        scanner.close();
    }
}