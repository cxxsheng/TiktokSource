package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNA, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNA {
    public static int LIZ(String str, String tag) {
        int i = C0YN7.f2594m;
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.sea443", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return C0YN7.f2594m;
        }
    }
}
