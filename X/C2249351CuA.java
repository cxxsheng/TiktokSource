package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.BugfixMultiScreenGetWindowWidthExperiment;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1CuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249351CuA {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 960, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 637, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static int LIZIZ(Integer num) {
        int iLIZIZ;
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        if (num != null) {
            iLIZIZ = num.intValue();
        } else if (!C2396821IlR.LIZIZ.LJIIL() || ((Number) BugfixMultiScreenGetWindowWidthExperiment.LIZ.getValue()).intValue() != 1 || (iLIZIZ = C2210101BVd.LIZIZ()) <= 0) {
            iLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels;
        }
        if (((int) (iLIZIZ / f)) >= BreakPointClass.LJIIJ.LIZ) {
            return LIZLLL;
        }
        return LIZJ;
    }

    public static boolean LIZ(int i, int i2) {
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            if (i >= i2 && i >= LIZ) {
                return true;
            }
            return false;
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            if ((i * 1.0f) / i2 > 0.6666667f && i >= LIZIZ) {
                return true;
            }
            return false;
        }
        if (i >= i2 && i >= LIZ) {
            return true;
        }
        return false;
    }
}
