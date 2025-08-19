package X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import leakcanary.internal.NotificationType;

/* renamed from: X.0HPV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPV {
    public static final /* synthetic */ int LIZ = 0;

    public static Notification LIZ(Context context, Notification.Builder builder, NotificationType notificationType) {
        builder.setWhen(System.currentTimeMillis());
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("notification");
            if (systemService != null) {
                NotificationManager notificationManager = (NotificationManager) systemService;
                if (notificationManager.getNotificationChannel(notificationType.name()) == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel(notificationType.name(), notificationType.getNameStr(), notificationType.getImportance()));
                }
                builder.setChannelId(notificationType.name());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
            }
        }
        Notification notificationBuild = builder.build();
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "builder.build()");
        return notificationBuild;
    }
}
