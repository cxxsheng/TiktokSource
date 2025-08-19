package X;

import Y.AUListenerS199S0100000_14;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7O, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7O {
    public final View LIZ;
    public final View LIZIZ;
    public final AnimatorSet LIZJ;
    public final ValueAnimator LIZLLL;
    public final ValueAnimator LJ;

    public C0N7O(C0N40 currentView, C0N40 lastView) {
        Intrinsics.checkNotNullParameter(currentView, "currentView");
        Intrinsics.checkNotNullParameter(lastView, "lastView");
        this.LIZ = currentView;
        this.LIZIZ = lastView;
        this.LIZJ = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(this, 25));
        this.LIZLLL = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(250L);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS199S0100000_14(this, 24));
        this.LJ = valueAnimatorOfFloat2;
    }
}
