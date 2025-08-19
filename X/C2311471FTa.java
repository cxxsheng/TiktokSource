package X;

import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311471FTa extends C0SKB implements InterfaceC1375630lnC {
    public final View LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final Pair<String, String> LIZLLL;
    public InterfaceC696820REv LJ;
    public boolean LJFF;
    public ValueAnimator LJI;

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ = listener;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        ValueAnimator valueAnimator = this.LJI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        InterfaceC696820REv interfaceC696820REv = this.LJ;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZIZ();
        }
        this.LIZ.setAlpha(0.0f);
        final C696830REw c696830REw = (C696830REw) iTransition;
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.1FTZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String first;
                ITransition iTransition2 = c696830REw;
                if (iTransition2 != null) {
                    iTransition2.LIZIZ();
                }
                C2311471FTa c2311471FTa = this;
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                Pair<String, String> pair = this.LIZLLL;
                if (pair == null || (first = pair.getFirst()) == null) {
                    first = "";
                }
                C1415005Yz.LIZ(duration, first, this.LJFF);
                c2311471FTa.LJI = duration;
                C2311471FTa c2311471FTa2 = this;
                c2311471FTa2.LJFF = false;
                ValueAnimator valueAnimator2 = c2311471FTa2.LJI;
                if (valueAnimator2 != null) {
                    valueAnimator2.setInterpolator(new C1774020w9l());
                }
                int measuredHeight = this.LIZ.getMeasuredHeight();
                C2311471FTa c2311471FTa3 = this;
                ValueAnimator valueAnimator3 = c2311471FTa3.LJI;
                if (valueAnimator3 != null) {
                    valueAnimator3.addUpdateListener(new AUListenerS28S0201000_50(measuredHeight, c2311471FTa3, c696830REw, 14));
                }
                ValueAnimator valueAnimator4 = this.LJI;
                if (valueAnimator4 != null) {
                    final C2311471FTa c2311471FTa4 = this;
                    final ITransition iTransition3 = c696830REw;
                    TimonTransmit.android_animation_Animator_addListener(valueAnimator4, new AnimatorListenerAdapter() { // from class: X.1FTc
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            InterfaceC696820REv interfaceC696820REv2 = c2311471FTa4.LJ;
                            if (interfaceC696820REv2 != null) {
                                interfaceC696820REv2.onShowEnd();
                            }
                            ITransition iTransition4 = iTransition3;
                            if (iTransition4 != null) {
                                iTransition4.onShowEnd();
                            }
                        }
                    });
                }
                ValueAnimator valueAnimator5 = this.LJI;
                if (valueAnimator5 != null) {
                    valueAnimator5.start();
                }
            }
        });
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        String second;
        ValueAnimator valueAnimator = this.LJI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        InterfaceC696820REv interfaceC696820REv = this.LJ;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZJ();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        Pair<String, String> pair = this.LIZLLL;
        if (pair == null || (second = pair.getSecond()) == null) {
            second = "";
        }
        C1415005Yz.LIZ(duration, second, false);
        this.LJI = duration;
        int measuredHeight = this.LIZ.getMeasuredHeight();
        ValueAnimator valueAnimator2 = this.LJI;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS28S0201000_50(measuredHeight, this, (C696830REw) iTransition, 13));
        }
        ValueAnimator valueAnimator3 = this.LJI;
        if (valueAnimator3 != null) {
            final C696830REw c696830REw = (C696830REw) iTransition;
            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.1FTb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC696820REv interfaceC696820REv2 = this.LJ;
                    if (interfaceC696820REv2 != null) {
                        interfaceC696820REv2.LIZ();
                    }
                    ITransition iTransition2 = c696830REw;
                    if (iTransition2 != null) {
                        iTransition2.LIZ();
                    }
                }
            });
        }
        ValueAnimator valueAnimator4 = this.LJI;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public /* synthetic */ C2311471FTa(View view, long j, long j2, int i) {
        this(view, (i & 2) != 0 ? 200L : j, (i & 4) != 0 ? 200L : j2, (Pair<String, String>) null);
    }

    public C2311471FTa(View target, long j, long j2, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = pair;
        this.LJFF = true;
    }
}
