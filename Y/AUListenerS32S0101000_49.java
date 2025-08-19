package Y;

import X.C2279601E4l;
import X.C2279631E4o;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS32S0101000_49 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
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

    public static final void onAnimationUpdate$0(AUListenerS32S0101000_49 aUListenerS32S0101000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C2279601E4l) aUListenerS32S0101000_49.l0).LIZ.setTranslationY((1 - fFloatValue) * aUListenerS32S0101000_49.i1);
        ((C2279601E4l) aUListenerS32S0101000_49.l0).LIZ.setAlpha(fFloatValue);
    }

    public static final void onAnimationUpdate$1(AUListenerS32S0101000_49 aUListenerS32S0101000_49, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C2279631E4o) aUListenerS32S0101000_49.l0).LIZ.getLayoutParams().height = (int) (aUListenerS32S0101000_49.i1 * fFloatValue);
        ((C2279631E4o) aUListenerS32S0101000_49.l0).LIZ.requestLayout();
        ((C2279631E4o) aUListenerS32S0101000_49.l0).LIZ.setAlpha(fFloatValue);
    }

    public AUListenerS32S0101000_49(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
