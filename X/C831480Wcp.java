package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Wcp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831480Wcp {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public C831480Wcp(Context context) {
        boolean z;
        double dRoundToInt;
        int iRoundToInt;
        int iRoundToInt2;
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        int screenHeight = UIUtils.getScreenHeight(context);
        this.LIZ = screenHeight;
        boolean z2 = false;
        if (screenWidth * 17 > screenHeight * 10) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
        if (zIsPad && screenWidth > screenHeight) {
            z2 = true;
        }
        this.LIZJ = z2;
        if (zIsPad && screenWidth > screenHeight) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            if (z) {
                if (zIsPad) {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 105, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 102, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                dRoundToInt = iRoundToInt2;
            } else {
                dRoundToInt = ((screenWidth - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 4)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) / 3;
            }
            iRoundToInt = (int) (dRoundToInt / 0.75d);
        }
        this.LIZLLL = iRoundToInt + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 345.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
