package Y;

import X.C879060YTt;
import X.C879120YTz;
import X.C901840ZJj;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.view.SearchLiveCircleView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AUListenerS219S0200000_21 implements ValueAnimator.AnimatorUpdateListener {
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

    public AUListenerS219S0200000_21(C879060YTt c879060YTt, int i) {
        this.$t = i;
        this.l1 = c879060YTt;
        this.l0 = new C879120YTz();
    }

    public static final void onAnimationUpdate$1(AUListenerS219S0200000_21 aUListenerS219S0200000_21, ValueAnimator animation) {
        SearchLiveCircleView searchLiveCircleView;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((C879120YTz) aUListenerS219S0200000_21.l0).LIZ() || !((C879060YTt) aUListenerS219S0200000_21.l1).LJIIJJI) {
            return;
        }
        float animatedFraction = animation.getAnimatedFraction();
        if (animatedFraction <= 0.5f && (searchLiveCircleView = ((C879060YTt) aUListenerS219S0200000_21.l1).LJFF) != null) {
            searchLiveCircleView.setFraction(animatedFraction);
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS219S0200000_21 aUListenerS219S0200000_21, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ((View) aUListenerS219S0200000_21.l0).setAlpha(0.0f);
        ((View) aUListenerS219S0200000_21.l0).requestLayout();
        View view = ((C901840ZJj) aUListenerS219S0200000_21.l1).y;
        if (view != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setTranslationY(((Float) animatedValue).floatValue());
        }
        View view2 = ((C901840ZJj) aUListenerS219S0200000_21.l1).y;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS219S0200000_21 aUListenerS219S0200000_21, ValueAnimator animation) {
        float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((C879120YTz) aUListenerS219S0200000_21.l0).LIZ() || !((C879060YTt) aUListenerS219S0200000_21.l1).LJIIJJI) {
            return;
        }
        float animatedFraction = animation.getAnimatedFraction();
        if (animatedFraction <= 0.3f) {
            f = 1.0f - ((animatedFraction / 0.3f) * 0.08f);
        } else {
            f = 0.92f + (((animatedFraction - 0.3f) / 0.7f) * 0.08f);
        }
        View view = ((C879060YTt) aUListenerS219S0200000_21.l1).LJ;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            view.setScaleX(f);
            View view2 = ((C879060YTt) aUListenerS219S0200000_21.l1).LJ;
            Intrinsics.checkNotNull(view2);
            view2.setScaleY(f);
        }
    }

    public AUListenerS219S0200000_21(View view, C901840ZJj c901840ZJj, int i) {
        this.$t = i;
        this.l0 = view;
        this.l1 = c901840ZJj;
    }
}
