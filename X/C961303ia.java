package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C961303ia {
    public static volatile boolean LIZ;

    public static boolean LIZ(int i) {
        return i == 3;
    }

    public static void LIZIZ(RelativeLayout relativeLayout) {
        if (relativeLayout == null) {
            return;
        }
        ALog.i("RedPacketOpenAnimationHelper", "startDialogPageAlphaAni is called");
        ObjectAnimator duration = ObjectAnimator.ofFloat(relativeLayout, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.start();
    }

    public static void LIZJ(final int i, final RelativeLayout relativeLayout, final LottieAnimationView rpHeadLottie, final DuxImageView rpHeadImg, final DuxImageView duxImageView, final DuxImageView duxImageView2, final boolean z) {
        Intrinsics.checkNotNullParameter(rpHeadLottie, "rpHeadLottie");
        Intrinsics.checkNotNullParameter(rpHeadImg, "rpHeadImg");
        if (duxImageView != null && relativeLayout != null && duxImageView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start rp show ani, enterFrom = ");
            sb.append(i);
            sb.append(", isSrcExist = ");
            sb.append(z);
            ALog.i("RedPacketOpenAnimationHelper", StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_post(duxImageView, new Runnable() { // from class: X.03iZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long j;
                    final int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(duxImageView, iArr);
                    final RelativeLayout relativeLayout2 = relativeLayout;
                    final LottieAnimationView lottieAnimationView = rpHeadLottie;
                    final DuxImageView duxImageView3 = rpHeadImg;
                    final DuxImageView duxImageView4 = duxImageView2;
                    final boolean z2 = z;
                    final int i2 = i;
                    Runnable runnable = new Runnable() { // from class: X.03iX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final boolean z3;
                            int[] iArr2 = iArr;
                            if (iArr2[0] != 0 && iArr2[1] != 0) {
                                z3 = true;
                                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                                DuxImageView duxImageView5 = duxImageView3;
                                int iDp2px = UnitUtils.dp2px(170.0d);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDp2px, iDp2px);
                                layoutParams.topMargin = iArr2[1];
                                layoutParams.leftMargin = iArr2[0];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView2, layoutParams);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView5, layoutParams);
                            } else {
                                z3 = false;
                            }
                            ObjectAnimator duration = ObjectAnimator.ofFloat(relativeLayout2, (Property<RelativeLayout, Float>) View.SCALE_X, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            duration.setInterpolator(new SpringInterpolator(0.666f));
                            ObjectAnimator duration2 = ObjectAnimator.ofFloat(relativeLayout2, (Property<RelativeLayout, Float>) View.SCALE_Y, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                            duration2.setInterpolator(new SpringInterpolator(0.666f));
                            ObjectAnimator duration3 = ObjectAnimator.ofFloat(relativeLayout2, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L);
                            Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
                            duration3.setInterpolator(new LinearInterpolator());
                            ObjectAnimator duration4 = ObjectAnimator.ofFloat(lottieAnimationView, (Property<LottieAnimationView, Float>) View.SCALE_X, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration4, "setDuration(...)");
                            duration4.setInterpolator(new SpringInterpolator(0.666f));
                            ObjectAnimator duration5 = ObjectAnimator.ofFloat(lottieAnimationView, (Property<LottieAnimationView, Float>) View.SCALE_Y, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration5, "setDuration(...)");
                            duration5.setInterpolator(new SpringInterpolator(0.666f));
                            ObjectAnimator duration6 = ObjectAnimator.ofFloat(lottieAnimationView, (Property<LottieAnimationView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L);
                            Intrinsics.checkNotNullExpressionValue(duration6, "setDuration(...)");
                            duration6.setInterpolator(new LinearInterpolator());
                            ObjectAnimator duration7 = ObjectAnimator.ofFloat(duxImageView3, (Property<DuxImageView, Float>) View.SCALE_X, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration7, "setDuration(...)");
                            duration7.setInterpolator(new SpringInterpolator(0.666f));
                            ObjectAnimator duration8 = ObjectAnimator.ofFloat(duxImageView3, (Property<DuxImageView, Float>) View.SCALE_Y, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration8, "setDuration(...)");
                            duration8.setInterpolator(new SpringInterpolator(0.666f));
                            ObjectAnimator duration9 = ObjectAnimator.ofFloat(duxImageView3, (Property<DuxImageView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L);
                            Intrinsics.checkNotNullExpressionValue(duration9, "setDuration(...)");
                            duration6.setInterpolator(new LinearInterpolator());
                            ObjectAnimator duration10 = ObjectAnimator.ofFloat(duxImageView4, (Property<DuxImageView, Float>) View.SCALE_X, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration10, "setDuration(...)");
                            ObjectAnimator duration11 = ObjectAnimator.ofFloat(duxImageView4, (Property<DuxImageView, Float>) View.SCALE_Y, 0.0f, 1.0f).setDuration(704L);
                            Intrinsics.checkNotNullExpressionValue(duration11, "setDuration(...)");
                            duration8.setInterpolator(new SpringInterpolator(0.666f));
                            ObjectAnimator duration12 = ObjectAnimator.ofFloat(duxImageView4, (Property<DuxImageView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L);
                            Intrinsics.checkNotNullExpressionValue(duration12, "setDuration(...)");
                            duration6.setInterpolator(new LinearInterpolator());
                            C961303ia.LIZ = z2;
                            AnimatorSet animatorSet = new AnimatorSet();
                            if (C961303ia.LIZ) {
                                if (!C961303ia.LIZ(i2)) {
                                    animatorSet.playTogether(duration, duration2, duration3, duration4, duration5, duration6, duration10, duration11, duration12);
                                } else {
                                    animatorSet.playTogether(duration, duration2, duration3, duration4, duration5, duration6);
                                }
                            } else if (!C961303ia.LIZ(i2)) {
                                animatorSet.playTogether(duration, duration2, duration3, duration7, duration8, duration9, duration10, duration11, duration12);
                            } else {
                                animatorSet.playTogether(duration, duration2, duration3, duration7, duration8, duration9);
                            }
                            final RelativeLayout relativeLayout3 = relativeLayout2;
                            final LottieAnimationView lottieAnimationView3 = lottieAnimationView;
                            final DuxImageView duxImageView6 = duxImageView3;
                            final int i3 = i2;
                            final DuxImageView duxImageView7 = duxImageView4;
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03iY
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    relativeLayout3.setVisibility(0);
                                    if (!z3) {
                                        lottieAnimationView3.setVisibility(8);
                                        duxImageView6.setVisibility(8);
                                    } else if (C961303ia.LIZ) {
                                        lottieAnimationView3.setVisibility(0);
                                        duxImageView6.setVisibility(8);
                                    } else {
                                        lottieAnimationView3.setVisibility(8);
                                        duxImageView6.setVisibility(0);
                                    }
                                    if (!C961303ia.LIZ(i3)) {
                                        duxImageView7.setVisibility(0);
                                    }
                                }
                            });
                            animatorSet.start();
                        }
                    };
                    if (C961303ia.LIZ(i2)) {
                        j = 150;
                    } else {
                        j = 0;
                    }
                    TimonTransmit.android_view_View_postDelayed(relativeLayout2, runnable, j);
                }
            });
        }
    }
}
