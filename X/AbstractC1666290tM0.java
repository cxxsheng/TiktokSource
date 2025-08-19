package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1666290tM0 implements InterfaceC1398780mOX {
    public final C1667130tNM LIZ;
    public final VideoItemParams LIZIZ;
    public final FrameLayout LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public final C1666310tM2 LJIIJJI;
    public int LJIIL;
    public ValueAnimator LJIILIIL;
    public float LJIILJJIL;
    public final boolean LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;

    public void LIZJ(C1666310tM2 config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public void LJFF() {
    }

    public void LJII() {
    }

    public void LJI() {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJIIJJI() && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(this.LIZJ.getContext())) != null) {
            iPadMultiScreenDelegate.LIZJ(fragmentActivityTryAsFragmentActivity, true, null, null);
        }
    }

    public final Pair<Float, Float> LJ() {
        float f = this.LJIILLIIL;
        float f2 = this.LJIIZILJ;
        float f3 = f / f2;
        float f4 = this.LJIILJJIL;
        if (f4 < f3 || (!this.LJIILL && f4 > 1.0f)) {
            f2 = f / f4;
        } else {
            f = f2 * f4;
        }
        return new Pair<>(Float.valueOf(f), Float.valueOf(f2));
    }

    public final boolean LIZLLL() {
        float f;
        ValueAnimator duration;
        if (this.LJIILIIL.isRunning()) {
            return false;
        }
        final boolean zLIZIZ = this.LIZ.LIZIZ();
        if (!zLIZIZ) {
            this.LJII = this.LIZJ.getWidth();
            this.LJIIIIZZ = this.LIZJ.getHeight();
            View videoView = this.LIZIZ.mBaseFeedPlayerView.getVideoView();
            this.LJIIIZ = videoView.getWidth();
            this.LJIIJ = videoView.getHeight();
            this.LJIILJJIL = (videoView.getWidth() * 1.0f) / videoView.getHeight();
            if (this.LIZIZ.mFeedContext.feedPlayerContext().LJIJI(this.LIZIZ.getAweme())) {
                this.LIZIZ.mFeedContext.feedPlayerContext().LJJIL(this.LIZIZ.getAweme());
            }
        }
        float f2 = this.LJII;
        float f3 = this.LJIILLIIL;
        final float f4 = f2 - f3;
        int i = this.LJIIIIZZ;
        float f5 = this.LJIIZILJ;
        final float f6 = i - f5;
        float f7 = f3 / f5;
        float f8 = this.LJIILJJIL;
        if (f8 < f7 || (!this.LJIILL && f8 > 1.0f)) {
            f = f3 / f8;
        } else {
            f3 = f5 * f8;
            f = f5;
        }
        final float f9 = this.LJIIIZ - f3;
        final float f10 = this.LJIIJ - f;
        final float f11 = this.LJIIL - ((i / 2) - (f5 / 2));
        final float height = (this.LIZ.LJIIJ.getHeight() - this.LJIIL) - this.LJIIZILJ;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: X.0tM1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                AbstractC1666290tM0 abstractC1666290tM0 = this.a;
                float f12 = f4;
                float f13 = f6;
                float f14 = f9;
                float f15 = f10;
                float f16 = f11;
                float f17 = height;
                if (abstractC1666290tM0.LIZIZ.getAweme() != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(abstractC1666290tM0.LIZ.LJIIJJI, 0)) != null) {
                    VideoPinchViewContainer videoPinchViewContainer = abstractC1666290tM0.LIZ.LJIIJJI;
                    C1666310tM2 c1666310tM2 = abstractC1666290tM0.LJIIJJI;
                    float f18 = 2;
                    videoPinchViewContainer.setRadius((c1666310tM2.LIZLLL - (c1666310tM2.LIZJ / f18)) * fFloatValue);
                    C1666310tM2 c1666310tM22 = abstractC1666290tM0.LJIIJJI;
                    c1666310tM22.LIZ.setStroke((int) (f18 * c1666310tM22.LIZJ * fFloatValue), c1666310tM22.LIZIZ);
                    abstractC1666290tM0.LJIIJJI.LIZ.setCornerRadius(abstractC1666290tM0.LIZ.LJIIJJI.getRadius());
                    abstractC1666290tM0.LIZ(f12, f13, fFloatValue);
                    UIUtils.updateLayout(abstractC1666290tM0.LIZ.LJIIJJI, abstractC1666290tM0.LIZLLL, abstractC1666290tM0.LJ);
                    abstractC1666290tM0.LJII();
                    UIUtils.updateLayout(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (int) (abstractC1666290tM0.LJIIIZ - (f14 * fFloatValue)), (int) (abstractC1666290tM0.LJIIJ - (f15 * fFloatValue)));
                    abstractC1666290tM0.LIZ.LJIIJJI.setTranslationY(f16 * fFloatValue);
                    VideoPinchViewContainer videoPinchViewContainer2 = abstractC1666290tM0.LIZ.LJIIJJI;
                    int i2 = (int) (abstractC1666290tM0.LJIIJJI.LIZJ * fFloatValue);
                    videoPinchViewContainer2.setPadding(i2, i2, i2, i2);
                    abstractC1666290tM0.LIZ.LJIILIIL.setTranslationY(f17 * (1 - fFloatValue));
                }
            }
        };
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0tM3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF();
                if (zLIZIZ) {
                    this.a.LIZ.LJI();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AbstractC1666290tM0 abstractC1666290tM0 = this.a;
                abstractC1666290tM0.LIZ.LJIIJJI.setBackground(abstractC1666290tM0.LJIIJJI.LIZ);
                if (!zLIZIZ) {
                    this.a.LIZ.LJI();
                    this.a.LJI();
                }
            }
        };
        if (zLIZIZ) {
            duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(this.LJIIJJI.LJ);
        } else {
            duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.LJIIJJI.LJ);
        }
        Intrinsics.checkNotNull(duration);
        this.LJIILIIL = duration;
        duration.setInterpolator(new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f));
        if (zLIZIZ) {
            C1667130tNM c1667130tNM = this.LIZ;
            c1667130tNM.LJII(c1667130tNM.LJIILLIIL & (-257));
            this.LIZ.LJFF("cellDisappear");
        } else {
            C1667130tNM c1667130tNM2 = this.LIZ;
            c1667130tNM2.LJII(c1667130tNM2.LJIILLIIL | 256);
            this.LIZ.LJFF("cellAppear");
        }
        this.LJIILIIL.addUpdateListener(animatorUpdateListener);
        TimonTransmit.android_animation_Animator_addListener(this.LJIILIIL, animatorListener);
        this.LJIILIIL.start();
        return true;
    }

    public AbstractC1666290tM0(C1667130tNM panel, VideoItemParams videoItemParams, FrameLayout root) {
        float f;
        float f2;
        Integer num;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = panel;
        this.LIZIZ = videoItemParams;
        this.LIZJ = root;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1666310tM2 c1666310tM2 = new C1666310tM2(context);
        this.LJIIJJI = c1666310tM2;
        this.LJIIL = c1666310tM2.LJIIIZ;
        this.LJIILIIL = new ValueAnimator();
        this.LJIILJJIL = 1.0f;
        Aweme aweme = videoItemParams.getAweme();
        boolean z = false;
        if (aweme != null && (num = aweme.horizontalType) != null && num.intValue() == 1) {
            z = true;
        }
        this.LJIILL = z;
        if (z) {
            f = c1666310tM2.LJIIIIZZ;
        } else {
            f = c1666310tM2.LJI;
        }
        this.LJIILLIIL = f;
        if (z) {
            f2 = c1666310tM2.LJII;
        } else {
            f2 = c1666310tM2.LJFF;
        }
        this.LJIIZILJ = f2;
    }
}
