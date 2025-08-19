package X;

import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1615370s1s<T extends Widget> implements InterfaceC1615320s1n {
    public final ViewGroup LIZ;
    public final int LIZIZ;
    public final InterfaceC1615350s1q LIZJ;
    public final Lazy LIZLLL;
    public T LJ;
    public final View LJFF;
    public WidgetManager LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final ValueAnimator LJIIIZ;
    public final ValueAnimator LJIIJ;
    public final ObjectAnimator LJIIJJI;

    public final View LIZJ() {
        return (View) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1615320s1n
    public final void hide() {
        if (!this.LJII) {
            return;
        }
        TransitionManager.beginDelayedTransition(this.LIZ, new AutoTransition());
        this.LIZ.setVisibility(8);
        this.LJII = false;
        this.LIZJ.e3(this);
    }

    @Override // X.InterfaceC1615320s1n
    public final void show() {
        if (this.LJII) {
            return;
        }
        TransitionManager.beginDelayedTransition(this.LIZ, new AutoTransition());
        this.LIZ.setVisibility(0);
        this.LJII = true;
        this.LIZJ.e3(this);
    }

    public final void LIZ() {
        if (this.LJIIIIZZ) {
            return;
        }
        this.LJIIIZ.cancel();
        this.LJIIJJI.cancel();
        ((C1615380s1t) this).LJIILL.reverseTransition(300);
        C1615380s1t.LJIILLIIL = true;
        ValueAnimator animator = this.LJIIIZ;
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup.LayoutParams layoutParams = this.LJFF.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        animator.setIntValues(((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, -this.LJFF.getHeight());
        this.LJIIIZ.start();
        this.LJIIJJI.reverse();
        this.LJIIIIZZ = true;
        this.LIZJ.A9(this);
    }

    public final void LIZIZ() {
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LJIIIZ.cancel();
        this.LJIIJJI.cancel();
        ((C1615380s1t) this).LJIILL.startTransition(300);
        C1615380s1t.LJIILLIIL = false;
        ValueAnimator animator = this.LJIIJ;
        Intrinsics.checkNotNullParameter(animator, "animator");
        ViewGroup.LayoutParams layoutParams = this.LJFF.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        animator.setIntValues(((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 0);
        this.LJIIJ.start();
        this.LJIIJJI.start();
        this.LJIIIIZZ = false;
        this.LIZJ.A9(this);
    }

    public AbstractC1615370s1s(ViewGroup parentView, InterfaceC1615350s1q stateChangeListener) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(stateChangeListener, "stateChangeListener");
        this.LIZ = parentView;
        this.LIZIZ = R.id.vu2;
        this.LIZJ = stateChangeListener;
        this.LIZLLL = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS863S0100000_32(this, (AbstractC1615370s1s<Widget>) 87));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZJ(), R.id.vu2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ValueAnimator valueAnimator = new ValueAnimator();
        final C1615380s1t c1615380s1t = (C1615380s1t) this;
        valueAnimator.addUpdateListener(new AUListenerS216S0100000_32(c1615380s1t, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.0s1u
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c1615380s1t.LJFF.setVisibility(8);
            }
        });
        valueAnimator.setDuration(300L);
        valueAnimator.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        this.LJIIIZ = valueAnimator;
        ValueAnimator valueAnimator2 = new ValueAnimator();
        valueAnimator2.addUpdateListener(new AUListenerS216S0100000_32(c1615380s1t, 4));
        TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new AnimatorListenerAdapter() { // from class: X.0s1v
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c1615380s1t.LJFF.setVisibility(0);
            }
        });
        valueAnimator2.setDuration(300L);
        valueAnimator2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        this.LJIIJ = valueAnimator2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        this.LJIIJJI = objectAnimatorOfFloat;
    }
}
