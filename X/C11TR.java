package X;

import androidx.core.app.NotificationManagerCompat;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11TR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TR {
    public static boolean LIZ() {
        try {
            return NotificationManagerCompat.from(C936210aMS.LIZ).areNotificationsEnabled();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.not46", "notificationEnabled", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("NotificationUtils", "notificationEnabled e = " + e);
            return false;
        }
    }
}
