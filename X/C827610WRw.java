package X;

import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827610WRw {
    public boolean LIZ;

    public static void LIZ(View backView) {
        Intrinsics.checkNotNullParameter(backView, "backView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(backView, R.id.bj7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(backView, R.id.bj__res_0x7f0a0e7a);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getMeasuredWidth() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
