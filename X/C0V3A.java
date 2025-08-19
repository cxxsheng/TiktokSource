package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* renamed from: X.0V3A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V3A {
    public static final void LIZ(View view, int i, Float f, Float f2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (f != null) {
                layoutParams.width = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(f.floatValue()))).intValue();
            }
            if (f2 != null) {
                layoutParams.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(f2.floatValue()))).intValue();
            } else if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            new ALambdaS888S0100000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 791);
        }
    }
}
