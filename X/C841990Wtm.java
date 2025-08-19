package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Wtm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841990Wtm extends BaseArticleAnimPresenter {
    public static final float i = C850710XIs.LIZIZ(56);
    public static final float j = C850710XIs.LIZIZ(30);
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;

    @Override // com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter
    public final void X() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        Window window;
        View view = this.d;
        ObjectAnimator objectAnimatorOfFloat3 = null;
        if (view != null) {
            view.setAlpha(0.0f);
            view.setLayerType(2, null);
        }
        View view2 = this.g;
        if (view2 != null) {
            view2.setTranslationY(i);
            view2.setLayerType(2, null);
        }
        View view3 = this.h;
        if (view3 != null) {
            view3.setTranslationY(j);
            view3.setLayerType(2, null);
        }
        FragmentActivity activity = QPresenterKt.getActivity(this);
        if (activity != null && (window = activity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 16, 16);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[3];
        View view4 = this.g;
        if (view4 != null) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view4, "translationY", i, 0.0f);
        } else {
            objectAnimatorOfFloat = null;
        }
        animatorArr[0] = objectAnimatorOfFloat;
        View view5 = this.h;
        if (view5 != null) {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view5, "translationY", j, 0.0f);
        } else {
            objectAnimatorOfFloat2 = null;
        }
        animatorArr[1] = objectAnimatorOfFloat2;
        View view6 = this.d;
        if (view6 != null) {
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view6, "alpha", 0.0f, 1.0f);
        }
        animatorArr[2] = objectAnimatorOfFloat3;
        animatorSet.playTogether(animatorArr);
        animatorSet.setDuration(500L);
        animatorSet.setInterpolator(new EaseOutInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0Wtl
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Window window2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                FragmentActivity activity2 = QPresenterKt.getActivity(this.a);
                if (activity2 != null && (window2 = activity2.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 16);
                }
                this.a.a0().f2887m.setValue(Boolean.TRUE);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Window window2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C841990Wtm c841990Wtm = this.a;
                for (View view7 : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{c841990Wtm.d, c841990Wtm.g, c841990Wtm.h})) {
                    if (view7 != null) {
                        view7.setLayerType(0, null);
                    }
                }
                FragmentActivity activity2 = QPresenterKt.getActivity(this.a);
                if (activity2 != null && (window2 = activity2.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 16);
                }
                this.a.a0().f2887m.setValue(Boolean.TRUE);
            }
        });
        animatorSet.start();
    }

    @Override // com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter
    public final void b0(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.a4s);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.a4_);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.a4y);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.a4f);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.a4o);
    }

    @Override // com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter
    public final void Y(String method) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        Intrinsics.checkNotNullParameter(method, "method");
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[3];
        View view = this.g;
        ObjectAnimator objectAnimatorOfFloat3 = null;
        if (view != null) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, i);
        } else {
            objectAnimatorOfFloat = null;
        }
        animatorArr[0] = objectAnimatorOfFloat;
        View view2 = this.h;
        if (view2 != null) {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "translationY", 0.0f, j);
        } else {
            objectAnimatorOfFloat2 = null;
        }
        animatorArr[1] = objectAnimatorOfFloat2;
        View view3 = this.d;
        if (view3 != null) {
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
        }
        animatorArr[2] = objectAnimatorOfFloat3;
        animatorSet.playTogether(animatorArr);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0X1k
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.Z(2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.Z(2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C846220X1l.LIZ(QPresenterKt.getActivity(this.a)).Zk1(new NavigationBarHelper.ColorInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(QPresenterKt.getActivity(this.a), R.color.__res_0x7f0603d9), Boolean.FALSE));
            }
        });
        animatorSet.setDuration(500L);
        animatorSet.setInterpolator(new EaseOutInterpolator());
        animatorSet.start();
    }
}
