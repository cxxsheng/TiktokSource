package Y;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AUListenerS222S0200000_25 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS222S0200000_25 aUListenerS222S0200000_25, ValueAnimator value) {
        Function0 function0;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(value, "value");
        FrameLayout frameLayout = ((MainPendantView) aUListenerS222S0200000_25.l0).B;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            MainPendantView mainPendantView = (MainPendantView) aUListenerS222S0200000_25.l0;
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
            FrameLayout frameLayout2 = mainPendantView.B;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
        ((MainPendantView) aUListenerS222S0200000_25.l0).T1();
        if (value.getAnimatedFraction() == 1.0f && (function0 = (Function0) aUListenerS222S0200000_25.l1) != null) {
            function0.invoke();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS222S0200000_25 aUListenerS222S0200000_25, ValueAnimator value) {
        Function0 function0;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(value, "value");
        FrameLayout frameLayout = ((MainPendantView) aUListenerS222S0200000_25.l0).B;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            MainPendantView mainPendantView = (MainPendantView) aUListenerS222S0200000_25.l0;
            Object animatedValue = value.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.width = ((Integer) animatedValue).intValue();
            FrameLayout frameLayout2 = mainPendantView.B;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
        if (value.getAnimatedFraction() == 1.0f && (function0 = (Function0) aUListenerS222S0200000_25.l1) != null) {
            function0.invoke();
        }
        ((MainPendantView) aUListenerS222S0200000_25.l0).T1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AUListenerS222S0200000_25(MainPendantView mainPendantView, MainPendantView mainPendantView2, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = mainPendantView;
        this.l1 = mainPendantView2;
    }
}
