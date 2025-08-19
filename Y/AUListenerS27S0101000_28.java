package Y;

import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackLoadMoreFrameLayout;

/* loaded from: classes22.dex */
public class AUListenerS27S0101000_28 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS27S0101000_28 aUListenerS27S0101000_28, ValueAnimator valueAnimator) {
        int iPow;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int viewPagerMarginTop = ((LoadMoreFrameLayout) aUListenerS27S0101000_28.l0).getViewPagerMarginTop();
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) aUListenerS27S0101000_28.l0;
        if (animatedFraction == 1.0f) {
            iPow = -viewPagerMarginTop;
        } else {
            iPow = (int) (((1.0d - Math.pow(animatedFraction, 3.0d)) * aUListenerS27S0101000_28.i1) - ((LoadMoreFrameLayout) aUListenerS27S0101000_28.l0).getViewPagerMarginTop());
        }
        loadMoreFrameLayout.setViewPagerMarginTopByDelta(iPow);
    }

    public static final void onAnimationUpdate$2(AUListenerS27S0101000_28 aUListenerS27S0101000_28, ValueAnimator valueAnimator) {
        int iPow;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int viewPagerMarginTop = ((FallbackLoadMoreFrameLayout) aUListenerS27S0101000_28.l0).getViewPagerMarginTop();
        FallbackLoadMoreFrameLayout fallbackLoadMoreFrameLayout = (FallbackLoadMoreFrameLayout) aUListenerS27S0101000_28.l0;
        if (animatedFraction == 1.0f) {
            iPow = -viewPagerMarginTop;
        } else {
            iPow = (int) (((1.0d - Math.pow(animatedFraction, 3.0d)) * aUListenerS27S0101000_28.i1) - ((FallbackLoadMoreFrameLayout) aUListenerS27S0101000_28.l0).getViewPagerMarginTop());
        }
        fallbackLoadMoreFrameLayout.setViewPagerMarginTopByDelta(iPow);
    }

    public static final void onAnimationUpdate$0(AUListenerS27S0101000_28 aUListenerS27S0101000_28, ValueAnimator valueAnimator) {
        int viewPagerMarginTop;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int viewPagerMarginTop2 = ((LoadMoreFrameLayout) aUListenerS27S0101000_28.l0).getViewPagerMarginTop();
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) aUListenerS27S0101000_28.l0;
        if (animatedFraction == 1.0f) {
            viewPagerMarginTop = -(viewPagerMarginTop2 + loadMoreFrameLayout.k);
        } else {
            double dPow = 1.0d - Math.pow(animatedFraction, 3.0d);
            int i = aUListenerS27S0101000_28.i1;
            LoadMoreFrameLayout loadMoreFrameLayout2 = (LoadMoreFrameLayout) aUListenerS27S0101000_28.l0;
            viewPagerMarginTop = (int) ((dPow * (i + loadMoreFrameLayout2.k)) - (loadMoreFrameLayout2.getViewPagerMarginTop() + ((LoadMoreFrameLayout) aUListenerS27S0101000_28.l0).k));
        }
        loadMoreFrameLayout.setViewPagerMarginTopByDelta(viewPagerMarginTop);
    }

    public static final void onAnimationUpdate$3(AUListenerS27S0101000_28 aUListenerS27S0101000_28, ValueAnimator valueAnimator) {
        int viewPagerMarginTop;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        int viewPagerMarginTop2 = ((FallbackLoadMoreFrameLayout) aUListenerS27S0101000_28.l0).getViewPagerMarginTop();
        FallbackLoadMoreFrameLayout fallbackLoadMoreFrameLayout = (FallbackLoadMoreFrameLayout) aUListenerS27S0101000_28.l0;
        if (animatedFraction == 1.0f) {
            viewPagerMarginTop = -(viewPagerMarginTop2 + fallbackLoadMoreFrameLayout.k);
        } else {
            double dPow = 1.0d - Math.pow(animatedFraction, 3.0d);
            int i = aUListenerS27S0101000_28.i1;
            FallbackLoadMoreFrameLayout fallbackLoadMoreFrameLayout2 = (FallbackLoadMoreFrameLayout) aUListenerS27S0101000_28.l0;
            viewPagerMarginTop = (int) ((dPow * (i + fallbackLoadMoreFrameLayout2.k)) - (fallbackLoadMoreFrameLayout2.getViewPagerMarginTop() + ((FallbackLoadMoreFrameLayout) aUListenerS27S0101000_28.l0).k));
        }
        fallbackLoadMoreFrameLayout.setViewPagerMarginTopByDelta(viewPagerMarginTop);
    }

    public AUListenerS27S0101000_28(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
