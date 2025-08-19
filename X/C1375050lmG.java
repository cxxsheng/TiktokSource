package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.helper.LayoutState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375050lmG extends AbstractC1375110lmM {
    public LayoutState LJIJI;
    public AnimatorSet LJIJJ;
    public Runnable LJIJJLI;
    public final HandlerC1375070lmI LJIL;

    public final boolean LIZLLL() {
        if (this.LJIJI != LayoutState.HIDE) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        Animator animatorLIZIZ;
        HandlerC1375070lmI handlerC1375070lmI = this.LJIL;
        QmiHandler.removeMessages2(handlerC1375070lmI, handlerC1375070lmI.r);
        int i = C0UNW.LIZ[this.LJIJI.ordinal()];
        if (i != 1) {
            if (i == 2) {
                AnimatorSet animatorSet = this.LJIJJ;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                animatorLIZIZ = LIZIZ(this.LJIIL.getTranslationY());
            } else {
                return;
            }
        } else {
            animatorLIZIZ = LIZIZ(0.0f);
        }
        if (animatorLIZIZ != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, new Animator.AnimatorListener() { // from class: X.0lmH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.LJIJI = LayoutState.FADE_OUT;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C1375050lmG c1375050lmG = this.a;
                    c1375050lmG.LJIJI = LayoutState.HIDE;
                    if (c1375050lmG.LIZLLL.compareAndSet(true, false)) {
                        c1375050lmG.LJIIJ.setVisibility(8);
                        LottieAnimationView lottieAnimationView = c1375050lmG.LJIIL;
                        lottieAnimationView.cancelAnimation();
                        lottieAnimationView.clearAnimation();
                        lottieAnimationView.setProgress(0.0f);
                        lottieAnimationView.setVisibility(8);
                        lottieAnimationView.setTranslationX(0.0f);
                        lottieAnimationView.setTranslationY(0.0f);
                        SimpleDraweeView simpleDraweeView = c1375050lmG.LJIIJJI;
                        simpleDraweeView.setVisibility(8);
                        simpleDraweeView.setTranslationX(0.0f);
                        simpleDraweeView.setTranslationY(0.0f);
                        FrameLayout frameLayout = c1375050lmG.LJIILJJIL;
                        frameLayout.setVisibility(8);
                        frameLayout.setTranslationX(0.0f);
                        c1375050lmG.LJIIJ.setTranslationY(0.0f);
                        c1375050lmG.LJIILIIL.setText("");
                        QLiveData<Boolean> qLiveData = c1375050lmG.LIZIZ;
                        if (qLiveData != null) {
                            qLiveData.setValue(Boolean.TRUE);
                        }
                        View view = c1375050lmG.LJIIZILJ;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        View view2 = c1375050lmG.LJIJ;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                    }
                    Runnable runnable = this.a.LJIJJLI;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            });
            animatorLIZIZ.start();
        }
    }

    public final void LJFF() {
        if (this.LJIJI == LayoutState.HIDE && this.LJII) {
            this.LJIJI = LayoutState.FADE_IN;
            if (this.LJIIJ.getParent() == null && this.LIZJ.compareAndSet(false, true)) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(12, -1);
                this.LJIILLIIL.addView(this.LJIIJ, layoutParams);
            }
            if (this.LIZLLL.compareAndSet(false, true)) {
                this.LJIIL.setVisibility(0);
                this.LJIIJJI.setVisibility(0);
                this.LJIIJ.setVisibility(0);
                QLiveData<Boolean> qLiveData = this.LIZIZ;
                if (qLiveData != null) {
                    qLiveData.setValue(Boolean.FALSE);
                }
                View view = this.LJIIZILJ;
                if (view != null) {
                    view.setVisibility(4);
                }
                View view2 = this.LJIJ;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
            }
            final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 327);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.LJIIL.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0lSQ
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.LJIIL.getViewTreeObserver(), this);
                    C1362740lSP c1362740lSP = this.LJIIIZ;
                    c1362740lSP.LIZIZ = c1362740lSP.LJI - r0.LJIIL.getLeft();
                    C1362740lSP c1362740lSP2 = this.LJIIIZ;
                    c1362740lSP2.LIZLLL = c1362740lSP2.LIZJ - r0.LJIIJJI.getLeft();
                    AbstractC1375110lmM abstractC1375110lmM = this;
                    abstractC1375110lmM.LJIIL.setTranslationY(abstractC1375110lmM.LJIIIZ.LIZ);
                    AbstractC1375110lmM abstractC1375110lmM2 = this;
                    abstractC1375110lmM2.LJIIJJI.setTranslationY(abstractC1375110lmM2.LJIIIZ.LIZ);
                    aLambdaS860S0100000_29.invoke();
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
    }

    public final void LJI(int i) {
        int i2 = C0UNW.LIZ[this.LJIJI.ordinal()];
        if (i2 != 1 && i2 != 2) {
            return;
        }
        if (i > 0) {
            String str = String.format(this.LJIIIZ.LJIIIZ, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.LJIILIIL.setText(str);
            return;
        }
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1375050lmG(ViewGroup root, Context context, QLiveData<Boolean> feedBottomActionVisibility) {
        super(root, context, feedBottomActionVisibility);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedBottomActionVisibility, "feedBottomActionVisibility");
        this.LJIJI = LayoutState.HIDE;
        HandlerC1375070lmI handlerC1375070lmI = new HandlerC1375070lmI(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(handlerC1375070lmI, "RemindNotSlideUpLayoutHelper_<init>_mDelayHandler");
        this.LJIL = handlerC1375070lmI;
    }
}
