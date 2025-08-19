package Y;

import X.C1FIJ;
import X.C1FIM;
import X.RunnableC2311611FTo;
import android.animation.ValueAnimator;

/* loaded from: classes47.dex */
public class AUListenerS33S0101000_50 implements ValueAnimator.AnimatorUpdateListener {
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS33S0101000_50 aUListenerS33S0101000_50, ValueAnimator valueAnimator) {
        ((RunnableC2311611FTo) aUListenerS33S0101000_50.l0).b.LIZ.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
        ((RunnableC2311611FTo) aUListenerS33S0101000_50.l0).b.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
        ((RunnableC2311611FTo) aUListenerS33S0101000_50.l0).a.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
    }

    public static final void onAnimationUpdate$1(AUListenerS33S0101000_50 aUListenerS33S0101000_50, ValueAnimator valueAnimator) {
        ((C1FIM) aUListenerS33S0101000_50.l0).c.LIZ.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
        ((C1FIM) aUListenerS33S0101000_50.l0).c.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
        ((C1FIM) aUListenerS33S0101000_50.l0).a.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
    }

    public static final void onAnimationUpdate$2(AUListenerS33S0101000_50 aUListenerS33S0101000_50, ValueAnimator valueAnimator) {
        ((C1FIJ) aUListenerS33S0101000_50.l0).b.LIZ.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
        ((C1FIJ) aUListenerS33S0101000_50.l0).b.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
        ((C1FIJ) aUListenerS33S0101000_50.l0).a.LIZLLL(valueAnimator.getAnimatedFraction(), 0, aUListenerS33S0101000_50.i1);
    }

    public AUListenerS33S0101000_50(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
