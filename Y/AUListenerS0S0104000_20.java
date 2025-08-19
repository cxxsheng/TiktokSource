package Y;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.DoubleCardEntranceStageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AUListenerS0S0104000_20 implements ValueAnimator.AnimatorUpdateListener {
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0104000_20 aUListenerS0S0104000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).h.setTranslationX(aUListenerS0S0104000_20.i1 * fFloatValue);
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).h.setTranslationY(aUListenerS0S0104000_20.i2 * fFloatValue);
        DoubleCardEntranceStageView doubleCardEntranceStageView = (DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0;
        doubleCardEntranceStageView.h.setRotation(doubleCardEntranceStageView.getFontCardRotate() * fFloatValue);
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).i.setTranslationX(aUListenerS0S0104000_20.i3 * fFloatValue);
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).i.setTranslationY(aUListenerS0S0104000_20.i4 * fFloatValue);
        DoubleCardEntranceStageView doubleCardEntranceStageView2 = (DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0;
        doubleCardEntranceStageView2.i.setRotation(doubleCardEntranceStageView2.getBackCardRotate() * fFloatValue);
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0104000_20 aUListenerS0S0104000_20, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = 1.0f - ((Float) animatedValue).floatValue();
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).h.setTranslationX(aUListenerS0S0104000_20.i1 * fFloatValue);
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).h.setTranslationY(aUListenerS0S0104000_20.i2 * fFloatValue);
        DoubleCardEntranceStageView doubleCardEntranceStageView = (DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0;
        doubleCardEntranceStageView.h.setRotation(doubleCardEntranceStageView.getFontCardRotate() * fFloatValue);
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).i.setTranslationX(aUListenerS0S0104000_20.i3 * fFloatValue);
        ((DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0).i.setTranslationY(aUListenerS0S0104000_20.i4 * fFloatValue);
        DoubleCardEntranceStageView doubleCardEntranceStageView2 = (DoubleCardEntranceStageView) aUListenerS0S0104000_20.l0;
        doubleCardEntranceStageView2.i.setRotation(doubleCardEntranceStageView2.getBackCardRotate() * fFloatValue);
    }

    public AUListenerS0S0104000_20(DoubleCardEntranceStageView doubleCardEntranceStageView, int i, int i2, int i3, int i4, int i5) {
        this.$t = i5;
        this.l0 = doubleCardEntranceStageView;
        this.i1 = i;
        this.i2 = i2;
        this.i3 = i3;
        this.i4 = i4;
    }
}
