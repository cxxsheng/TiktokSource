package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.uicomponent.popover.EaseCubicInterpolator;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.17Hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21046217Hl extends AbstractC1639740sfB {
    public HSImageView b;
    public InterfaceC21046117Hk c;
    public AnimatedDrawable2 d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean g;
    public HSImageView h;
    public AnimatorSet i;
    public final C21046317Hm j = new AnimatorListenerAdapter() { // from class: X.17Hm
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            HSImageView hSImageView = this.a.b;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            InterfaceC21046117Hk interfaceC21046117Hk = this.a.c;
            if (interfaceC21046117Hk != null) {
                interfaceC21046117Hk.onEnd();
            }
        }
    };
    public final C21046417Hn k = new AnimationListener() { // from class: X.17Hn
        @Override // com.facebook.fresco.animation.drawable.AnimationListener
        public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
        }

        @Override // com.facebook.fresco.animation.drawable.AnimationListener
        public final void onAnimationReset(AnimatedDrawable2 animatedDrawable2) {
        }

        @Override // com.facebook.fresco.animation.drawable.AnimationListener
        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
        }

        @Override // com.facebook.fresco.animation.drawable.AnimationListener
        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
        }

        @Override // com.facebook.fresco.animation.drawable.AnimationListener
        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
            int frameCount;
            InterfaceC1162304Zu interfaceC1162304Zu;
            if (animatedDrawable2 != null) {
                frameCount = animatedDrawable2.getFrameCount();
            } else {
                frameCount = 0;
            }
            if (i >= frameCount - 1) {
                AnimatedDrawable2 animatedDrawable22 = this.a.d;
                if (animatedDrawable22 != null) {
                    animatedDrawable22.stop();
                }
                AnimatedDrawable2 animatedDrawable23 = this.a.d;
                View view = null;
                if (animatedDrawable23 != null) {
                    animatedDrawable23.setAnimationListener(null);
                }
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.H1.LIZ(giftContextLIZIZ, GiftContext.p2[72])) != null) {
                    view = (View) interfaceC1162304Zu.getValue();
                }
                C21046217Hl c21046217Hl = this.a;
                HSImageView hSImageView = c21046217Hl.b;
                if (hSImageView != null) {
                    if (view != null && c21046217Hl.g) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        iArr[0] = iArr[0] + (view.getWidth() / 2);
                        iArr[1] = iArr[1] + (view.getHeight() / 2);
                        HSImageView hSImageView2 = this.a.b;
                        Intrinsics.checkNotNull(hSImageView2);
                        int[] iArr2 = {i + (hSImageView.getWidth() / 2), i + (hSImageView.getHeight() / 2)};
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(hSImageView2, iArr2);
                        int i2 = iArr2[0];
                        HSImageView hSImageView3 = this.a.b;
                        Intrinsics.checkNotNull(hSImageView3);
                        int i3 = iArr2[1];
                        HSImageView hSImageView4 = this.a.b;
                        Intrinsics.checkNotNull(hSImageView4);
                        C21046217Hl c21046217Hl2 = this.a;
                        HSImageView animationView = c21046217Hl2.b;
                        Intrinsics.checkNotNull(animationView);
                        Intrinsics.checkNotNullParameter(animationView, "animationView");
                        AnimatorSet animatorSet = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(animationView, "translationX", 0.0f, (iArr[0] - iArr2[0]) + 2);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(animationView, "translationY", 0.0f, (iArr[1] - iArr2[1]) + 4);
                        EaseCubicInterpolator easeCubicInterpolator = new EaseCubicInterpolator(0.42f, 0.0f, 0.58f, 1.0f);
                        objectAnimatorOfFloat2.setInterpolator(easeCubicInterpolator);
                        objectAnimatorOfFloat.setInterpolator(easeCubicInterpolator);
                        objectAnimatorOfFloat.setDuration(500L);
                        objectAnimatorOfFloat2.setDuration(500L);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(animationView, "scaleX", 1.0f, 0.5f);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(animationView, "scaleY", 1.0f, 0.5f);
                        objectAnimatorOfFloat3.setDuration(500L);
                        objectAnimatorOfFloat4.setDuration(500L);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(animationView, "scaleX", 0.5f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(animationView, "scaleY", 0.5f, 0.0f);
                        objectAnimatorOfFloat5.setDuration(200L);
                        objectAnimatorOfFloat6.setDuration(200L);
                        objectAnimatorOfFloat5.setStartDelay(750L);
                        objectAnimatorOfFloat6.setStartDelay(750L);
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                        c21046217Hl2.e = animatorSet;
                        AnimatorSet animatorSet2 = this.a.e;
                        if (animatorSet2 != null) {
                            animatorSet2.start();
                        }
                        C21046217Hl c21046217Hl3 = this.a;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, "scaleX", 0.4f, 1.04f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, "scaleY", 0.4f, 1.04f, 1.0f);
                        objectAnimatorOfFloat7.setDuration(250L);
                        objectAnimatorOfFloat8.setDuration(250L);
                        objectAnimatorOfFloat7.setStartDelay(950L);
                        objectAnimatorOfFloat8.setStartDelay(950L);
                        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view, "scaleX", 1.04f, 0.98f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(view, "scaleY", 1.04f, 0.98f, 1.0f);
                        objectAnimatorOfFloat9.setDuration(150L);
                        objectAnimatorOfFloat10.setDuration(150L);
                        objectAnimatorOfFloat9.setStartDelay(1200L);
                        objectAnimatorOfFloat10.setStartDelay(1200L);
                        ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(view, "scaleX", 0.98f, 1.01f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(view, "scaleY", 0.98f, 1.01f, 1.0f);
                        objectAnimatorOfFloat11.setDuration(150L);
                        objectAnimatorOfFloat12.setDuration(150L);
                        objectAnimatorOfFloat11.setStartDelay(1350L);
                        objectAnimatorOfFloat12.setStartDelay(1350L);
                        ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(view, "scaleX", 1.01f, 1.0f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(view, "scaleY", 1.01f, 1.0f, 1.0f);
                        objectAnimatorOfFloat13.setDuration(150L);
                        objectAnimatorOfFloat14.setDuration(150L);
                        objectAnimatorOfFloat13.setStartDelay(1500L);
                        objectAnimatorOfFloat14.setStartDelay(1500L);
                        animatorSet3.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat9, objectAnimatorOfFloat11, objectAnimatorOfFloat13, objectAnimatorOfFloat8, objectAnimatorOfFloat10, objectAnimatorOfFloat12, objectAnimatorOfFloat14);
                        c21046217Hl3.f = animatorSet3;
                        AnimatorSet animatorSet4 = this.a.f;
                        if (animatorSet4 != null) {
                            animatorSet4.start();
                        }
                        C21046217Hl c21046217Hl4 = this.a;
                        AnimatorSet animatorSet5 = c21046217Hl4.f;
                        if (animatorSet5 != null) {
                            TimonTransmit.android_animation_Animator_addListener(animatorSet5, c21046217Hl4.j);
                            return;
                        }
                        return;
                    }
                    hSImageView.setVisibility(8);
                }
                InterfaceC21046117Hk interfaceC21046117Hk = this.a.c;
                if (interfaceC21046117Hk == null) {
                    return;
                }
                interfaceC21046117Hk.onEnd();
            }
        }
    };
    public final C0QFI l = new AnimatorListenerAdapter() { // from class: X.0QFI
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            C21046217Hl c21046217Hl = this.a;
            c21046217Hl.f4415m = false;
            HSImageView hSImageView = c21046217Hl.h;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public boolean f4415m;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d382f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.c = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162704Zy<C21046217Hl> interfaceC1162704ZyEl1;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162704ZyEl1 = giftContextLIZIZ.El1()) != null) {
            interfaceC1162704ZyEl1.setValue(this);
        }
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.gka);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.jaq);
    }
}
