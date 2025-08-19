package Y;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AUListenerS0S0300001_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onAnimationUpdate$1(AUListenerS0S0300001_1 aUListenerS0S0300001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        ((View) aUListenerS0S0300001_1.l0).setTranslationY(aUListenerS0S0300001_1.f3 * animatedFraction);
        ((View) aUListenerS0S0300001_1.l1).setTranslationY(aUListenerS0S0300001_1.f3 * animatedFraction);
        View view = (View) aUListenerS0S0300001_1.l2;
        float f = 1 - animatedFraction;
        if (view != null) {
            view.setAlpha(f * 1.0f);
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0300001_1 aUListenerS0S0300001_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS0S0300001_1.l0;
        float f = 1;
        float f2 = (((f / aUListenerS0S0300001_1.f3) - f) * fFloatValue) + f;
        view.setScaleX(f2);
        view.setScaleY(f2);
        float f3 = f - fFloatValue;
        ((View) aUListenerS0S0300001_1.l1).setAlpha(f3);
        ViewGroup viewGroup = (ViewGroup) aUListenerS0S0300001_1.l2;
        float f4 = f + (((f / aUListenerS0S0300001_1.f3) - f) * fFloatValue);
        viewGroup.setScaleX(f4);
        viewGroup.setScaleY(f4);
        viewGroup.setAlpha(f3);
    }

    public AUListenerS0S0300001_1(float f, Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.f3 = f;
    }
}
