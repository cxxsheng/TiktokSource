package Y;

import X.AbstractC1014050cO0;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AUListenerS167S0300000_23 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onAnimationUpdate$0(AUListenerS167S0300000_23 aUListenerS167S0300000_23, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i = AbstractC1014050cO0.LIZIZ;
        float f = (iIntValue * 1.0f) / AbstractC1014050cO0.LJ;
        ((View) aUListenerS167S0300000_23.l0).getLayoutParams().width = iIntValue + AbstractC1014050cO0.LIZLLL;
        ((View) aUListenerS167S0300000_23.l0).requestLayout();
        ((View) aUListenerS167S0300000_23.l1).setAlpha(f);
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS167S0300000_23.l2).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        int i2 = AbstractC1014050cO0.LIZIZ;
        ((RelativeLayout.LayoutParams) layoutParams).leftMargin = (int) (((1 - f) * (i2 - r1)) + AbstractC1014050cO0.LIZJ);
        ((View) aUListenerS167S0300000_23.l2).requestLayout();
    }

    public static final void onAnimationUpdate$1(AUListenerS167S0300000_23 aUListenerS167S0300000_23, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i = AbstractC1014050cO0.LIZIZ;
        float f = (iIntValue * 1.0f) / AbstractC1014050cO0.LJ;
        ((View) aUListenerS167S0300000_23.l0).getLayoutParams().width = iIntValue + AbstractC1014050cO0.LIZLLL;
        ((View) aUListenerS167S0300000_23.l0).requestLayout();
        ((View) aUListenerS167S0300000_23.l1).setAlpha(f);
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS167S0300000_23.l2).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        int i2 = AbstractC1014050cO0.LIZIZ;
        ((RelativeLayout.LayoutParams) layoutParams).leftMargin = (int) (((1 - f) * (i2 - r1)) + AbstractC1014050cO0.LIZJ);
        ((View) aUListenerS167S0300000_23.l2).requestLayout();
    }

    public AUListenerS167S0300000_23(View view, View view2, RemoteImageView remoteImageView, int i) {
        this.$t = i;
        this.l0 = view;
        this.l1 = view2;
        this.l2 = remoteImageView;
    }
}
