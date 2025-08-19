package Y;

import X.C19Z4;
import X.C21388618gL;
import X.C21547019Eb;
import X.C21586219Td;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.gesture.SplashGestureInteractView;
import com.ss.android.excitingvideo.sdk.ExcitingVideoNativeFragmentV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AUListenerS227S0100000_44 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onAnimationUpdate$0(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        ((Function1) aUListenerS227S0100000_44.l0).invoke(valueAnimator);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final /* synthetic */ void onAnimationUpdate(ValueAnimator valueAnimator) {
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
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
        }
    }

    public AUListenerS227S0100000_44(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AUListenerS227S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$3(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsLynxBtnMigratorController) aUListenerS227S0100000_44.l0).LJJLJ().requestLayout();
    }

    public static final void onAnimationUpdate$4(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        C21586219Td c21586219Td = (C21586219Td) aUListenerS227S0100000_44.l0;
        c21586219Td.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (iIntValue > 0) {
            c21586219Td.r.setHeight(iIntValue);
        }
    }

    public static final void onAnimationUpdate$5(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        C21586219Td c21586219Td = (C21586219Td) aUListenerS227S0100000_44.l0;
        c21586219Td.s.setVisibility(0);
        c21586219Td.s.setHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public static final void onAnimationUpdate$1(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        SplashGestureInteractView this$0 = (SplashGestureInteractView) aUListenerS227S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = this$0.f;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        NormalAdButton normalAdButton = this$0.e;
        if (normalAdButton != null) {
            normalAdButton.setAlpha(fFloatValue);
        }
    }

    public static final void onAnimationUpdate$10(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        C21388618gL c21388618gL = (C21388618gL) aUListenerS227S0100000_44.l0;
        Paint paint = c21388618gL.a;
        if (paint == null) {
            return;
        }
        paint.setColor(c21388618gL.c);
        ((C21388618gL) aUListenerS227S0100000_44.l0).a.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public static final void onAnimationUpdate$11(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        if (((C21388618gL) aUListenerS227S0100000_44.l0).g == null) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C21388618gL c21388618gL = (C21388618gL) aUListenerS227S0100000_44.l0;
        float f = c21388618gL.i * fFloatValue;
        float f2 = fFloatValue * c21388618gL.j;
        RectF rectF = c21388618gL.g;
        Rect rect = c21388618gL.k;
        rectF.left = rect.left - f;
        rectF.right = rect.right + f;
        rectF.top = rect.top - f2;
        rectF.bottom = rect.bottom + f2;
        c21388618gL.invalidate();
    }

    public static final void onAnimationUpdate$12(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        C21388618gL c21388618gL = (C21388618gL) aUListenerS227S0100000_44.l0;
        Paint paint = c21388618gL.b;
        if (paint == null) {
            return;
        }
        paint.setColor(c21388618gL.c);
        ((C21388618gL) aUListenerS227S0100000_44.l0).b.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public static final void onAnimationUpdate$13(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        C21388618gL c21388618gL = (C21388618gL) aUListenerS227S0100000_44.l0;
        Paint paint = c21388618gL.b;
        if (paint == null) {
            return;
        }
        paint.setColor(c21388618gL.c);
        ((C21388618gL) aUListenerS227S0100000_44.l0).b.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    public static final void onAnimationUpdate$2(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams;
        ExcitingVideoNativeFragmentV2 this$0 = (ExcitingVideoNativeFragmentV2) aUListenerS227S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0._$_findCachedViewById(R.id.v79) != null) {
            View view_$_findCachedViewById = this$0._$_findCachedViewById(R.id.v79);
            if (view_$_findCachedViewById != null) {
                layoutParams = view_$_findCachedViewById.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).addRule(10, -1);
        }
    }

    public static final void onAnimationUpdate$6(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        View view;
        C19Z4 c19z4 = (C19Z4) aUListenerS227S0100000_44.l0;
        c19z4.getClass();
        if ((valueAnimator.getAnimatedValue() instanceof Float) && (view = c19z4.u) != null) {
            view.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
            c19z4.u.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            C21547019Eb c21547019Eb = (C21547019Eb) aUListenerS227S0100000_44.l0;
            int iIntValue = num.intValue();
            View view = c21547019Eb.f;
            if (view != null) {
                view.setBackgroundColor(iIntValue);
            }
        }
    }

    public static final void onAnimationUpdate$8(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        if (((C21388618gL) aUListenerS227S0100000_44.l0).e == null) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C21388618gL c21388618gL = (C21388618gL) aUListenerS227S0100000_44.l0;
        float f = c21388618gL.i * fFloatValue;
        float f2 = fFloatValue * c21388618gL.j;
        RectF rectF = c21388618gL.e;
        Rect rect = c21388618gL.k;
        rectF.left = rect.left - f;
        rectF.right = rect.right + f;
        rectF.top = rect.top - f2;
        rectF.bottom = rect.bottom + f2;
        c21388618gL.invalidate();
    }

    public static final void onAnimationUpdate$9(AUListenerS227S0100000_44 aUListenerS227S0100000_44, ValueAnimator valueAnimator) {
        C21388618gL c21388618gL = (C21388618gL) aUListenerS227S0100000_44.l0;
        Paint paint = c21388618gL.a;
        if (paint == null) {
            return;
        }
        paint.setColor(c21388618gL.c);
        ((C21388618gL) aUListenerS227S0100000_44.l0).a.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
