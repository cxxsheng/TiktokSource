package X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657660Pk9 {
    public InterfaceC657760PkJ LIZ;
    public int LIZIZ;
    public int LIZJ;
    public ValueAnimator LIZLLL;
    public ValueAnimator LJ;
    public Function1<? super Integer, Unit> LJFF;
    public final long LJI;

    public C657660Pk9(InterfaceC657760PkJ drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LIZ = drawable;
        this.LJI = 1500L;
    }

    public final ValueAnimator LIZ(int i, int i2, ValueAnimator valueAnimator) {
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        valueAnimatorOfObject.setInterpolator(new LinearInterpolator());
        valueAnimatorOfObject.setDuration(this.LJI);
        valueAnimatorOfObject.start();
        return valueAnimatorOfObject;
    }
}
