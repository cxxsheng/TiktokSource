package X;

import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1FIL, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FIL implements InterfaceC1375630lnC, ITransition {
    public InterfaceC696820REv LIZ = new C0SKB();
    public final ViewGroup LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void onShowEnd() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, this.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZJ() {
        this.LIZLLL.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZIZ() {
        this.LIZLLL.setVisibility(4);
        this.LIZJ.setVisibility(0);
    }

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv interfaceC696820REv) {
        this.LIZ = interfaceC696820REv;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        LJFF((C696830REw) iTransition, -1);
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        this.LIZ.LIZJ();
        LIZJ();
        iTransition.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(new EaseOutInterpolator());
        final C696830REw c696830REw = (C696830REw) iTransition;
        duration.addUpdateListener(new AUListenerS28S0201000_50(this.LIZJ.getMeasuredHeight(), c696830REw, this, 7));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FIO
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

    public final void LJFF(C696830REw c696830REw, int i) {
        this.LIZJ.setAlpha(0.0f);
        if (this.LIZJ.getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LIZJ.getParent(), this.LIZJ);
        }
        this.LIZIZ.addView(this.LIZJ);
        TimonTransmit.android_view_View_post(this.LIZIZ, new C1FIM(i, this, c696830REw));
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        this.LIZJ.setTranslationY(i2 + ((i - i2) * f));
        this.LIZJ.setAlpha(f);
    }

    public C1FIL(View view, View view2, ViewGroup viewGroup) {
        this.LIZIZ = viewGroup;
        this.LIZLLL = view;
        this.LIZJ = view2;
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZJ.setTranslationY((i2 - i) * f);
        this.LIZJ.setAlpha(1.0f - f);
    }
}
