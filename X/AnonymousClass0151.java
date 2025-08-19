package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ad_webview_auto_play")
/* renamed from: X.0151, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0151 {
    @JvmStatic
    public static final boolean LIZ(int i) {
        int intValue;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "enable_ad_webview_auto_play", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cro1.ab.adw6", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            intValue = 0;
        }
        if ((i & intValue) > 0) {
            return true;
        }
        return false;
    }
}
