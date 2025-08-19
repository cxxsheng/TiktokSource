package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.03Xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C901203Xj {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
