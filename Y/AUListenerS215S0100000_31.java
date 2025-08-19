package Y;

import X.C1543390q9m;
import X.C1544410qBQ;
import X.InterfaceC1544310qBG;
import X.InterfaceC1567420qmX;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.feed.halfpage.AdPhoneNumberHalfPageComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AUListenerS215S0100000_31 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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

    public AUListenerS215S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS215S0100000_31 aUListenerS215S0100000_31, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            int iIntValue = num.intValue();
            InterfaceC1567420qmX interfaceC1567420qmX = ((AdPhoneNumberHalfPageComponent) aUListenerS215S0100000_31.l0).B;
            if (interfaceC1567420qmX != null) {
                interfaceC1567420qmX.LIZIZ(iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS215S0100000_31 aUListenerS215S0100000_31, ValueAnimator valueAnimator) {
        InterfaceC1544310qBG progressBarView = (InterfaceC1544310qBG) aUListenerS215S0100000_31.l0;
        Intrinsics.checkNotNullParameter(progressBarView, "$progressBarView");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        progressBarView.setProgress((int) (((Float) animatedValue).floatValue() * 100));
    }

    public static final void onAnimationUpdate$2(AUListenerS215S0100000_31 aUListenerS215S0100000_31, ValueAnimator valueAnimator) {
        C1543390q9m this$0 = (C1543390q9m) aUListenerS215S0100000_31.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (((Float) animatedValue).floatValue() * 100);
        this$0.a.setProgress(iFloatValue);
        if (iFloatValue == 100) {
            C1544410qBQ c1544410qBQ = this$0.a;
            if ((c1544410qBQ instanceof View) && c1544410qBQ != null) {
                c1544410qBQ.setVisibility(8);
                return;
            }
            return;
        }
        C1544410qBQ c1544410qBQ2 = this$0.a;
        if (!(c1544410qBQ2 instanceof View) || c1544410qBQ2 == null) {
            return;
        }
        c1544410qBQ2.setVisibility(0);
    }
}
