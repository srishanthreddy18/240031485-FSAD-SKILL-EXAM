package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // Insert Record
        Payment p = new Payment(1,"OnlinePayment","10-03-2026","Success");
        session.save(p);

        tx.commit();

        System.out.println("Record Inserted");

        // Delete using HQL Named Parameter

        Transaction tx2 = session.beginTransaction();

        Query q = session.createQuery("delete from Payment where id = :pid");
        q.setParameter("pid",1);

        int result = q.executeUpdate();

        tx2.commit();

        System.out.println("Record Deleted : " + result);

        session.close();
        sf.close();
    }
}