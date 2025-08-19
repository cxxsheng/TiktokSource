package Y;

import X.C1375580ln7;
import X.C1394500mHd;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.transition.ITransition;

/* loaded from: classes24.dex */
public class AUListenerS24S0201000_29 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS24S0201000_29 aUListenerS24S0201000_29, ValueAnimator valueAnimator) {
        ((C1394500mHd) aUListenerS24S0201000_29.l1).LIZ.LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS24S0201000_29.i2);
        ((C1394500mHd) aUListenerS24S0201000_29.l1).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS24S0201000_29.i2);
        ((ITransition) aUListenerS24S0201000_29.l0).LJ(valueAnimator.getAnimatedFraction(), 0, aUListenerS24S0201000_29.i2);
    }

    public static final void onAnimationUpdate$1(AUListenerS24S0201000_29 aUListenerS24S0201000_29, ValueAnimator valueAnimator) {
        C1375580ln7 c1375580ln7 = (C1375580ln7) aUListenerS24S0201000_29.l0;
        int i = aUListenerS24S0201000_29.i2;
        ITransition iTransition = (ITransition) aUListenerS24S0201000_29.l1;
        c1375580ln7.LIZ.LJ(valueAnimator.getAnimatedFraction(), 0, i);
        c1375580ln7.LJ(valueAnimator.getAnimatedFraction(), 0, i);
        iTransition.LJ(valueAnimator.getAnimatedFraction(), 0, i);
    }

    public static final void onAnimationUpdate$2(AUListenerS24S0201000_29 aUListenerS24S0201000_29, ValueAnimator valueAnimator) {
        C1375580ln7 c1375580ln7 = (C1375580ln7) aUListenerS24S0201000_29.l0;
        int i = aUListenerS24S0201000_29.i2;
        ITransition iTransition = (ITransition) aUListenerS24S0201000_29.l1;
        c1375580ln7.LIZ.LIZLLL(valueAnimator.getAnimatedFraction(), 0, i);
        c1375580ln7.LIZLLL(valueAnimator.getAnimatedFraction(), 0, i);
        iTransition.LIZLLL(valueAnimator.getAnimatedFraction(), 0, i);
    }

    public AUListenerS24S0201000_29(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.i2 = i;
        this.l0 = obj2;
    }
}
