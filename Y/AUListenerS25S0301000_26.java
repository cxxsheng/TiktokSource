package Y;

import X.C1196180h7l;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AUListenerS25S0301000_26 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i3;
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

    public static final void onAnimationUpdate$0(AUListenerS25S0301000_26 aUListenerS25S0301000_26, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aUListenerS25S0301000_26.i3;
        Object animatedValue = ((ValueAnimator) aUListenerS25S0301000_26.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (f * ((Float) animatedValue).floatValue());
        Boolean bool = (Boolean) aUListenerS25S0301000_26.l1;
        if (bool != null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C1196180h7l c1196180h7l = (C1196180h7l) aUListenerS25S0301000_26.l2;
            c1196180h7l.setAlpha(c1196180h7l.s);
        }
        DmtTextView dmtTextView = ((C1196180h7l) aUListenerS25S0301000_26.l2).o;
        if (dmtTextView != null && (layoutParams2 = dmtTextView.getLayoutParams()) != null) {
            layoutParams2.width = iFloatValue;
        }
        View entranceView = ((C1196180h7l) aUListenerS25S0301000_26.l2).getEntranceView();
        if (entranceView != null && (layoutParams = entranceView.getLayoutParams()) != null) {
            layoutParams.width = iFloatValue + ((C1196180h7l) aUListenerS25S0301000_26.l2).getEntranceViewInitWidth();
        }
        DmtTextView dmtTextView2 = ((C1196180h7l) aUListenerS25S0301000_26.l2).o;
        if (dmtTextView2 != null) {
            dmtTextView2.requestLayout();
        }
        View entranceView2 = ((C1196180h7l) aUListenerS25S0301000_26.l2).getEntranceView();
        if (entranceView2 != null) {
            entranceView2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS25S0301000_26 aUListenerS25S0301000_26, ValueAnimator it) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aUListenerS25S0301000_26.i3;
        Object animatedValue = ((ValueAnimator) aUListenerS25S0301000_26.l0).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = (int) (f * ((Float) animatedValue).floatValue());
        Boolean bool = (Boolean) aUListenerS25S0301000_26.l1;
        if (bool != null && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ((C1196180h7l) aUListenerS25S0301000_26.l2).setAlpha(1.0f);
        }
        DmtTextView dmtTextView = ((C1196180h7l) aUListenerS25S0301000_26.l2).o;
        if (dmtTextView != null && (layoutParams2 = dmtTextView.getLayoutParams()) != null) {
            layoutParams2.width = iFloatValue;
        }
        View entranceView = ((C1196180h7l) aUListenerS25S0301000_26.l2).getEntranceView();
        if (entranceView != null && (layoutParams = entranceView.getLayoutParams()) != null) {
            layoutParams.width = ((C1196180h7l) aUListenerS25S0301000_26.l2).getEntranceViewInitWidth() + iFloatValue;
        }
        DmtTextView dmtTextView2 = ((C1196180h7l) aUListenerS25S0301000_26.l2).o;
        if (dmtTextView2 != null) {
            dmtTextView2.requestLayout();
        }
        View entranceView2 = ((C1196180h7l) aUListenerS25S0301000_26.l2).getEntranceView();
        if (entranceView2 != null) {
            entranceView2.requestLayout();
        }
    }

    public AUListenerS25S0301000_26(int i, ValueAnimator valueAnimator, Boolean bool, C1196180h7l c1196180h7l, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.l0 = valueAnimator;
        this.l1 = bool;
        this.l2 = c1196180h7l;
    }
}
