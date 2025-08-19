package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C952603hB {
    public final Function3<Float, Float, Float, Unit> LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public final ValueAnimator LJ;
    public final ValueAnimator LJFF;
    public final ValueAnimator LJI;

    public final Animator LIZ() {
        AnimatorSet animatorSet = new AnimatorSet();
        this.LJ.addUpdateListener(new AUListenerS189S0100000_1(this, 18));
        this.LJFF.addUpdateListener(new AUListenerS189S0100000_1(this, 19));
        this.LJI.addUpdateListener(new AUListenerS189S0100000_1(this, 20));
        animatorSet.playTogether(this.LJ, this.LJFF, this.LJI);
        return animatorSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C952603hB(float f, float f2, float f3, float f4, float f5, float f6, Function3<? super Float, ? super Float, ? super Float, Unit> updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        this.LIZ = updateListener;
        this.LIZIZ = f;
        this.LIZJ = f3;
        this.LIZLLL = f5;
        this.LJ = ValueAnimator.ofFloat(f, f2);
        this.LJFF = ValueAnimator.ofFloat(f3, f4);
        this.LJI = ValueAnimator.ofFloat(f5, f6);
    }
}
