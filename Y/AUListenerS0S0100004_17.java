package Y;

import X.C742870SyI;
import X.C743070Syc;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AUListenerS0S0100004_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
    public float f3;
    public float f4;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0100004_17 aUListenerS0S0100004_17, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0100004_17.f3;
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0100004_17.f4;
        ((C742870SyI) aUListenerS0S0100004_17.l0).LJJIIJZLJL(fFloatValue - aUListenerS0S0100004_17.f1, fFloatValue2 - aUListenerS0S0100004_17.f2);
        ((C742870SyI) aUListenerS0S0100004_17.l0).LJJIII();
        aUListenerS0S0100004_17.f1 = fFloatValue;
        aUListenerS0S0100004_17.f2 = fFloatValue2;
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0100004_17 aUListenerS0S0100004_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue() * aUListenerS0S0100004_17.f3;
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue2).floatValue() * aUListenerS0S0100004_17.f4;
        ((C743070Syc) aUListenerS0S0100004_17.l0).LJJIIJZLJL(fFloatValue - aUListenerS0S0100004_17.f1, fFloatValue2 - aUListenerS0S0100004_17.f2);
        ((C743070Syc) aUListenerS0S0100004_17.l0).LJJIII();
        aUListenerS0S0100004_17.f1 = fFloatValue;
        aUListenerS0S0100004_17.f2 = fFloatValue2;
    }

    public AUListenerS0S0100004_17(float f, float f2, Object obj, int i) {
        this.$t = i;
        this.f3 = f;
        this.f4 = f2;
        this.l0 = obj;
    }
}
