package X;

import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1FIH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FIH implements InterfaceC1375630lnC, ITransition {
    public InterfaceC696820REv LIZ = new C0SKB();
    public final FrameLayout LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void onShowEnd() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZIZ() {
        this.LIZJ.setVisibility(0);
    }

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv interfaceC696820REv) {
        this.LIZ = interfaceC696820REv;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
        this.LIZIZ.addView(this.LIZLLL);
        TimonTransmit.android_view_View_post(this.LIZIZ, new C1FIJ(this, (C696830REw) iTransition));
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        this.LIZ.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
        duration.setInterpolator(new C1774020w9l());
        final C696830REw c696830REw = (C696830REw) iTransition;
        duration.addUpdateListener(new AUListenerS28S0201000_50(this.LIZJ.getMeasuredHeight(), c696830REw, this, 15));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FII
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.LIZ.LIZ();
                this.b.LIZ();
                c696830REw.LIZ();
            }
        });
        duration.start();
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        this.LIZJ.setTranslationY(i2 + ((i - i2) * f));
        this.LIZJ.setAlpha(f);
    }

    public C1FIH(FrameLayout frameLayout, View view, View view2) {
        this.LIZIZ = frameLayout;
        this.LIZLLL = view;
        this.LIZJ = view2;
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZJ.setTranslationY((i2 - i) * f);
        this.LIZJ.setAlpha(1.0f - f);
    }
}
