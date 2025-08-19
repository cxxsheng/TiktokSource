package Y;

import X.C1112604Gr;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.setting.theme.views.ThemedGradAnimView;
import com.ss.android.ugc.aweme.ug_common.flip.FlipTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public class AUListenerS0S0202000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public int i3;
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
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS0S0202000_1 aUListenerS0S0202000_1, ValueAnimator it) {
        int i;
        Intrinsics.checkNotNullParameter(it, "it");
        ArgbEvaluatorCompat argbEvaluatorCompat = ArgbEvaluatorCompat.getInstance();
        float animatedFraction = it.getAnimatedFraction();
        Integer numValueOf = Integer.valueOf(aUListenerS0S0202000_1.i2);
        C1112604Gr c1112604Gr = (C1112604Gr) aUListenerS0S0202000_1.l0;
        if (aUListenerS0S0202000_1.i3 == 0) {
            i = c1112604Gr.LIZIZ;
        } else {
            i = c1112604Gr.LIZ;
        }
        Integer numEvaluate = argbEvaluatorCompat.evaluate(animatedFraction, numValueOf, Integer.valueOf(i));
        ThemedGradAnimView themedGradAnimView = (ThemedGradAnimView) aUListenerS0S0202000_1.l1;
        Intrinsics.checkNotNull(numEvaluate);
        themedGradAnimView.setBackgroundColor(numEvaluate.intValue());
    }

    public static final void onAnimationUpdate$4(AUListenerS0S0202000_1 aUListenerS0S0202000_1, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        View view = (View) aUListenerS0S0202000_1.l0;
        view.setAlpha(animatedFraction);
        view.requestLayout();
        View view2 = (View) aUListenerS0S0202000_1.l1;
        view2.getLayoutParams().height = (int) (aUListenerS0S0202000_1.i2 + (aUListenerS0S0202000_1.i3 * animatedFraction));
        view2.requestLayout();
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0202000_1 aUListenerS0S0202000_1, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS0S0202000_1.l0).setScaleX(fFloatValue);
        ((View) aUListenerS0S0202000_1.l0).setScaleY(fFloatValue);
        float f = 1;
        float f2 = 2;
        ((View) aUListenerS0S0202000_1.l0).setTranslationX(((Rect) aUListenerS0S0202000_1.l1).left + ((aUListenerS0S0202000_1.i2 * (fFloatValue - f)) / f2));
        ((View) aUListenerS0S0202000_1.l0).setTranslationY(((Rect) aUListenerS0S0202000_1.l1).top + ((aUListenerS0S0202000_1.i3 * (f - fFloatValue)) / f2));
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0202000_1 aUListenerS0S0202000_1, ValueAnimator it) {
        Float f;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null && f.floatValue() >= 0.0f && f.floatValue() <= 1.0f) {
            Object objEvaluate = ((ArgbEvaluator) aUListenerS0S0202000_1.l0).evaluate(f.floatValue(), Integer.valueOf(aUListenerS0S0202000_1.i2), Integer.valueOf(aUListenerS0S0202000_1.i3));
            if ((objEvaluate instanceof Integer) && (num = (Integer) objEvaluate) != null) {
                ((View) aUListenerS0S0202000_1.l1).setBackgroundColor(num.intValue());
            }
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS0S0202000_1 aUListenerS0S0202000_1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue instanceof Float) {
            FlipTextView flipTextView = (FlipTextView) aUListenerS0S0202000_1.l0;
            List list = (List) aUListenerS0S0202000_1.l1;
            int i = aUListenerS0S0202000_1.i2;
            int i2 = aUListenerS0S0202000_1.i3;
            float fFloatValue = ((Number) animatedValue).floatValue();
            if (flipTextView.getMeasuredHeight() != 0) {
                int measuredHeight = (int) ((i2 - i) * flipTextView.getMeasuredHeight() * fFloatValue);
                int measuredHeight2 = measuredHeight / flipTextView.getMeasuredHeight();
                flipTextView.g = (-measuredHeight) % flipTextView.getMeasuredHeight();
                flipTextView.getMeasuredHeight();
                int i3 = i + measuredHeight2;
                flipTextView.f = (String) list.get(RangesKt___RangesKt.coerceAtMost(i3, list.size() - 1));
                flipTextView.e = (String) list.get(RangesKt___RangesKt.coerceAtMost(i3 + 1, list.size() - 1));
                flipTextView.invalidate();
                return;
            }
            return;
        }
        ALog.i("FlipTextView", "invalid animator");
    }

    public AUListenerS0S0202000_1(int i, Object obj, int i2, Object obj2, int i3) {
        this.$t = i3;
        this.i2 = i;
        this.l0 = obj;
        this.i3 = i2;
        this.l1 = obj2;
    }
}
