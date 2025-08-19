package X;

import Y.ATListenerS5S0100002_1;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.043s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10789043s {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view) {
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS5S0100002_1(view, view.getAlpha(), 2));
        }
    }

    @JvmStatic
    public static final void LIZLLL(View view, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }

    @JvmStatic
    public static final void LJ(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }

    @JvmStatic
    public static final ValueAnimator LIZIZ(int i, int i2, int i3, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 358));
        valueAnimatorOfInt.setDuration(i3);
        valueAnimatorOfInt.setTarget(view);
        return valueAnimatorOfInt;
    }

    @JvmStatic
    public static final void LIZJ(final View view, long j, float f, final float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (f2 == 1.0f) {
            view.setVisibility(0);
        }
        view.setAlpha(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.043t
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (f2 == 0.0f) {
                    view.setVisibility(4);
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    public static void LJFF(View view, Drawable drawable, int i, int i2, long j) {
        if (i == i2 || drawable == null) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(drawable).mutate()");
        if (drawableMutate instanceof GradientDrawable) {
            ((GradientDrawable) drawableMutate).setColor(i2);
        }
        valueAnimatorOfObject.addUpdateListener(new AUListenerS208S0200000_1(view, drawableMutate, 53));
        valueAnimatorOfObject.setDuration(j);
        valueAnimatorOfObject.start();
    }
}
