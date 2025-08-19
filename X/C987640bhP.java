package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0bhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987640bhP {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), ApplicationUtil.LIZ().getResources().getDisplayMetrics());
    }

    public static final int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return MathKt__MathJVMKt.roundToInt(number.floatValue() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
    }
}
