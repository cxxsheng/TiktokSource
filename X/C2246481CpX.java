package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1CpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246481CpX {
    public static final boolean LIZ(C1540640q5L c1540640q5L, String relativePath) {
        Intrinsics.checkNotNullParameter(c1540640q5L, "<this>");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        try {
            return c1540640q5L.LIZ(relativePath);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.leg.op.ant.ant5", "exi1saf1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static final int LIZIZ(int i, String str) {
        if (str != null) {
            try {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                    return i;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ant.ant5", "pacolsaf", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        return i;
    }
}
