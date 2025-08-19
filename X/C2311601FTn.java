package X;

import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1FTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311601FTn implements InterfaceC1375630lnC, ITransition {
    public InterfaceC696820REv LIZ = new C0SKB();
    public final View LIZIZ;

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void onShowEnd() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZIZ() {
        this.LIZIZ.setVisibility(0);
    }

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv interfaceC696820REv) {
        this.LIZ = interfaceC696820REv;
    }

    public C2311601FTn(View view) {
        this.LIZIZ = view;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        TimonTransmit.android_view_View_post(this.LIZIZ, new RunnableC2311611FTo(this, (C696830REw) iTransition));
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        this.LIZ.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        final C696830REw c696830REw = (C696830REw) iTransition;
        duration.addUpdateListener(new AUListenerS28S0201000_50(this.LIZIZ.getMeasuredHeight(), c696830REw, this, 6));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.LIZ.LIZ();
                this.b.getClass();
                c696830REw.LIZ();
            }
        });
        duration.start();
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        this.LIZIZ.setTranslationY(i2 + ((i - i2) * f));
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZIZ.setTranslationY((i2 - i) * f);
    }
}
