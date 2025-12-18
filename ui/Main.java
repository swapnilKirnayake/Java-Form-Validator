package ui;

import model.UserForm;
import service.ValidatorService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Name : ");
        String name = sc.nextLine().trim();

        System.out.println("Email : ");
        String email = sc.nextLine().trim();

        System.out.println("Phone : ");
        String phone = sc.nextLine().trim();

        System.out.println("Password : ");
        String password = sc.nextLine().trim();

        UserForm form = new UserForm(name, email, phone, password);
        System.out.println(ValidatorService.validate(form));

        sc.close();

    }
}
