package X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130320fPX {
    public final View LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public ViewPropertyAnimator LIZLLL;
    public ViewPropertyAnimator LJ;
    public ViewPropertyAnimator LJFF;
    public ViewPropertyAnimator LJI;
    public ViewPropertyAnimator LJII;
    public final RunnableC1130330fPY LJIIIIZZ = new Runnable() { // from class: X.0fPY
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewPropertyAnimator viewPropertyAnimatorAnimate;
            ViewPropertyAnimator viewPropertyAnimatorScaleX;
            ViewPropertyAnimator viewPropertyAnimatorScaleY;
            ViewPropertyAnimator duration;
            ViewPropertyAnimator interpolator;
            final C1130320fPX c1130320fPX = this.a;
            TextView textView = c1130320fPX.LIZJ;
            if (textView != null) {
                textView.setScaleX(0.0f);
            }
            TextView textView2 = c1130320fPX.LIZJ;
            if (textView2 != null) {
                textView2.setScaleY(0.0f);
            }
            UIUtils.setViewVisibility(c1130320fPX.LIZJ, 0);
            TextView textView3 = c1130320fPX.LIZJ;
            if (textView3 != null) {
                viewPropertyAnimatorAnimate = textView3.animate();
            } else {
                viewPropertyAnimatorAnimate = null;
            }
            c1130320fPX.LJFF = viewPropertyAnimatorAnimate;
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.3f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.3f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new C1138540fcn())) != null) {
                interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0fPZ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c1130320fPX.LJFF = null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
                        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
                        ViewPropertyAnimator duration2;
                        ViewPropertyAnimator interpolator2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        final C1130320fPX c1130320fPX2 = c1130320fPX;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = null;
                        c1130320fPX2.LJFF = null;
                        TextView textView4 = c1130320fPX2.LIZJ;
                        if (textView4 != null) {
                            viewPropertyAnimatorAnimate2 = textView4.animate();
                        }
                        c1130320fPX2.LJI = viewPropertyAnimatorAnimate2;
                        if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate2.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(1.0f)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(100L)) != null && (interpolator2 = duration2.setInterpolator(new C1138540fcn())) != null) {
                            interpolator2.setListener(new Animator.AnimatorListener() { // from class: X.0fPa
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
                                    C1130320fPX c1130320fPX3 = c1130320fPX2;
                                    c1130320fPX3.LJI = null;
                                    TextView textView5 = c1130320fPX3.LIZJ;
                                    if (textView5 != null) {
                                        textView5.setScaleX(1.0f);
                                    }
                                    TextView textView6 = c1130320fPX2.LIZJ;
                                    if (textView6 != null) {
                                        textView6.setScaleY(1.0f);
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation2) {
                                    Intrinsics.checkNotNullParameter(animation2, "animation");
                                    C1130320fPX c1130320fPX3 = c1130320fPX2;
                                    c1130320fPX3.LJI = null;
                                    TextView textView5 = c1130320fPX3.LIZJ;
                                    if (textView5 != null) {
                                        textView5.setScaleX(1.0f);
                                    }
                                    TextView textView6 = c1130320fPX2.LIZJ;
                                    if (textView6 != null) {
                                        textView6.setScaleY(1.0f);
                                    }
                                    C1130320fPX c1130320fPX4 = c1130320fPX2;
                                    View view = c1130320fPX4.LIZ;
                                    if (view != null) {
                                        TimonTransmit.android_view_View_postDelayed(view, c1130320fPX4.LJIIIZ, 900L);
                                    }
                                }
                            });
                        }
                        ViewPropertyAnimator viewPropertyAnimator = c1130320fPX2.LJI;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.start();
                        }
                    }
                });
            }
            ViewPropertyAnimator viewPropertyAnimator = c1130320fPX.LJFF;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.start();
            }
        }
    };
    public final RunnableC1130360fPb LJIIIZ = new Runnable() { // from class: X.0fPb
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ViewPropertyAnimator viewPropertyAnimatorAnimate;
            ViewPropertyAnimator viewPropertyAnimatorScaleX;
            ViewPropertyAnimator viewPropertyAnimatorScaleY;
            ViewPropertyAnimator duration;
            ViewPropertyAnimator interpolator;
            final C1130320fPX c1130320fPX = this.a;
            TextView textView = c1130320fPX.LIZJ;
            if (textView != null) {
                viewPropertyAnimatorAnimate = textView.animate();
            } else {
                viewPropertyAnimatorAnimate = null;
            }
            c1130320fPX.LJII = viewPropertyAnimatorAnimate;
            if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(0.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(200L)) != null && (interpolator = duration.setInterpolator(new C1138530fcm())) != null) {
                interpolator.setListener(new Animator.AnimatorListener() { // from class: X.0fPc
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        TextView textView2 = c1130320fPX.LIZJ;
                        if (textView2 != null) {
                            textView2.setScaleX(1.0f);
                        }
                        TextView textView3 = c1130320fPX.LIZJ;
                        if (textView3 != null) {
                            textView3.setScaleY(1.0f);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1130320fPX c1130320fPX2 = c1130320fPX;
                        c1130320fPX2.LJII = null;
                        TextView textView2 = c1130320fPX2.LIZJ;
                        if (textView2 != null) {
                            textView2.setScaleX(1.0f);
                        }
                        TextView textView3 = c1130320fPX.LIZJ;
                        if (textView3 != null) {
                            textView3.setScaleY(1.0f);
                        }
                        UIUtils.setViewVisibility(c1130320fPX.LIZJ, 8);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1130320fPX c1130320fPX2 = c1130320fPX;
                        c1130320fPX2.LJII = null;
                        TextView textView2 = c1130320fPX2.LIZJ;
                        if (textView2 != null) {
                            textView2.setScaleX(1.0f);
                        }
                        TextView textView3 = c1130320fPX.LIZJ;
                        if (textView3 != null) {
                            textView3.setScaleY(1.0f);
                        }
                        UIUtils.setViewVisibility(c1130320fPX.LIZJ, 8);
                    }
                });
            }
            ViewPropertyAnimator viewPropertyAnimator = c1130320fPX.LJII;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.start();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0fPY] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0fPb] */
    public C1130320fPX(View view, View view2, TextView textView) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = textView;
    }
}
