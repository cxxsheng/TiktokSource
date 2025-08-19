package X;

import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311521FTf extends C0SKB implements InterfaceC1375630lnC {
    public final View LIZ;
    public final long LIZIZ;
    public final View LIZJ;
    public InterfaceC696820REv LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        final C696830REw c696830REw = (C696830REw) iTransition;
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.1FTe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC696820REv interfaceC696820REv = this.a.LIZLLL;
                if (interfaceC696820REv != null) {
                    interfaceC696820REv.LIZIZ();
                }
                ITransition iTransition2 = c696830REw;
                if (iTransition2 != null) {
                    iTransition2.LIZIZ();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.a.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                C1415005Yz.LIZ(duration, "filter_panel_show", this.a.LJ);
                this.a.LJ = false;
                duration.setInterpolator(new C1774020w9l());
                duration.addUpdateListener(new AUListenerS28S0201000_50(this.a.LIZ.getMeasuredHeight(), this.a, c696830REw, 5));
                final C2311521FTf c2311521FTf = this.a;
                final ITransition iTransition3 = c696830REw;
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTh
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        InterfaceC696820REv interfaceC696820REv2 = c2311521FTf.LIZLLL;
                        if (interfaceC696820REv2 != null) {
                            interfaceC696820REv2.onShowEnd();
                        }
                        ITransition iTransition4 = iTransition3;
                        if (iTransition4 != null) {
                            iTransition4.onShowEnd();
                        }
                    }
                });
                duration.start();
            }
        });
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        InterfaceC696820REv interfaceC696820REv = this.LIZLLL;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZJ();
        }
        iTransition.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        C1415005Yz.LIZ(duration, "filter_panel_hide", false);
        final C696830REw c696830REw = (C696830REw) iTransition;
        duration.addUpdateListener(new AUListenerS28S0201000_50(this.LIZ.getMeasuredHeight(), this, c696830REw, 4));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC696820REv interfaceC696820REv2 = this.a.LIZLLL;
                if (interfaceC696820REv2 != null) {
                    interfaceC696820REv2.LIZ();
                }
                ITransition iTransition2 = c696830REw;
                if (iTransition2 != null) {
                    iTransition2.LIZ();
                }
            }
        });
        duration.start();
    }

    public C2311521FTf(View target, View view) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        this.LIZIZ = 200L;
        this.LIZJ = view;
        this.LJ = true;
    }
}
