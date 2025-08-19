package X;

import Y.AUListenerS24S0201000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0mHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394500mHd implements InterfaceC1375630lnC, ITransition {
    public final ViewGroup LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public InterfaceC696820REv LIZ = new C0SKB();
    public boolean LJ = true;

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void onShowEnd() {
        this.LIZJ.setTranslationY(0.0f);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZIZ() {
        this.LIZLLL.setVisibility(0);
        this.LIZJ.setVisibility(0);
    }

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv interfaceC696820REv) {
        this.LIZ = interfaceC696820REv;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
        ViewGroup viewGroup = (ViewGroup) this.LIZLLL.getParent();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZLLL);
        }
        this.LIZIZ.addView(this.LIZLLL);
        if (this.LJ) {
            TimonTransmit.android_view_View_post(this.LIZIZ, new RunnableC1394510mHe(this, (C696830REw) iTransition));
            return;
        }
        this.LIZ.onShowEnd();
        onShowEnd();
        iTransition.onShowEnd();
    }

    @Override // X.InterfaceC1375630lnC
    public final void endTransition(ITransition iTransition) {
        this.LIZ.LIZJ();
        if (this.LJ) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            final C696830REw c696830REw = (C696830REw) iTransition;
            duration.addUpdateListener(new AUListenerS24S0201000_29(this, this.LIZJ.getMeasuredHeight(), c696830REw, 0));
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0mHg
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.b.LIZ.LIZ();
                    this.b.LIZ();
                    c696830REw.LIZ();
                }
            });
            duration.start();
            return;
        }
        this.LIZ.LIZ();
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZJ.setTranslationY((i2 - i) * f);
    }

    public C1394500mHd(View view, View view2, ViewGroup viewGroup) {
        this.LIZIZ = viewGroup;
        this.LIZLLL = view;
        this.LIZJ = view2;
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        float f2 = i2 + ((i - i2) * f);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        this.LIZJ.setTranslationY(f2);
    }
}
