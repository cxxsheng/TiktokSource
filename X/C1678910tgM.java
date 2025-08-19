package X;

import android.app.KeyguardManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0tgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678910tgM {
    public static boolean LIZ() {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) C840820Wrt.LIZJ().getSystemService("keyguard");
            if (keyguardManager == null) {
                return false;
            }
            if (!keyguardManager.inKeyguardRestrictedInputMode()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.scr40", "isscrloc4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
