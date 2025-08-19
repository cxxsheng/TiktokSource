package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0852, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0852 {
    public static final void LIZ(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = MathKt__MathJVMKt.roundToInt(layoutParams.height * f);
        layoutParams.width = MathKt__MathJVMKt.roundToInt(layoutParams.width * f);
    }

    public static final void LIZIZ(TextView textView, int i, float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f);
    }
}
