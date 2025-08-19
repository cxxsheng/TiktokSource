package Y;

import X.C1CUK;
import X.C2201711AzW;
import X.C2235341CUf;
import X.C2235421CUn;
import android.animation.ValueAnimator;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.bytedance.android.ui.base.widget.tablayout.ECTabLayout;
import com.google.android.material.animation.AnimationUtils;

/* loaded from: classes43.dex */
public class AUListenerS1S0104000_47 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
    public int i3;
    public int i4;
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
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS1S0104000_47 aUListenerS1S0104000_47, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ((ECTabLayout.SlidingTabIndicator) aUListenerS1S0104000_47.l0).setIndicatorPosition(AnimationUtils.lerp(aUListenerS1S0104000_47.i1, aUListenerS1S0104000_47.i2, animatedFraction), AnimationUtils.lerp(aUListenerS1S0104000_47.i3, aUListenerS1S0104000_47.i4, animatedFraction));
    }

    public static final void onAnimationUpdate$1(AUListenerS1S0104000_47 aUListenerS1S0104000_47, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C1CUK c1cuk = (C1CUK) aUListenerS1S0104000_47.l0;
        int i = aUListenerS1S0104000_47.i1;
        int i2 = aUListenerS1S0104000_47.i2;
        c1cuk.getClass();
        int iRound = i + Math.round((i2 - i) * animatedFraction);
        C1CUK c1cuk2 = (C1CUK) aUListenerS1S0104000_47.l0;
        int i3 = aUListenerS1S0104000_47.i3;
        int i4 = aUListenerS1S0104000_47.i4;
        c1cuk2.getClass();
        int iRound2 = i3 + Math.round(animatedFraction * (i4 - i3));
        if (iRound != c1cuk.f || iRound2 != c1cuk.g) {
            c1cuk.f = iRound;
            c1cuk.g = iRound2;
            ViewCompat.postInvalidateOnAnimation(c1cuk);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS1S0104000_47 aUListenerS1S0104000_47, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C2235421CUn c2235421CUn = (C2235421CUn) aUListenerS1S0104000_47.l0;
        int i = aUListenerS1S0104000_47.i1;
        int i2 = aUListenerS1S0104000_47.i2;
        c2235421CUn.getClass();
        int iRound = i + Math.round((i2 - i) * animatedFraction);
        C2235421CUn c2235421CUn2 = (C2235421CUn) aUListenerS1S0104000_47.l0;
        int i3 = aUListenerS1S0104000_47.i3;
        int i4 = aUListenerS1S0104000_47.i4;
        c2235421CUn2.getClass();
        int iRound2 = i3 + Math.round(animatedFraction * (i4 - i3));
        if (iRound != c2235421CUn.h || iRound2 != c2235421CUn.i) {
            c2235421CUn.h = iRound;
            c2235421CUn.i = iRound2;
            ViewCompat.postInvalidateOnAnimation(c2235421CUn);
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS1S0104000_47 aUListenerS1S0104000_47, ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C2235341CUf c2235341CUf = (C2235341CUf) aUListenerS1S0104000_47.l0;
        int i = aUListenerS1S0104000_47.i1;
        int i2 = aUListenerS1S0104000_47.i2;
        FastOutSlowInInterpolator fastOutSlowInInterpolator = C2201711AzW.LIZ;
        int iRound = i + Math.round((i2 - i) * animatedFraction);
        int iRound2 = aUListenerS1S0104000_47.i3 + Math.round(animatedFraction * (aUListenerS1S0104000_47.i4 - r1));
        if (iRound != c2235341CUf.f || iRound2 != c2235341CUf.g) {
            c2235341CUf.f = iRound;
            c2235341CUf.g = iRound2;
            ViewCompat.postInvalidateOnAnimation(c2235341CUf);
        }
    }

    public AUListenerS1S0104000_47(Object obj, int i, int i2, int i3, int i4, int i5) {
        this.$t = i5;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
        this.i3 = i3;
        this.i4 = i4;
    }
}
