package Y;

import android.animation.ValueAnimator;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class AUListenerS59S0400000_1 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onAnimationUpdate$1(AUListenerS59S0400000_1 aUListenerS59S0400000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS59S0400000_1.l0).setTranslationX((((Ref.IntRef) aUListenerS59S0400000_1.l1).element * 0.75f) - ((((Float) animatedValue).floatValue() * ((Ref.IntRef) aUListenerS59S0400000_1.l1).element) / 2.0f));
        View view = (View) aUListenerS59S0400000_1.l2;
        Object animatedValue2 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue2).floatValue() / 2.0f);
        Object animatedValue3 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS59S0400000_1.l2).setTranslationX(((Ref.IntRef) aUListenerS59S0400000_1.l1).element * (-0.25f) * ((Float) animatedValue3).floatValue());
        Object animatedValue4 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue4).floatValue() == 1.0f) {
            ((Function0) aUListenerS59S0400000_1.l3).invoke();
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS59S0400000_1 aUListenerS59S0400000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS59S0400000_1.l0).setTranslationX((((Ref.IntRef) aUListenerS59S0400000_1.l1).element * 0.75f) - ((((Float) animatedValue).floatValue() * ((Ref.IntRef) aUListenerS59S0400000_1.l1).element) / 2.0f));
        View view = (View) aUListenerS59S0400000_1.l2;
        Object animatedValue2 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleX(((Float) animatedValue2).floatValue() / 2.0f);
        Object animatedValue3 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS59S0400000_1.l2).setTranslationX(((Ref.IntRef) aUListenerS59S0400000_1.l1).element * (-0.25f) * ((Float) animatedValue3).floatValue());
        Object animatedValue4 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue4).floatValue() == 1.0f) {
            ((Function0) aUListenerS59S0400000_1.l3).invoke();
        }
    }

    public static final void onAnimationUpdate$3(AUListenerS59S0400000_1 aUListenerS59S0400000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = (View) aUListenerS59S0400000_1.l0;
        int i = ((Ref.IntRef) aUListenerS59S0400000_1.l1).element;
        float f = 1;
        float f2 = (fFloatValue * f) / 2.0f;
        view.setTranslationX((i * 0.75f) - (i * f2));
        ((View) aUListenerS59S0400000_1.l2).setScaleX(f - f2);
        ((View) aUListenerS59S0400000_1.l2).setTranslationX(((Ref.IntRef) aUListenerS59S0400000_1.l1).element * (-0.25f) * fFloatValue);
        Object animatedValue2 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue2).floatValue() == 1.0f) {
            ((Function0) aUListenerS59S0400000_1.l3).invoke();
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS59S0400000_1 aUListenerS59S0400000_1, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS59S0400000_1.l0).setTranslationY((((Ref.IntRef) aUListenerS59S0400000_1.l1).element * 0.75f) - ((((Float) animatedValue).floatValue() * ((Ref.IntRef) aUListenerS59S0400000_1.l1).element) / 2.0f));
        View view = (View) aUListenerS59S0400000_1.l2;
        Object animatedValue2 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        view.setScaleY(1.0f - (((Float) animatedValue2).floatValue() / 2.0f));
        Object animatedValue3 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        ((View) aUListenerS59S0400000_1.l2).setTranslationY(((Ref.IntRef) aUListenerS59S0400000_1.l1).element * (-0.25f) * ((Float) animatedValue3).floatValue());
        Object animatedValue4 = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue4).floatValue() == 1.0f) {
            ((Function0) aUListenerS59S0400000_1.l3).invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AUListenerS59S0400000_1(View view, View view2, Ref.IntRef intRef, View view3, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = view;
        this.l1 = view2;
        this.l2 = intRef;
        this.l3 = view3;
    }
}
