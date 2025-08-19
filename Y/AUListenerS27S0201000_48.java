package Y;

import X.C1DU9;
import X.C1DUA;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.music.ui.ITransition;

/* loaded from: classes44.dex */
public class AUListenerS27S0201000_48 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS27S0201000_48 aUListenerS27S0201000_48, ValueAnimator valueAnimator) {
        C1DU9 c1du9 = (C1DU9) aUListenerS27S0201000_48.l0;
        int i = aUListenerS27S0201000_48.i2;
        ITransition iTransition = (ITransition) aUListenerS27S0201000_48.l1;
        c1du9.LIZ.LIZLLL(valueAnimator.getAnimatedFraction(), i);
        c1du9.LIZLLL(valueAnimator.getAnimatedFraction(), i);
        iTransition.LIZLLL(valueAnimator.getAnimatedFraction(), i);
    }

    public static final void onAnimationUpdate$1(AUListenerS27S0201000_48 aUListenerS27S0201000_48, ValueAnimator valueAnimator) {
        C1DUA c1dua = (C1DUA) aUListenerS27S0201000_48.l0;
        int i = aUListenerS27S0201000_48.i2;
        ITransition iTransition = (ITransition) aUListenerS27S0201000_48.l1;
        c1dua.b.LIZ.LJ(valueAnimator.getAnimatedFraction(), i);
        c1dua.b.LJ(valueAnimator.getAnimatedFraction(), i);
        iTransition.LJ(valueAnimator.getAnimatedFraction(), i);
    }

    public AUListenerS27S0201000_48(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
