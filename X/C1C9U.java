package X;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Bundle;

/* renamed from: X.1C9U, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C9U {
    public static boolean LIZ(RemoteInput remoteInput) {
        return remoteInput.getAllowFreeFormInput();
    }

    public static CharSequence[] LIZIZ(RemoteInput remoteInput) {
        return remoteInput.getChoices();
    }

    public static Bundle LIZJ(Notification.Action action) {
        return action.getExtras();
    }

    public static Bundle LIZLLL(RemoteInput remoteInput) {
        return remoteInput.getExtras();
    }

    public static String LJ(Notification notification) {
        return notification.getGroup();
    }

    public static CharSequence LJFF(RemoteInput remoteInput) {
        return remoteInput.getLabel();
    }

    public static RemoteInput[] LJI(Notification.Action action) {
        return action.getRemoteInputs();
    }

    public static String LJII(RemoteInput remoteInput) {
        return remoteInput.getResultKey();
    }

    public static String LJIIIIZZ(Notification notification) {
        return notification.getSortKey();
    }
}
