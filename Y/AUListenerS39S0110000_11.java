package Y;

import X.C0J50;
import android.animation.ValueAnimator;

/* loaded from: classes4.dex */
public class AUListenerS39S0110000_11 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final void onAnimationUpdate$0(AUListenerS39S0110000_11 aUListenerS39S0110000_11, ValueAnimator valueAnimator) {
        ((C0J50) aUListenerS39S0110000_11.l0).LIZ(aUListenerS39S0110000_11.z1);
    }

    public static final void onAnimationUpdate$1(AUListenerS39S0110000_11 aUListenerS39S0110000_11, ValueAnimator valueAnimator) {
        ((C0J50) aUListenerS39S0110000_11.l0).LIZ(aUListenerS39S0110000_11.z1);
    }

    public AUListenerS39S0110000_11(C0J50 c0j50, boolean z, int i) {
        this.$t = i;
        this.l0 = c0j50;
        this.z1 = z;
    }
}
