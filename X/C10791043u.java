package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.043u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10791043u {
    public static final Animator LIZ(int i, int i2, long j, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        valueAnimatorOfObject.setDuration(j);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1(drawable, 1));
        return valueAnimatorOfObject;
    }

    public static final Animator LIZIZ(int i, int i2, long j, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        valueAnimatorOfObject.setDuration(j);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1(textView, 0));
        return valueAnimatorOfObject;
    }
}
