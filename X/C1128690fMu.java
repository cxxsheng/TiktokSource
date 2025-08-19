package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128690fMu implements InterfaceC1128640fMp {
    public final InterfaceC1126290fJ2 a;
    public boolean b;

    @Override // X.InterfaceC1128640fMp
    public final boolean isPendantFold() {
        return this.b;
    }

    public final InterfaceC1128760fN1 LJJLIIJ() {
        return (InterfaceC1128760fN1) this.a.LJJ(InterfaceC1128760fN1.class);
    }

    @Override // X.InterfaceC1128720fMx
    public final void LIZLLL(C1128110fLy c1128110fLy) {
        InterfaceC1128760fN1 interfaceC1128760fN1LJJLIIJ = LJJLIIJ();
        if (interfaceC1128760fN1LJJLIIJ != null) {
            interfaceC1128760fN1LJJLIIJ.LIZLLL(c1128110fLy);
        }
    }

    public C1128690fMu(C1126380fJB pContext) {
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        this.a = pContext;
        this.b = C1131490fRQ.LIZIZ();
    }

    @Override // X.InterfaceC1128720fMx
    public final void LJJIJL(boolean z, boolean z2, Animator.AnimatorListener animatorListener) {
        InterfaceC1128760fN1 interfaceC1128760fN1LJJLIIJ = LJJLIIJ();
        List<InterfaceC1128720fMx> listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1128760fN1.class);
        if (listLLJZIJLIL != null) {
            for (InterfaceC1128720fMx interfaceC1128720fMx : listLLJZIJLIL) {
                if (Intrinsics.areEqual(interfaceC1128760fN1LJJLIIJ, interfaceC1128720fMx)) {
                    interfaceC1128720fMx.LJJIJL(z, z2, animatorListener);
                } else {
                    interfaceC1128720fMx.LJJIJL(z, false, null);
                }
            }
        }
    }

    @Override // X.InterfaceC1128720fMx
    public final void LJJJZ(boolean z, boolean z2, Animator.AnimatorListener animatorListener) {
        InterfaceC1128760fN1 interfaceC1128760fN1LJJLIIJ = LJJLIIJ();
        List<InterfaceC1128720fMx> listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1128760fN1.class);
        if (listLLJZIJLIL != null) {
            for (InterfaceC1128720fMx interfaceC1128720fMx : listLLJZIJLIL) {
                if (Intrinsics.areEqual(interfaceC1128760fN1LJJLIIJ, interfaceC1128720fMx)) {
                    interfaceC1128720fMx.LJJJZ(z, z2, animatorListener);
                } else {
                    interfaceC1128720fMx.LJJJZ(z, false, null);
                }
            }
        }
    }

    @Override // X.InterfaceC1128640fMp
    public final void LLJJJJJIL(boolean z, boolean z2, boolean z3, final boolean z4, boolean z5, final boolean z6, final Animator.AnimatorListener animatorListener) {
        boolean z7;
        if (z == this.b && !z2) {
            if (animatorListener != null) {
                animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
                return;
            }
            return;
        }
        this.b = z;
        C1131490fRQ.LIZLLL(z);
        InterfaceC1126760fJn interfaceC1126760fJn = (InterfaceC1126760fJn) this.a.query(InterfaceC1126360fJ9.class);
        if (z) {
            if (interfaceC1126760fJn != null) {
                interfaceC1126760fJn.stopPendantCount();
            }
        } else if (interfaceC1126760fJn != null) {
            interfaceC1126760fJn.startPendantCount();
        }
        InterfaceC1126360fJ9 interfaceC1126360fJ9 = (InterfaceC1126360fJ9) this.a.query(InterfaceC1126360fJ9.class);
        if (interfaceC1126360fJ9 != null) {
            InterfaceC1128680fMt interfaceC1128680fMt = (InterfaceC1128680fMt) C1128380fMP.LIZ(InterfaceC1128680fMt.class);
            if (interfaceC1128680fMt != null && interfaceC1128680fMt.LLFFF()) {
                z7 = true;
            } else {
                z7 = false;
            }
            interfaceC1126360fJ9.LLIILZL(!z7);
        }
        if (z3) {
            if (z) {
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0fMv
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1128690fMu c1128690fMu = this.a;
                        boolean z8 = z6;
                        boolean z9 = z4;
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (z9) {
                            c1128690fMu.LJJIJL(false, z8, animatorListener2);
                            return;
                        }
                        InterfaceC1128760fN1 interfaceC1128760fN1LJJLIIJ = c1128690fMu.LJJLIIJ();
                        if (interfaceC1128760fN1LJJLIIJ == null) {
                            return;
                        }
                        interfaceC1128760fN1LJJLIIJ.LJJIJL(false, z8, animatorListener2);
                    }
                };
                if (z4) {
                    LJJJZ(true, z5, animatorListenerAdapter);
                    return;
                }
                InterfaceC1128760fN1 interfaceC1128760fN1LJJLIIJ = LJJLIIJ();
                if (interfaceC1128760fN1LJJLIIJ == null) {
                    return;
                }
                interfaceC1128760fN1LJJLIIJ.LJJJZ(true, z5, animatorListenerAdapter);
                return;
            }
            AnimatorListenerAdapter animatorListenerAdapter2 = new AnimatorListenerAdapter() { // from class: X.0fMw
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1128690fMu c1128690fMu = this.a;
                    boolean z8 = z6;
                    boolean z9 = z4;
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (z9) {
                        c1128690fMu.LJJJZ(false, z8, animatorListener2);
                        return;
                    }
                    InterfaceC1128760fN1 interfaceC1128760fN1LJJLIIJ2 = c1128690fMu.LJJLIIJ();
                    if (interfaceC1128760fN1LJJLIIJ2 == null) {
                        return;
                    }
                    interfaceC1128760fN1LJJLIIJ2.LJJJZ(false, z8, animatorListener2);
                }
            };
            if (z4) {
                LJJIJL(true, z5, animatorListenerAdapter2);
                return;
            }
            InterfaceC1128760fN1 interfaceC1128760fN1LJJLIIJ2 = LJJLIIJ();
            if (interfaceC1128760fN1LJJLIIJ2 == null) {
                return;
            }
            interfaceC1128760fN1LJJLIIJ2.LJJIJL(true, z5, animatorListenerAdapter2);
            return;
        }
        if (animatorListener == null) {
            return;
        }
        animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
    }
}
