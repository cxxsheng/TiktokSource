package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0G0H, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0H {
    public static final int LIZ(String str) {
        if (str != null && str.length() != 0 && !StringsKt__StringsKt.isBlank(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ext1.str31", "tint3saf1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return 0;
    }

    public static final long LIZIZ(String str) {
        if (str != null && str.length() != 0 && !StringsKt__StringsKt.isBlank(str)) {
            try {
                return Long.parseLong(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ext1.str31", "tlonsaf1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0L;
    }
}
