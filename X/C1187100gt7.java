package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187100gt7 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C879860YWv.LIZ(i);
    }

    public static int LIZIZ(int i, Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (num != null) {
            try {
                return C1184560gp1.LIZIZ(context, i, num.intValue(), false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.par21", "gcolres2", "java/lang/Exception", ProfileManager.VERSION);
                return C879860YWv.LIZ(i);
            }
        }
        return C879860YWv.LIZ(i);
    }

    public static int LIZ(int i, Context context, Integer num, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            if (num != null) {
                return C1184560gp1.LIZIZ(context, i, num.intValue(), false);
            }
            return C879860YWv.LIZ(i);
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.par21", "gcol", "java/lang/Exception", ProfileManager.VERSION);
            if (num != null) {
                return C1184560gp1.LIZIZ(context, i, num.intValue(), false);
            }
            return C879860YWv.LIZ(i);
        }
    }
}
