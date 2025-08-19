package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1Cn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2244961Cn5 {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public boolean LIZIZ() {
        return false;
    }

    public int LIZ() {
        return this.LJ;
    }

    public C2244961Cn5(Context context) {
        boolean z;
        int i;
        double dRoundToInt;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        this.LIZ = screenWidth;
        int screenHeight = UIUtils.getScreenHeight(context);
        this.LIZIZ = screenHeight;
        boolean z2 = false;
        if (screenWidth * 17 > screenHeight * 10) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        if (UnitUtils.px2dp(screenHeight) <= 640) {
            z2 = true;
            i = 10;
        } else {
            i = 20;
        }
        this.LIZLLL = i;
        if (z2) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            if (z) {
                dRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 102, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                dRoundToInt = ((screenWidth - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 4)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) / 3;
            }
            iRoundToInt = (int) (dRoundToInt / 0.75d);
        }
        this.LJ = iRoundToInt + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 325.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
