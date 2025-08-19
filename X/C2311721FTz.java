package X;

import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311721FTz extends C0SKB implements InterfaceC1375630lnC {
    public final View LIZ;
    public final boolean LIZIZ;
    public final Interpolator LIZJ;
    public final Interpolator LIZLLL;
    public final long LJ;
    public final long LJFF;
    public InterfaceC696820REv LJI;

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI = listener;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        final C696830REw c696830REw = (C696830REw) iTransition;
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.1FTy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC696820REv interfaceC696820REv = this.a.LJI;
                if (interfaceC696820REv != null) {
                    interfaceC696820REv.LIZIZ();
                }
                ITransition iTransition2 = c696830REw;
                if (iTransition2 != null) {
                    iTransition2.LIZIZ();
                }
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.a.LJ);
                Interpolator interpolator = this.a.LIZJ;
                if (interpolator != null) {
                    duration.setInterpolator(interpolator);
                }
                duration.addUpdateListener(new AUListenerS28S0201000_50(this.a.LIZ.getMeasuredWidth(), this.a, c696830REw, 3));
                final C2311721FTz c2311721FTz = this.a;
                final ITransition iTransition3 = c696830REw;
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        InterfaceC696820REv interfaceC696820REv2 = c2311721FTz.LJI;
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

    public C2311721FTz(View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        this.LIZIZ = true;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = 200L;
        this.LJFF = 200L;
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        InterfaceC696820REv interfaceC696820REv = this.LJI;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZJ();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.LJFF);
        Interpolator interpolator = this.LIZLLL;
        if (interpolator != null) {
            duration.setInterpolator(interpolator);
        }
        final C696830REw c696830REw = (C696830REw) iTransition;
        duration.addUpdateListener(new AUListenerS28S0201000_50(this.LIZ.getMeasuredWidth(), this, c696830REw, 2));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC696820REv interfaceC696820REv2 = this.a.LJI;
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
}
