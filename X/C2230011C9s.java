package X;

import android.app.Notification;
import android.app.Person;

/* renamed from: X.1C9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2230011C9s {
    public static Notification.MessagingStyle LIZ(Person person) {
        return new Notification.MessagingStyle(person);
    }

    public static Notification.MessagingStyle LIZIZ(Notification.MessagingStyle messagingStyle, boolean z) {
        return messagingStyle.setGroupConversation(z);
    }
}
