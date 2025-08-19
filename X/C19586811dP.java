package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19586811dP {
    public static boolean LIZ(Throwable th) {
        String string;
        try {
            string = th.toString();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.ttapkdiffpatch.applier.ut.ExceptionUtils", "getThrowableMsg", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            string = "throwable getMsg error";
        }
        if (!C19586911dQ.LIZ(string) && string.contains("ENOSPC")) {
            return true;
        }
        return false;
    }
}
