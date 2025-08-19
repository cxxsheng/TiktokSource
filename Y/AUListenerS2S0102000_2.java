package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AUListenerS2S0102000_2 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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

    public static final void onAnimationUpdate$0(AUListenerS2S0102000_2 aUListenerS2S0102000_2, ValueAnimator it) {
        Intrinsics.checkNotNullExpressionValue(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            int i = aUListenerS2S0102000_2.i2;
            for (int i2 = aUListenerS2S0102000_2.i1; i2 < i; i2++) {
                View childAt = ((RectListProgressBar) aUListenerS2S0102000_2.l0).getChildAt(i2);
                if (childAt != null) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = (int) fFloatValue;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
                }
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    }

    public static final void onAnimationUpdate$1(AUListenerS2S0102000_2 aUListenerS2S0102000_2, ValueAnimator it) {
        Intrinsics.checkNotNullExpressionValue(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            int i = aUListenerS2S0102000_2.i2;
            for (int i2 = aUListenerS2S0102000_2.i1; i2 < i; i2++) {
                View childAt = ((RectListProgressBar) aUListenerS2S0102000_2.l0).getChildAt(i2);
                if (childAt != null) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = (int) fFloatValue;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
                }
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    }

    public AUListenerS2S0102000_2(RectListProgressBar rectListProgressBar, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = rectListProgressBar;
        this.i1 = i;
        this.i2 = i2;
    }
}
