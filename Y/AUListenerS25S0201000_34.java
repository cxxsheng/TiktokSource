package Y;

import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AUListenerS25S0201000_34 implements ValueAnimator.AnimatorUpdateListener {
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

    public static final void onAnimationUpdate$0(AUListenerS25S0201000_34 aUListenerS25S0201000_34, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS25S0201000_34.l0).getLayoutParams().height = (int) fFloatValue;
        ((View) aUListenerS25S0201000_34.l0).setAlpha(fFloatValue / aUListenerS25S0201000_34.i2);
        ((View) aUListenerS25S0201000_34.l0).requestLayout();
        ((PigeonDarenTipUI) aUListenerS25S0201000_34.l1).getLogic().updateInputPanelHeight();
    }

    public static final void onAnimationUpdate$1(AUListenerS25S0201000_34 aUListenerS25S0201000_34, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS25S0201000_34.l0).getLayoutParams().height = (int) fFloatValue;
        ((View) aUListenerS25S0201000_34.l0).setAlpha(fFloatValue / aUListenerS25S0201000_34.i2);
        ((View) aUListenerS25S0201000_34.l0).requestLayout();
        ((PigeonDarenTipUI) aUListenerS25S0201000_34.l1).getLogic().updateInputPanelHeight();
    }

    public AUListenerS25S0201000_34(View view, int i, PigeonDarenTipUI pigeonDarenTipUI, int i2) {
        this.$t = i2;
        this.l0 = view;
        this.i2 = i;
        this.l1 = pigeonDarenTipUI;
    }
}
