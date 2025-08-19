package Y;

import X.InterfaceC1307850k1s;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.DampScrollableLayout;

/* loaded from: classes22.dex */
public class AUListenerS5S0102000_28 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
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

    public static final void onAnimationUpdate$0(AUListenerS5S0102000_28 aUListenerS5S0102000_28, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int i = aUListenerS5S0102000_28.i1;
        int i2 = ((int) ((r3 - i) * (1.0f - animatedFraction))) + i;
        if (aUListenerS5S0102000_28.i2 > i) {
            ((DampScrollableLayout) aUListenerS5S0102000_28.l0).LIZLLL(0, Math.max(i, i2));
        } else {
            ((DampScrollableLayout) aUListenerS5S0102000_28.l0).LIZLLL(0, Math.min(i, i2));
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS5S0102000_28 aUListenerS5S0102000_28, ValueAnimator valueAnimator) {
        InterfaceC1307850k1s interfaceC1307850k1s;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int i = aUListenerS5S0102000_28.i1;
        int i2 = ((int) ((r3 - i) * (1.0f - animatedFraction))) + i;
        if (aUListenerS5S0102000_28.i2 > i) {
            ((com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout) aUListenerS5S0102000_28.l0).LIZ(0, Math.max(i, i2));
        } else {
            ((com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout) aUListenerS5S0102000_28.l0).LIZ(0, Math.min(i, i2));
        }
        com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout dampScrollableLayout = (com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout) aUListenerS5S0102000_28.l0;
        if (dampScrollableLayout.z == 0 && (interfaceC1307850k1s = dampScrollableLayout.G) != null) {
            interfaceC1307850k1s.LIZ();
        }
    }

    public AUListenerS5S0102000_28(com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout dampScrollableLayout, int i, int i2) {
        this.$t = i2;
        this.l0 = dampScrollableLayout;
        this.i1 = 0;
        this.i2 = i;
    }

    public AUListenerS5S0102000_28(DampScrollableLayout dampScrollableLayout, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = dampScrollableLayout;
        this.i1 = i;
        this.i2 = i2;
    }
}
