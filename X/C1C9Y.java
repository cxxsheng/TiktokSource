package X;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.LocusId;

/* renamed from: X.1C9Y, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C9Y {
    public static boolean LIZ(Notification notification) {
        return notification.getAllowSystemGeneratedContextualActions();
    }

    public static Notification.BubbleMetadata LIZIZ(Notification notification) {
        return notification.getBubbleMetadata();
    }

    public static int LIZJ(RemoteInput remoteInput) {
        return remoteInput.getEditChoicesBeforeSending();
    }

    public static LocusId LIZLLL(Notification notification) {
        return notification.getLocusId();
    }

    public static boolean LJ(Notification.Action action) {
        return action.isContextual();
    }
}
