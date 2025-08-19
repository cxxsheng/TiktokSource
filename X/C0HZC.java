package X;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HZC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZC implements InterfaceC447340HZh {
    public final InterfaceC447380HZl LIZ;

    public C0HZC(C0HZ3 c0hz3) {
        this.LIZ = c0hz3;
    }

    public static boolean LIZ(Context context, String str) {
        try {
            if (Build.VERSION.SDK_INT < 26) {
                return true;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null || TextUtils.isEmpty(str)) {
                return false;
            }
            if (notificationManager.getNotificationChannel(str) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.no.NotificationServiceImpl", "checkChannelExists", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
