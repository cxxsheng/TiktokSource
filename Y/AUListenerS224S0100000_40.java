package Y;

import X.AbstractC202437142u;
import X.C142I;
import X.C20189513sQ;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemeFastForwardPresenter;
import com.ss.android.ugc.aweme.listen.v2.widget.LongPressCheckImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AUListenerS224S0100000_40 implements ValueAnimator.AnimatorUpdateListener {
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

    public AUListenerS224S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS224S0100000_40 aUListenerS224S0100000_40, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((C142I) ((AbstractC202437142u) aUListenerS224S0100000_40.l0)).LLIIL(((Float) animatedValue).floatValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS224S0100000_40 aUListenerS224S0100000_40, ValueAnimator it) {
        Drawable background;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        LongPressCheckImageView longPressCheckImageView = ((ListenAwemeFastForwardPresenter) aUListenerS224S0100000_40.l0).i;
        if (longPressCheckImageView != null && (background = longPressCheckImageView.getBackground()) != null) {
            Object animatedValue = it.getAnimatedValue();
            if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            background.setLevel(iIntValue);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS224S0100000_40 aUListenerS224S0100000_40, ValueAnimator it) {
        Drawable background;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        DuxImageView duxImageView = ((C20189513sQ) aUListenerS224S0100000_40.l0).i;
        if (duxImageView != null && (background = duxImageView.getBackground()) != null) {
            Object animatedValue = it.getAnimatedValue();
            if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            background.setLevel(iIntValue);
        }
    }
}
