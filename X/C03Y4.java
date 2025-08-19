package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.03Y4, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03Y4 {
    public static ValueAnimator LIZ(float f, float f2, long j, Function1 function1) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(function1, 238));
        return valueAnimatorOfFloat;
    }
}
