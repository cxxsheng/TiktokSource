package Y;

import android.animation.ValueAnimator;
import android.graphics.PathMeasure;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AUListenerS214S0200000_13 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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

    public static final void onAnimationUpdate$0(AUListenerS214S0200000_13 aUListenerS214S0200000_13, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float[] fArr = new float[2];
        ((PathMeasure) aUListenerS214S0200000_13.l0).getPosTan(((Float) animatedValue).floatValue(), fArr, null);
        ((View) aUListenerS214S0200000_13.l1).setTranslationX(fArr[0]);
        ((View) aUListenerS214S0200000_13.l1).setTranslationY(fArr[1]);
    }

    public static final void onAnimationUpdate$1(AUListenerS214S0200000_13 aUListenerS214S0200000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS214S0200000_13.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ(recyclerView, ((Integer) animatedValue).intValue());
        ((ActionBarUI) aUListenerS214S0200000_13.l1).getLogic().updateInputPanelHeight();
    }

    public static final void onAnimationUpdate$2(AUListenerS214S0200000_13 aUListenerS214S0200000_13, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView recyclerView = (RecyclerView) aUListenerS214S0200000_13.l0;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        IMViewExtKt.LIZIZ(recyclerView, ((Integer) animatedValue).intValue());
        ((ActionBarUI) aUListenerS214S0200000_13.l1).getLogic().updateInputPanelHeight();
    }

    public AUListenerS214S0200000_13(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
