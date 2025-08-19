package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.045D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C045D {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C860380XiL.LIZ()) {
            return C860380XiL.LIZJ();
        }
        int screenWidth2 = ScreenUtils.getScreenWidth2(context);
        if (!PadCommonServiceImpl.LIZJ().isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return screenWidth2;
        }
        return Math.min(screenWidth2, UnitUtils.dp2px(564.0d));
    }

    public static Pair LIZ(float f, int i) {
        int iRoundToInt;
        if ((PadCommonServiceImpl.LIZJ().isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) && i >= UnitUtils.dp2px(564.0d)) {
            if (f > 1.3333334f) {
                f = 1.3333334f;
            } else if (f < 0.5625f) {
                f = 0.5625f;
            }
            int iRoundToInt2 = (int) ((i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 0.69f);
            return TuplesKt.to(Integer.valueOf(iRoundToInt2), Integer.valueOf((int) (iRoundToInt2 * f)));
        }
        if (f >= 1.0f) {
            if (f > 1.3333334f) {
                f = 1.3333334f;
            }
            iRoundToInt = (int) ((i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 0.52f);
        } else {
            if (f < 0.5625f) {
                f = 0.5625f;
            }
            iRoundToInt = i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return TuplesKt.to(Integer.valueOf(iRoundToInt), Integer.valueOf((int) (iRoundToInt * f)));
    }
}
