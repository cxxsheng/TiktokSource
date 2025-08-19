package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554240Lhj {
    public static final int LIZ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.bo.ut.lef7", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            if (str2 != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
            }
            return -65536;
        }
    }
}
