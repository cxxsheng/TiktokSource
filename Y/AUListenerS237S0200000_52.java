package Y;

import X.C2382191I7a;
import android.animation.ValueAnimator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class AUListenerS237S0200000_52 implements ValueAnimator.AnimatorUpdateListener {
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

    public static final void onAnimationUpdate$0(AUListenerS237S0200000_52 aUListenerS237S0200000_52, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS237S0200000_52.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2382191I7a.LIZ(fFloatValue, ((C2382191I7a) aUListenerS237S0200000_52.l1).LIZ);
        C2382191I7a.LIZJ(r2.LJ * fFloatValue, ((C2382191I7a) aUListenerS237S0200000_52.l1).LIZ);
    }

    public static final void onAnimationUpdate$1(AUListenerS237S0200000_52 aUListenerS237S0200000_52, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS237S0200000_52.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        C2382191I7a.LIZ(fFloatValue, ((C2382191I7a) aUListenerS237S0200000_52.l1).LIZ);
        C2382191I7a.LIZJ(r2.LJ * fFloatValue, ((C2382191I7a) aUListenerS237S0200000_52.l1).LIZ);
    }

    public AUListenerS237S0200000_52(ValueAnimator valueAnimator, C2382191I7a c2382191I7a, int i) {
        this.$t = i;
        this.l0 = valueAnimator;
        this.l1 = c2382191I7a;
    }
}
