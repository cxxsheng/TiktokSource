package X;

import android.app.Notification;
import android.app.Person;
import android.os.Parcelable;

/* renamed from: X.1C9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2229901C9h {
    public static Parcelable LIZIZ(Person person) {
        return person;
    }

    public static Notification.Builder LIZ(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }
}
