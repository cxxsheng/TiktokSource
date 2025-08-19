package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0854, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0854 {
    public final int LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public AnonymousClass0854(Context context) {
        boolean z;
        double dRoundToInt;
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        int screenHeight = UIUtils.getScreenHeight(context);
        this.LIZ = screenHeight;
        if (screenWidth * 17 > screenHeight * 10) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        if (z) {
            dRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 102, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            dRoundToInt = ((screenWidth - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 4)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) / 3;
        }
        this.LIZJ = ((int) (dRoundToInt / 0.75d)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 325.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
