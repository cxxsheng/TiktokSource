package X;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Parcelable;

/* renamed from: X.1C9P, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C9P {
    public static Parcelable LIZ(Icon icon) {
        return icon;
    }

    public static void LIZJ(Notification.Builder builder, Icon icon) {
        builder.setLargeIcon(icon);
    }

    public static Notification.Action.Builder LIZIZ(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(icon, charSequence, pendingIntent);
    }
}
