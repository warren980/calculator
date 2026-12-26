//Simple calculator — addition, subtraction, multiplication and division.
import java.util.Scanner;
public class calculator {
    static void main(String[] args){ 
        Scanner scanner= new Scanner(System.in); 

        System.out.println("please choose a mathod ");
        System.out.print("1 for addition ,  ");
        System.out.print("2 for subtraction");
        System.out.print("3 for multiplication");
        System.out.print("and 4 for division ");
        
        int firstAnswer = scanner.nextInt();

        //addition
        if (firstAnswer == 1) {  

            System.out.print("enter a numbers for addition...");
            int num1 = scanner.nextInt();
            System.out.print("enter a second number....");
            int num2 = scanner.nextInt();

            System.out.print(num1 + num2);
            }

        // subtraction    
        if (firstAnswer == 2) {

            System.out.print("enter a numbers for subtraction...");
            int num3 = scanner.nextInt();
            System.out.print("enter a second number....");
            int num4 = scanner.nextInt();

            System.out.print(num3 - num4);            
            
            }    

        // multiplication    
        if (firstAnswer == 3) {

            System.out.print("enter a numbers for multiplication...");
            int num5 = scanner.nextInt();
            System.out.print("enter a second number....");
            int num6 = scanner.nextInt();

            System.out.print(num5 * num6);
            }
        //division    
        if (firstAnswer == 4) {

            System.out.print("enter a numbers for addition...");
            int num7 = scanner.nextInt();
            System.out.print("enter a second number....");
            int num8 = scanner.nextInt();

            if (num7 == 0) {
                System.out.println("Cannot divide by zero!");
            }

            else {System.out.print(num7 / num8);
            }        

        scanner.close();
            
        }    

    }
}
