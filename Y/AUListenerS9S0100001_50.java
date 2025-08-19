package Y;

import X.C2312701FXt;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AUListenerS9S0100001_50 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f1;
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

    public static final void onAnimationUpdate$0(AUListenerS9S0100001_50 aUListenerS9S0100001_50, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2312701FXt c2312701FXt = (C2312701FXt) aUListenerS9S0100001_50.l0;
        c2312701FXt.LJIILJJIL = fFloatValue;
        C2312701FXt.LJIIIIZZ(fFloatValue, c2312701FXt.LIZLLL());
        C2312701FXt c2312701FXt2 = (C2312701FXt) aUListenerS9S0100001_50.l0;
        if (c2312701FXt2.LJII) {
            f = fFloatValue - aUListenerS9S0100001_50.f1;
        } else {
            f = aUListenerS9S0100001_50.f1 - fFloatValue;
        }
        c2312701FXt2.LIZ().setTranslationX(f);
    }

    public static final void onAnimationUpdate$1(AUListenerS9S0100001_50 aUListenerS9S0100001_50, ValueAnimator it) {
        float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2312701FXt c2312701FXt = (C2312701FXt) aUListenerS9S0100001_50.l0;
        c2312701FXt.LJIILJJIL = fFloatValue;
        C2312701FXt.LJIIIIZZ(fFloatValue, c2312701FXt.LIZLLL());
        C2312701FXt c2312701FXt2 = (C2312701FXt) aUListenerS9S0100001_50.l0;
        if (c2312701FXt2.LJII) {
            f = fFloatValue - aUListenerS9S0100001_50.f1;
        } else {
            f = aUListenerS9S0100001_50.f1 - fFloatValue;
        }
        c2312701FXt2.LIZ().setTranslationX(f);
    }

    public AUListenerS9S0100001_50(C2312701FXt c2312701FXt, float f, int i) {
        this.$t = i;
        this.l0 = c2312701FXt;
        this.f1 = f;
    }
}
