package X;

import Y.ATListenerS5S0100002_1;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0200000_1;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;

/* renamed from: X.043q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10787043q {
    public static void LIZ(View view) {
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS5S0100002_1(view, view.getAlpha(), 1));
        }
    }

    public static ValueAnimator LIZIZ(int i, int i2, int i3, View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 269));
        valueAnimatorOfInt.setDuration(i3);
        valueAnimatorOfInt.setTarget(view);
        return valueAnimatorOfInt;
    }

    public static void LIZJ(View view, Drawable drawable, int i, int i2, long j) {
        if (i != i2) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            if (drawableMutate instanceof GradientDrawable) {
                ((GradientDrawable) drawableMutate).setColor(i2);
            }
            valueAnimatorOfObject.addUpdateListener(new AUListenerS208S0200000_1(view, drawableMutate, 47));
            valueAnimatorOfObject.setDuration(j);
            valueAnimatorOfObject.start();
        }
    }
}
