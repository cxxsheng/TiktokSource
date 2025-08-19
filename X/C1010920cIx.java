package X;

import Y.AUListenerS208S0100000_23;
import android.animation.ValueAnimator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010920cIx {
    public final List<C1010950cJ0> LIZ;
    public final ValueAnimator LIZIZ;
    public final AUListenerS208S0100000_23 LIZJ;

    public final void LIZ() {
        this.LIZIZ.cancel();
        this.LIZIZ.removeUpdateListener(this.LIZJ);
        for (C1010950cJ0 c1010950cJ0 : this.LIZ) {
            c1010950cJ0.LIZ.setTranslationY(c1010950cJ0.LJ);
            c1010950cJ0.LIZ.setAlpha(1.0f);
        }
    }

    public C1010920cIx(List<C1010950cJ0> multiViewAnimList) {
        Intrinsics.checkNotNullParameter(multiViewAnimList, "multiViewAnimList");
        this.LIZ = multiViewAnimList;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 600);
        valueAnimatorOfInt.setDuration(600);
        this.LIZIZ = valueAnimatorOfInt;
        this.LIZJ = new AUListenerS208S0100000_23(this, 9);
    }
}
