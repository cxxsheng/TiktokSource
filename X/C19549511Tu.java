package X;

import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11Tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19549511Tu {
    public static final boolean LIZ() {
        try {
            return NotificationManagerCompat.from(C11XO.LIZ()).areNotificationsEnabled();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.dow.NotificationPermissionHelperKt", "isnot2ena2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }
}
