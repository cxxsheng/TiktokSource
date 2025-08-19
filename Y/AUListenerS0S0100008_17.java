package Y;

import X.C742870SyI;
import X.C744010T0i;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AUListenerS0S0100008_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
    public float f2;
    public float f3;
    public float f4 = 1.0f;
    public float f5;
    public float f6;
    public float f7;
    public float f8;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0100008_17 aUListenerS0S0100008_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f = aUListenerS0S0100008_17.f5;
        float f2 = -(fFloatValue * f);
        float f3 = (aUListenerS0S0100008_17.f6 * f2) / f;
        ((C744010T0i) aUListenerS0S0100008_17.l0).LJJ(f2 - aUListenerS0S0100008_17.f1, f3 - aUListenerS0S0100008_17.f2);
        aUListenerS0S0100008_17.f1 = f2;
        aUListenerS0S0100008_17.f2 = f3;
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue2).floatValue() * aUListenerS0S0100008_17.f7;
        ((C744010T0i) aUListenerS0S0100008_17.l0).LJJII(-(fFloatValue2 - aUListenerS0S0100008_17.f3));
        aUListenerS0S0100008_17.f3 = fFloatValue2;
        Object animatedValue3 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue3 = ((Float) animatedValue3).floatValue() * aUListenerS0S0100008_17.f8;
        if (fFloatValue3 != 0.0f) {
            C744010T0i c744010T0i = (C744010T0i) aUListenerS0S0100008_17.l0;
            float f4 = fFloatValue3 / aUListenerS0S0100008_17.f4;
            if (c744010T0i.LJJIJIIJIL()) {
                c744010T0i.d.LIZ *= f4;
                c744010T0i.invalidate();
            }
            aUListenerS0S0100008_17.f4 = fFloatValue3;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0100008_17 aUListenerS0S0100008_17, ValueAnimator valueAnimator) {
        float f = -((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = aUListenerS0S0100008_17.f5;
        float f3 = f * f2;
        float f4 = (aUListenerS0S0100008_17.f6 * f3) / f2;
        ((C744010T0i) aUListenerS0S0100008_17.l0).LJJ(f3 - aUListenerS0S0100008_17.f1, f4 - aUListenerS0S0100008_17.f2);
        aUListenerS0S0100008_17.f1 = f3;
        aUListenerS0S0100008_17.f2 = f4;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0100008_17.f7;
        ((C744010T0i) aUListenerS0S0100008_17.l0).LJJII(-(fFloatValue - aUListenerS0S0100008_17.f3));
        aUListenerS0S0100008_17.f3 = fFloatValue;
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0100008_17.f8;
        if (fFloatValue2 != 0.0f) {
            C744010T0i c744010T0i = (C744010T0i) aUListenerS0S0100008_17.l0;
            float f5 = fFloatValue2 / aUListenerS0S0100008_17.f4;
            if (c744010T0i.LJJIJIIJIL()) {
                c744010T0i.d.LIZ *= f5;
                c744010T0i.invalidate();
            }
            aUListenerS0S0100008_17.f4 = fFloatValue2;
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0100008_17 aUListenerS0S0100008_17, ValueAnimator valueAnimator) {
        float f = -((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = aUListenerS0S0100008_17.f5;
        float f3 = f * f2;
        float f4 = (aUListenerS0S0100008_17.f6 * f3) / f2;
        ((C742870SyI) aUListenerS0S0100008_17.l0).LJJIIJZLJL(f3 - aUListenerS0S0100008_17.f1, f4 - aUListenerS0S0100008_17.f2);
        ((C742870SyI) aUListenerS0S0100008_17.l0).LJJIII();
        aUListenerS0S0100008_17.f1 = f3;
        aUListenerS0S0100008_17.f2 = f4;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0100008_17.f7;
        C742870SyI c742870SyI = (C742870SyI) aUListenerS0S0100008_17.l0;
        float f5 = c742870SyI.c - (-(fFloatValue - aUListenerS0S0100008_17.f3));
        c742870SyI.c = f5;
        c742870SyI.g.setRotation(f5);
        c742870SyI.f.LIZIZ(c742870SyI.b, c742870SyI.c);
        aUListenerS0S0100008_17.f3 = fFloatValue;
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0100008_17.f8;
        if (fFloatValue2 != 0.0f) {
            ((C742870SyI) aUListenerS0S0100008_17.l0).LJJII(fFloatValue2 / aUListenerS0S0100008_17.f4);
            aUListenerS0S0100008_17.f4 = fFloatValue2;
        }
    }

    public AUListenerS0S0100008_17(float f, float f2, C744010T0i c744010T0i, float f3, float f4, int i) {
        this.$t = i;
        this.f5 = f;
        this.f6 = f2;
        this.l0 = c744010T0i;
        this.f7 = f3;
        this.f8 = f4;
    }

    public AUListenerS0S0100008_17(float f, float f2, C742870SyI c742870SyI, float f3, float f4, int i) {
        this.$t = i;
        this.f5 = f;
        this.f6 = f2;
        this.l0 = c742870SyI;
        this.f7 = f3;
        this.f8 = f4;
    }
}
