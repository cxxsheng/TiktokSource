package Y;

import X.C21375918eI;
import X.C215341199c;
import android.animation.ValueAnimator;
import com.ss.android.ad.splash.creative.CreativeElementContainerView;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AUListenerS232S0200000_44 implements ValueAnimator.AnimatorUpdateListener {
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

    public static final void onAnimationUpdate$0(AUListenerS232S0200000_44 aUListenerS232S0200000_44, ValueAnimator valueAnimator) {
        C21375918eI element = (C21375918eI) aUListenerS232S0200000_44.l0;
        CreativeElementContainerView this$0 = (CreativeElementContainerView) aUListenerS232S0200000_44.l1;
        Intrinsics.checkNotNullParameter(element, "$element");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        element.LIZIZ = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    public static final void onAnimationUpdate$1(AUListenerS232S0200000_44 aUListenerS232S0200000_44, ValueAnimator it) {
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            C215341199c c215341199c = (C215341199c) aUListenerS232S0200000_44.l0;
            AnimationImageView animationImageView = (AnimationImageView) aUListenerS232S0200000_44.l1;
            if (f.floatValue() >= 0.7f) {
                c215341199c.LJIIIZ = true;
                animationImageView.setMinAndMaxProgress(0.7f, 1.0f);
                animationImageView.setRepeatMode(1);
                animationImageView.setRepeatCount(-1);
            }
        }
    }

    public AUListenerS232S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
