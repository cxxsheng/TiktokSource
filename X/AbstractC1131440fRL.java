package X;

import android.animation.Animator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1131440fRL implements InterfaceC1130010fP2, InterfaceC1128660fMr {
    public final int a = 4;

    public abstract boolean LJJJZ();

    @Override // X.InterfaceC1128660fMr
    public abstract void LLIFFJFJJ(C1129790fOg c1129790fOg, Animator.AnimatorListener animatorListener);

    @Override // X.InterfaceC1128660fMr
    public void updateProgress(float f) {
    }

    @Override // X.InterfaceC1128660fMr
    public void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC1130010fP2
    public void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        int i = this.a;
        int i2 = C1132200fSZ.c;
        if (i == C1132450fSy.LIZ().getPriority()) {
            show();
        } else {
            hide();
        }
    }
}
