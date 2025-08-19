package Y;

import android.animation.ValueAnimator;
import com.ss.android.ad.splash.core.ui.compliance.slide.ArrowDrawable;
import com.ss.android.ugc.aweme.memories.flashback.ImageAutoPlayViewPager;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v1.presenter.DrawPendantExtendPresenter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AUListenerS25S0101000_20 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws IllegalAccessException, IllegalArgumentException {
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
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
        }
    }

    public AUListenerS25S0101000_20(ImageAutoPlayViewPager imageAutoPlayViewPager, int i) {
        this.$t = i;
        this.l0 = imageAutoPlayViewPager;
    }

    public static final void onAnimationUpdate$0(AUListenerS25S0101000_20 aUListenerS25S0101000_20, ValueAnimator valueAnimator) {
        ArrowDrawable this$0 = (ArrowDrawable) aUListenerS25S0101000_20.l0;
        int i = aUListenerS25S0101000_20.i1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        float[] fArr = this$0.f;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        fArr[i] = ((Float) animatedValue).floatValue();
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$1(AUListenerS25S0101000_20 aUListenerS25S0101000_20, ValueAnimator valueAnimator) {
        ArrowDrawable this$0 = (ArrowDrawable) aUListenerS25S0101000_20.l0;
        int i = aUListenerS25S0101000_20.i1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int[] iArr = this$0.g;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        iArr[i] = ((Integer) animatedValue).intValue();
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$2(AUListenerS25S0101000_20 aUListenerS25S0101000_20, ValueAnimator valueAnimator) {
        ArrowDrawable this$0 = (ArrowDrawable) aUListenerS25S0101000_20.l0;
        int i = aUListenerS25S0101000_20.i1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int[] iArr = this$0.g;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        iArr[i] = ((Integer) animatedValue).intValue();
        this$0.invalidateSelf();
    }

    public static final void onAnimationUpdate$4(AUListenerS25S0101000_20 aUListenerS25S0101000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((DrawPendantExtendPresenter) aUListenerS25S0101000_20.l0).T().getLayoutParams().width = ((Integer) animatedValue).intValue();
        ((DrawPendantExtendPresenter) aUListenerS25S0101000_20.l0).T().setX(aUListenerS25S0101000_20.i1 - r2);
        ((DrawPendantExtendPresenter) aUListenerS25S0101000_20.l0).T().requestLayout();
    }

    public static final void onAnimationUpdate$5(AUListenerS25S0101000_20 aUListenerS25S0101000_20, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((DrawPendantExtendPresenter) aUListenerS25S0101000_20.l0).T().getLayoutParams().width = ((Integer) animatedValue).intValue();
        ((DrawPendantExtendPresenter) aUListenerS25S0101000_20.l0).T().setX(aUListenerS25S0101000_20.i1 - r2);
        ((DrawPendantExtendPresenter) aUListenerS25S0101000_20.l0).T().requestLayout();
    }

    public static final void onAnimationUpdate$3(AUListenerS25S0101000_20 aUListenerS25S0101000_20, ValueAnimator animation) throws IllegalAccessException, IllegalArgumentException {
        List list;
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((ArrayList) ((ImageAutoPlayViewPager) aUListenerS25S0101000_20.l0).a).size() <= 0) {
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        int i = iIntValue - aUListenerS25S0101000_20.i1;
        aUListenerS25S0101000_20.i1 = iIntValue;
        if (((ImageAutoPlayViewPager) aUListenerS25S0101000_20.l0).isFakeDragging()) {
            ImageAutoPlayViewPager imageAutoPlayViewPager = (ImageAutoPlayViewPager) aUListenerS25S0101000_20.l0;
            if (imageAutoPlayViewPager.f == null) {
                imageAutoPlayViewPager.f = imageAutoPlayViewPager.getViewPagerItems();
            }
            ImageAutoPlayViewPager imageAutoPlayViewPager2 = (ImageAutoPlayViewPager) aUListenerS25S0101000_20.l0;
            Field field = imageAutoPlayViewPager2.f;
            if (field != null) {
                Intrinsics.checkNotNull(imageAutoPlayViewPager2, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
                Object obj = field.get(imageAutoPlayViewPager2);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                list = (List) obj;
            } else {
                list = null;
            }
            ImageAutoPlayViewPager imageAutoPlayViewPager3 = (ImageAutoPlayViewPager) aUListenerS25S0101000_20.l0;
            if (list != null && !list.isEmpty()) {
                imageAutoPlayViewPager3.fakeDragBy(i * (-1.0f));
            }
        }
    }

    public AUListenerS25S0101000_20(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
