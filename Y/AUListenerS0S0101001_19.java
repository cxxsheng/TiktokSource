package Y;

import android.animation.ValueAnimator;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantExtendPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AUListenerS0S0101001_19 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f2;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0101001_19 aUListenerS0S0101001_19, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).Y().getLayoutParams().width = iIntValue;
        if (((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).X().getStayOnRight()) {
            ((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).X().setTranslationX(((aUListenerS0S0101001_19.f2 + aUListenerS0S0101001_19.i1) - iIntValue) - 0.0f);
        } else {
            ((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).Z().setTranslationX((iIntValue - aUListenerS0S0101001_19.i1) - 0.0f);
        }
        ((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).Y().requestLayout();
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0101001_19 aUListenerS0S0101001_19, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).Y().getLayoutParams().width = iIntValue;
        if (((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).X().getStayOnRight()) {
            ((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).X().setTranslationX((aUListenerS0S0101001_19.f2 - iIntValue) + aUListenerS0S0101001_19.i1);
        }
        ((EcomPendantExtendPresenter) aUListenerS0S0101001_19.l0).Y().requestLayout();
    }

    public AUListenerS0S0101001_19(EcomPendantExtendPresenter ecomPendantExtendPresenter, float f, int i, int i2) {
        this.$t = i2;
        this.l0 = ecomPendantExtendPresenter;
        this.f2 = f;
        this.i1 = i;
    }
}
