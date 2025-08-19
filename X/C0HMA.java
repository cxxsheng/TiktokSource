package X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0HMA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMA {
    public static boolean LIZ() {
        NotificationManager notificationManager;
        NotificationChannel notificationChannel;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NotificationManagerCompat.from(appContextManager.getApplicationContext()).areNotificationsEnabled()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        Object systemService = appContextManager.getApplicationContext().getSystemService("notification");
        if (!(systemService instanceof NotificationManager) || (notificationManager = (NotificationManager) systemService) == null || (notificationChannel = notificationManager.getNotificationChannel("AWE_MEDIA_PLAY_SERVICE")) == null || notificationChannel.getImportance() == 0) {
            return false;
        }
        return true;
    }
}
