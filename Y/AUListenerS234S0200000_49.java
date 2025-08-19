package Y;

import X.C2287401EYl;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.bytedance.ies.ugc.aweme.dito.interact.BounceBehavior;
import com.bytedance.ies.ugc.aweme.dito.interact.BounceExpandBehavior;
import com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomWTTHalfScreenFragment;
import io.noties.markwon.core.spans.CustomCitationSpan;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AUListenerS234S0200000_49 implements ValueAnimator.AnimatorUpdateListener {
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
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        CircularProgressDrawable circularProgressDrawable = (CircularProgressDrawable) aUListenerS234S0200000_49.l1;
        C2287401EYl c2287401EYl = (C2287401EYl) aUListenerS234S0200000_49.l0;
        circularProgressDrawable.getClass();
        CircularProgressDrawable.LIZLLL(fFloatValue, c2287401EYl);
        ((CircularProgressDrawable) aUListenerS234S0200000_49.l1).LIZ(fFloatValue, (C2287401EYl) aUListenerS234S0200000_49.l0, false);
        ((CircularProgressDrawable) aUListenerS234S0200000_49.l1).invalidateSelf();
    }

    public static final void onAnimationUpdate$1(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS234S0200000_49.l0;
        ViewCompat.offsetTopAndBottom(view, iIntValue - view.getTop());
        BounceBehavior bounceBehavior = (BounceBehavior) aUListenerS234S0200000_49.l1;
        View view2 = (View) aUListenerS234S0200000_49.l0;
        bounceBehavior.getClass();
        bounceBehavior.LJIIL(view2.getTop(), view2);
    }

    public static final void onAnimationUpdate$2(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS234S0200000_49.l0;
        ViewCompat.offsetTopAndBottom(view, iIntValue - view.getTop());
        ((BounceExpandBehavior) aUListenerS234S0200000_49.l1).LJIILJJIL((View) aUListenerS234S0200000_49.l0);
    }

    public static final void onAnimationUpdate$3(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS234S0200000_49.l0;
        ViewCompat.offsetTopAndBottom(view, iIntValue - view.getTop());
        com.bytedance.locallife.dito.interact.BounceBehavior bounceBehavior = (com.bytedance.locallife.dito.interact.BounceBehavior) aUListenerS234S0200000_49.l1;
        View view2 = (View) aUListenerS234S0200000_49.l0;
        bounceBehavior.getClass();
        bounceBehavior.LJIIL(view2.getTop(), view2);
    }

    public static final void onAnimationUpdate$4(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        View view = (View) aUListenerS234S0200000_49.l0;
        ViewCompat.offsetTopAndBottom(view, iIntValue - view.getTop());
        ((com.bytedance.locallife.dito.interact.BounceExpandBehavior) aUListenerS234S0200000_49.l1).LJIILJJIL((View) aUListenerS234S0200000_49.l0);
    }

    public static final void onAnimationUpdate$5(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator it) {
        NestedScrollView nestedScrollView;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Scroller) aUListenerS234S0200000_49.l0).computeScrollOffset() && (nestedScrollView = ((FeedBottomWTTHalfScreenFragment) aUListenerS234S0200000_49.l1).x) != null) {
            nestedScrollView.scrollTo(0, ((Scroller) aUListenerS234S0200000_49.l0).getCurrY());
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator it) {
        float fFloatValue;
        Float f;
        CustomCitationSpan this$0 = (CustomCitationSpan) aUListenerS234S0200000_49.l0;
        TextView widget = (TextView) aUListenerS234S0200000_49.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widget, "$widget");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this$0.i = fFloatValue;
        widget.invalidate();
    }

    public static final void onAnimationUpdate$7(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator it) {
        float fFloatValue;
        Float f;
        CustomCitationSpan this$0 = (CustomCitationSpan) aUListenerS234S0200000_49.l0;
        TextView widget = (TextView) aUListenerS234S0200000_49.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widget, "$widget");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this$0.i = fFloatValue;
        widget.invalidate();
    }

    public static final void onAnimationUpdate$8(AUListenerS234S0200000_49 aUListenerS234S0200000_49, ValueAnimator it) {
        float fFloatValue;
        Float f;
        CustomCitationSpan this$0 = (CustomCitationSpan) aUListenerS234S0200000_49.l0;
        TextView widget = (TextView) aUListenerS234S0200000_49.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widget, "$widget");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this$0.i = fFloatValue;
        widget.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AUListenerS234S0200000_49(Object obj, V v, BounceBehavior<V> bounceBehavior) {
        this.$t = bounceBehavior;
        this.l0 = obj;
        this.l1 = v;
    }
}
