package X;

import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fXS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1135230fXS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WatchVideoTaskComponent a;
    public final /* synthetic */ C1133030fTu b;
    public final /* synthetic */ boolean c = true;

    public RunnableC1135230fXS(WatchVideoTaskComponent watchVideoTaskComponent, C1133030fTu c1133030fTu) {
        this.a = watchVideoTaskComponent;
        this.b = c1133030fTu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final boolean z;
        C1135250fXU c1135250fXULLLLL = this.a.LLLLL(true);
        List<C1135250fXU> listLLLLLIL = this.a.LLLLLIL();
        if (listLLLLLIL != null) {
            final C1133030fTu c1133030fTu = this.b;
            boolean z2 = this.c;
            for (final C1135250fXU c1135250fXU : listLLLLLIL) {
                if (Intrinsics.areEqual(c1135250fXU, c1135250fXULLLLL) && z2) {
                    z = true;
                } else {
                    z = false;
                }
                if (c1133030fTu != null) {
                    c1135250fXU.getClass();
                    if (c1133030fTu.LJ()) {
                        final LottieAnimationView lottieAnimationView = c1135250fXU.d;
                        if (!Intrinsics.areEqual(c1135250fXU.e, c1133030fTu.LJI())) {
                            c1135250fXU.e = c1133030fTu.LJI();
                            if (lottieAnimationView != null) {
                                Context context = c1135250fXU.a.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                c1133030fTu.LJFF(context, "watch_video_task_bg_lottie", lottieAnimationView, new InterfaceC1130430fPi() { // from class: X.0fXV
                                    public final /* synthetic */ boolean LJ = true;

                                    @Override // X.InterfaceC1130430fPi
                                    public final void invoke(boolean z3) {
                                        if (z3) {
                                            c1135250fXU.e = c1133030fTu.LJI();
                                            LottieAnimationView lottieAnimationView2 = c1135250fXU.d;
                                            if (lottieAnimationView2 != null) {
                                                lottieAnimationView2.setVisibility(0);
                                            }
                                            if (z) {
                                                lottieAnimationView.cancelAnimation();
                                                lottieAnimationView.setProgress(0.0f);
                                                if (this.LJ) {
                                                    lottieAnimationView.setRepeatCount(-1);
                                                }
                                                lottieAnimationView.playAnimation();
                                                return;
                                            }
                                            lottieAnimationView.setProgress(1.0f);
                                            return;
                                        }
                                        c1135250fXU.e = null;
                                    }
                                });
                            }
                        }
                    }
                }
                View view = c1135250fXU.c;
                if (view == null || view.getVisibility() != 0) {
                    if (z) {
                        Animator animator = c1135250fXU.f;
                        if (animator != null) {
                            animator.cancel();
                        }
                        Animator animator2 = c1135250fXU.g;
                        if (animator2 != null) {
                            animator2.cancel();
                        }
                        c1135250fXU.f = null;
                        c1135250fXU.g = null;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(c1135250fXU, 39));
                        valueAnimatorOfFloat.setDuration(333L);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playSequentially(valueAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fXb
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view2 = c1135250fXU.c;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                }
                            }
                        });
                        animatorSet.start();
                        c1135250fXU.f = animatorSet;
                    } else {
                        View view2 = c1135250fXU.c;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        View view3 = c1135250fXU.c;
                        if (view3 != null) {
                            view3.setAlpha(1.0f);
                        }
                    }
                }
            }
        }
    }
}
