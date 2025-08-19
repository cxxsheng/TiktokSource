package Y;

import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.ec.window.base.widget.WindowControllableAppBarSnapBehavior;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes7.dex */
public class AUListenerS164S0300000_14 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NoSuchMethodException, SecurityException {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS164S0300000_14 aUListenerS164S0300000_14, ValueAnimator valueAnimator) throws NoSuchMethodException, SecurityException {
        Integer num;
        Object animatedValue = null;
        if (valueAnimator != null) {
            animatedValue = valueAnimator.getAnimatedValue();
        }
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((WindowControllableAppBarSnapBehavior) ((CoordinatorLayout.Behavior) aUListenerS164S0300000_14.l0)).snapTo(num.intValue(), (CoordinatorLayout) aUListenerS164S0300000_14.l1, (AppBarLayout) aUListenerS164S0300000_14.l2);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS164S0300000_14 aUListenerS164S0300000_14, ValueAnimator valueAnimator) throws NoSuchMethodException, SecurityException {
        Integer num;
        Object animatedValue = null;
        if (valueAnimator != null) {
            animatedValue = valueAnimator.getAnimatedValue();
        }
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ((WindowControllableAppBarSnapBehavior) ((CoordinatorLayout.Behavior) aUListenerS164S0300000_14.l0)).snapTo(num.intValue(), (CoordinatorLayout) aUListenerS164S0300000_14.l1, (AppBarLayout) aUListenerS164S0300000_14.l2);
        }
    }

    public AUListenerS164S0300000_14(CoordinatorLayout.Behavior behavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
        this.$t = i;
        this.l0 = behavior;
        this.l1 = coordinatorLayout;
        this.l2 = appBarLayout;
    }
}
