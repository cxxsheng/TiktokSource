package X;

import android.animation.Animator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0fVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133890fVI {
    public final View LIZ;
    public final TextView LIZIZ;
    public ViewPropertyAnimator LIZJ;
    public ViewPropertyAnimator LIZLLL;
    public ViewPropertyAnimator LJ;
    public final RunnableC1133900fVJ LJFF = new Runnable() { // from class: X.0fVJ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewPropertyAnimator viewPropertyAnimatorAnimate;
            ViewPropertyAnimator viewPropertyAnimatorScaleX;
            ViewPropertyAnimator viewPropertyAnimatorScaleY;
            ViewPropertyAnimator duration;
            ViewPropertyAnimator interpolator;
            final C1133890fVI c1133890fVI = this.a;
            TextView textView = c1133890fVI.LIZIZ;
            if (textView != null) {
                textView.setScaleX(0.0f);
            }
            TextView textView2 = c1133890fVI.LIZIZ;
            if (textView2 != null) {
                textView2.setScaleY(0.0f);
            }
            UIUtils.setViewVisibility(c1133890fVI.LIZIZ, 0);
            TextView textView3 = c1133890fVI.LIZIZ;
            if (textView3 != null) {
                viewPropertyAnimatorAnimate = textView3.animate();
            } else {
                viewPropertyAnimatorAnimate = null;
            }
            c1133890fVI.LIZJ = viewPropertyAnimatorAnimate;
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.3f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.3f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new C1138540fcn())) != null) {
                interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0fVK
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c1133890fVI.LIZJ = null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1160410gC4.LIZ("onAnimationStart", "onAnimationStart");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
                        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
                        ViewPropertyAnimator duration2;
                        ViewPropertyAnimator interpolator2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        final C1133890fVI c1133890fVI2 = c1133890fVI;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = null;
                        c1133890fVI2.LIZJ = null;
                        TextView textView4 = c1133890fVI2.LIZIZ;
                        if (textView4 != null) {
                            viewPropertyAnimatorAnimate2 = textView4.animate();
                        }
                        c1133890fVI2.LIZLLL = viewPropertyAnimatorAnimate2;
                        if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate2.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(1.0f)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(100L)) != null && (interpolator2 = duration2.setInterpolator(new C1138540fcn())) != null) {
                            interpolator2.setListener(new Animator.AnimatorListener() { // from class: X.0fVM
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    C1133890fVI c1133890fVI3 = c1133890fVI2;
                                    c1133890fVI3.LIZLLL = null;
                                    TextView textView5 = c1133890fVI3.LIZIZ;
                                    if (textView5 != null) {
                                        textView5.setScaleX(1.0f);
                                    }
                                    TextView textView6 = c1133890fVI2.LIZIZ;
                                    if (textView6 != null) {
                                        textView6.setScaleY(1.0f);
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    C1133890fVI c1133890fVI3 = c1133890fVI2;
                                    c1133890fVI3.LIZLLL = null;
                                    TextView textView5 = c1133890fVI3.LIZIZ;
                                    if (textView5 != null) {
                                        textView5.setScaleX(1.0f);
                                    }
                                    TextView textView6 = c1133890fVI2.LIZIZ;
                                    if (textView6 != null) {
                                        textView6.setScaleY(1.0f);
                                    }
                                    C1133890fVI c1133890fVI4 = c1133890fVI2;
                                    View view = c1133890fVI4.LIZ;
                                    if (view != null) {
                                        TimonTransmit.android_view_View_postDelayed(view, c1133890fVI4.LJI, 900L);
                                    }
                                }
                            });
                        }
                        ViewPropertyAnimator viewPropertyAnimator = c1133890fVI2.LIZLLL;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.start();
                        }
                    }
                });
            }
            ViewPropertyAnimator viewPropertyAnimator = c1133890fVI.LIZJ;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.start();
            }
        }
    };
    public final RunnableC1133920fVL LJI = new Runnable() { // from class: X.0fVL
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewPropertyAnimator viewPropertyAnimatorAnimate;
            ViewPropertyAnimator viewPropertyAnimatorScaleX;
            ViewPropertyAnimator viewPropertyAnimatorScaleY;
            ViewPropertyAnimator duration;
            ViewPropertyAnimator interpolator;
            final C1133890fVI c1133890fVI = this.a;
            TextView textView = c1133890fVI.LIZIZ;
            if (textView != null) {
                viewPropertyAnimatorAnimate = textView.animate();
            } else {
                viewPropertyAnimatorAnimate = null;
            }
            c1133890fVI.LJ = viewPropertyAnimatorAnimate;
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(0.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new C1138530fcm())) != null) {
                interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0fVN
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        TextView textView2 = c1133890fVI.LIZIZ;
                        if (textView2 != null) {
                            textView2.setScaleX(1.0f);
                        }
                        TextView textView3 = c1133890fVI.LIZIZ;
                        if (textView3 != null) {
                            textView3.setScaleY(1.0f);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1133890fVI c1133890fVI2 = c1133890fVI;
                        c1133890fVI2.LJ = null;
                        TextView textView2 = c1133890fVI2.LIZIZ;
                        if (textView2 != null) {
                            textView2.setScaleX(1.0f);
                        }
                        TextView textView3 = c1133890fVI.LIZIZ;
                        if (textView3 != null) {
                            textView3.setScaleY(1.0f);
                        }
                        UIUtils.setViewVisibility(c1133890fVI.LIZIZ, 8);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1133890fVI c1133890fVI2 = c1133890fVI;
                        c1133890fVI2.LJ = null;
                        TextView textView2 = c1133890fVI2.LIZIZ;
                        if (textView2 != null) {
                            textView2.setScaleX(1.0f);
                        }
                        TextView textView3 = c1133890fVI.LIZIZ;
                        if (textView3 != null) {
                            textView3.setScaleY(1.0f);
                        }
                        UIUtils.setViewVisibility(c1133890fVI.LIZIZ, 8);
                    }
                });
            }
            ViewPropertyAnimator viewPropertyAnimator = c1133890fVI.LJ;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.start();
            }
        }
    };
    public final int LJII;

    public final void LIZ(C1129790fOg config) {
        float fFloatValue;
        C1133000fTr c1133000fTrLJ;
        C1133020fTt c1133020fTtLJFF;
        Float fLJI;
        float fIntValue;
        C1133000fTr c1133000fTrLJ2;
        C1133020fTt c1133020fTtLJFF2;
        C1132930fTk c1132930fTkLJIIIIZZ;
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(config, "config");
        ViewPropertyAnimator viewPropertyAnimator = this.LIZJ;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.LIZLLL;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator3 = this.LJ;
        if (viewPropertyAnimator3 != null) {
            viewPropertyAnimator3.cancel();
        }
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        TextView textView = this.LIZIZ;
        if (textView != null) {
            String str = config.LJFF;
            String strLIZ = config.LIZ();
            if (strLIZ.length() == 0) {
                strLIZ = "#FFF289";
            }
            C1132990fTq c1132990fTq = config.LJIIIZ;
            if (c1132990fTq != null && (c1133000fTrLJ2 = c1132990fTq.LJ()) != null && (c1133020fTtLJFF2 = c1133000fTrLJ2.LJFF()) != null && (c1132930fTkLJIIIIZZ = c1133020fTtLJFF2.LJIIIIZZ()) != null && (numLIZLLL = c1132930fTkLJIIIIZZ.LIZLLL()) != null) {
                fIntValue = numLIZLLL.intValue();
            } else {
                fIntValue = 12.0f;
            }
            textView.setText(UIExtKt.LIZ(1.0f, CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(str, strLIZ, false, null, fIntValue, null))));
        }
        C1132990fTq c1132990fTq2 = config.LJIIIZ;
        if (c1132990fTq2 != null && (c1133000fTrLJ = c1132990fTq2.LJ()) != null && (c1133020fTtLJFF = c1133000fTrLJ.LJFF()) != null && (fLJI = c1133020fTtLJFF.LJI()) != null) {
            fFloatValue = fLJI.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        TextView textView2 = this.LIZIZ;
        if (textView2 != null) {
            IMExtKt.LJIILL(textView2, this.LJII + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view = this.LIZ;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, this.LJFF, 1200L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0fVJ] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0fVL] */
    public C1133890fVI(View view, TextView textView) {
        this.LIZ = view;
        this.LIZIZ = textView;
        this.LJII = IMExtKt.LJFF(textView);
    }
}
