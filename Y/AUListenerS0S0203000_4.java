package Y;

import X.C08GY;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS0S0203000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0203000_4 aUListenerS0S0203000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        GradientDrawable gradientDrawable = (GradientDrawable) aUListenerS0S0203000_4.l0;
        if (gradientDrawable != null) {
            Integer numEvaluate = ArgbEvaluatorCompat.getInstance().evaluate(fFloatValue, Integer.valueOf(aUListenerS0S0203000_4.i2), Integer.valueOf(aUListenerS0S0203000_4.i3));
            Intrinsics.checkNotNullExpressionValue(numEvaluate, "evaluate(...)");
            gradientDrawable.setColor(numEvaluate.intValue());
        }
        AppCompatButton appCompatButton = (AppCompatButton) aUListenerS0S0203000_4.l1;
        if (appCompatButton != null) {
            Integer numEvaluate2 = ArgbEvaluatorCompat.getInstance().evaluate(fFloatValue, Integer.valueOf(aUListenerS0S0203000_4.i4), (Integer) (-1));
            Intrinsics.checkNotNullExpressionValue(numEvaluate2, "evaluate(...)");
            appCompatButton.setTextColor(numEvaluate2.intValue());
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0203000_4 aUListenerS0S0203000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        GradientDrawable gradientDrawable = (GradientDrawable) aUListenerS0S0203000_4.l0;
        if (gradientDrawable != null) {
            Integer numEvaluate = ArgbEvaluatorCompat.getInstance().evaluate(fFloatValue, Integer.valueOf(aUListenerS0S0203000_4.i2), Integer.valueOf(aUListenerS0S0203000_4.i3));
            Intrinsics.checkNotNullExpressionValue(numEvaluate, "evaluate(...)");
            gradientDrawable.setColor(numEvaluate.intValue());
        }
        AppCompatButton appCompatButton = ((C08GY) aUListenerS0S0203000_4.l1).h;
        if (appCompatButton != null) {
            Integer numEvaluate2 = ArgbEvaluatorCompat.getInstance().evaluate(fFloatValue, Integer.valueOf(aUListenerS0S0203000_4.i4), (Integer) (-1));
            Intrinsics.checkNotNullExpressionValue(numEvaluate2, "evaluate(...)");
            appCompatButton.setTextColor(numEvaluate2.intValue());
        }
    }

    public AUListenerS0S0203000_4(Object obj, int i, int i2, Object obj2, int i3, int i4) {
        this.$t = i4;
        this.l0 = obj;
        this.i2 = i;
        this.i3 = i2;
        this.l1 = obj2;
        this.i4 = i3;
    }
}
