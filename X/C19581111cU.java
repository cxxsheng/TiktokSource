package X;

import android.app.Notification;
import androidx.core.app.NotificationCompat;

/* renamed from: X.11cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19581111cU {
    public static Notification LIZ(NotificationCompat.Builder builder, String str, String str2, int i) {
        builder.setContentTitle(str);
        builder.setContentInfo(str2);
        builder.setProgress(100, i, false);
        return builder.build();
    }
}
