package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03hA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C952503hA {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(float f, float f2) {
        return Math.min(Math.max((long) (Math.abs(f2 - f) / 2.0f), 200L), 800L);
    }

    public static void LIZLLL(float f, View view) {
        if (view != null && (view.getBackground() instanceof GradientDrawable)) {
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    public static void LJ(float f, float f2, View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) f;
            layoutParams.height = (int) f2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static ValueAnimator LIZJ(int i, int i2, final ConstraintLayout curView, final Function0 function0) {
        Intrinsics.checkNotNullParameter(curView, "curView");
        float f = i;
        float f2 = i2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        final float translationX = curView.getTranslationX();
        valueAnimatorOfFloat.setDuration(LIZ(f, f2));
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) curView, 21));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03aU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                curView.setTranslationX(translationX);
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public static ValueAnimator LIZIZ(int i, int i2, int i3, Function1 updatePosition, final Function0 function0) {
        Intrinsics.checkNotNullParameter(updatePosition, "updatePosition");
        float f = i;
        float f2 = i2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(LIZ(f, f2));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i3, updatePosition, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03ai
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }
}
