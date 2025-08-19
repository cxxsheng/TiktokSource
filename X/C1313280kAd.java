package X;

import Y.AUListenerS0S0100003_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313280kAd implements InterfaceC202449143g {
    public final DoubleColorBallAnimationView LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final List<View> LJI;
    public ValueAnimator LJII;

    @Override // X.InterfaceC202449143g
    public final /* synthetic */ void LIZ(boolean z) {
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        View view = this.LIZLLL;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
        ValueAnimator valueAnimator = this.LJII;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        View view = this.LIZLLL;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.LIZIZ;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        float translationY;
        float translationY2;
        View view = this.LJFF;
        float translationY3 = 0.0f;
        if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view2 = this.LJ;
        if (view2 != null) {
            translationY2 = view2.getTranslationY();
        } else {
            translationY2 = 0.0f;
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            translationY3 = view3.getTranslationY();
        }
        ValueAnimator valueAnimator = this.LJII;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100003_28(this, translationY3, translationY, translationY2, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kAf
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view4 = this.a.LIZIZ;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                View view6 = this.a.LJFF;
                if (view6 != null) {
                    view6.setTranslationY(0.0f);
                }
                View view7 = this.a.LJ;
                if (view7 != null) {
                    view7.setAlpha(1.0f);
                }
                View view8 = this.a.LJ;
                if (view8 != null) {
                    view8.setTranslationY(0.0f);
                }
                List<View> list = this.a.LJI;
                if (list != null) {
                    for (View view9 : list) {
                        if (view9 != null) {
                            view9.setAlpha(1.0f);
                            view9.setTranslationY(0.0f);
                        }
                    }
                }
                View view10 = this.a.LIZLLL;
                if (view10 != null) {
                    view10.setAlpha(1.0f);
                }
                View view11 = this.a.LIZLLL;
                if (view11 != null) {
                    view11.setTranslationY(0.0f);
                }
                View view12 = this.a.LIZJ;
                if (view12 != null) {
                    view12.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view4 = this.a.LIZIZ;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                View view6 = this.a.LJFF;
                if (view6 != null) {
                    view6.setAlpha(1.0f);
                }
                View view7 = this.a.LJ;
                if (view7 != null) {
                    view7.setAlpha(1.0f);
                }
                List<View> list = this.a.LJI;
                if (list != null) {
                    for (View view8 : list) {
                        if (view8 != null) {
                            view8.setAlpha(1.0f);
                        }
                    }
                }
                View view9 = this.a.LIZLLL;
                if (view9 != null) {
                    view9.setTranslationY(0.0f);
                }
                View view10 = this.a.LIZLLL;
                if (view10 != null) {
                    view10.setTranslationY(0.0f);
                }
                View view11 = this.a.LIZJ;
                if (view11 != null) {
                    view11.setTranslationY(0.0f);
                }
            }
        });
        valueAnimatorOfFloat.setDuration((long) ((translationY3 * 2) / 0.85f));
        this.LJII = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        View view4 = this.LIZJ;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
        View view5 = this.LIZLLL;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        float translationY;
        float translationY2;
        View view = this.LJFF;
        float translationY3 = 0.0f;
        if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view2 = this.LJ;
        if (view2 != null) {
            translationY2 = view2.getTranslationY();
        } else {
            translationY2 = 0.0f;
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            translationY3 = view3.getTranslationY();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100003_28(this, translationY3, translationY, translationY2, 1));
        valueAnimatorOfFloat.setDuration((long) ((translationY3 * 2) / 0.85f));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kAe
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view4 = this.a.LIZJ;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView = this.a.LIZ;
                if (doubleColorBallAnimationView != null) {
                    doubleColorBallAnimationView.setVisibility(8);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setTranslationY(0.0f);
                }
                View view6 = this.a.LJFF;
                if (view6 != null) {
                    view6.setAlpha(1.0f);
                }
                View view7 = this.a.LJ;
                if (view7 != null) {
                    view7.setTranslationY(0.0f);
                }
                View view8 = this.a.LJ;
                if (view8 != null) {
                    view8.setAlpha(1.0f);
                }
                List<View> list = this.a.LJI;
                if (list != null) {
                    for (View view9 : list) {
                        if (view9 != null) {
                            view9.setAlpha(1.0f);
                            view9.setTranslationY(0.0f);
                        }
                    }
                }
                View view10 = this.a.LIZLLL;
                if (view10 != null) {
                    view10.setTranslationY(0.0f);
                }
                View view11 = this.a.LIZLLL;
                if (view11 != null) {
                    view11.setAlpha(1.0f);
                }
                View view12 = this.a.LIZIZ;
                if (view12 != null) {
                    view12.setAlpha(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view4 = this.a.LIZJ;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView = this.a.LIZ;
                if (doubleColorBallAnimationView != null) {
                    doubleColorBallAnimationView.setVisibility(8);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setTranslationY(0.0f);
                }
                View view6 = this.a.LJFF;
                if (view6 != null) {
                    view6.setAlpha(1.0f);
                }
                View view7 = this.a.LJ;
                if (view7 != null) {
                    view7.setTranslationY(0.0f);
                }
                View view8 = this.a.LJ;
                if (view8 != null) {
                    view8.setAlpha(1.0f);
                }
                List<View> list = this.a.LJI;
                if (list != null) {
                    for (View view9 : list) {
                        if (view9 != null) {
                            view9.setAlpha(1.0f);
                            view9.setTranslationY(0.0f);
                        }
                    }
                }
                View view10 = this.a.LIZLLL;
                if (view10 != null) {
                    view10.setTranslationY(0.0f);
                }
                View view11 = this.a.LIZLLL;
                if (view11 != null) {
                    view11.setAlpha(1.0f);
                }
                View view12 = this.a.LIZIZ;
                if (view12 != null) {
                    view12.setAlpha(0.0f);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View view;
        View view2;
        View view3 = this.LJFF;
        if (view3 != null) {
            view3.setAlpha(1 - (2 * f2));
        }
        View view4 = this.LJFF;
        if (view4 != null) {
            view4.setTranslationY(f);
        }
        View view5 = this.LJ;
        if (view5 != null) {
            view5.setAlpha(1 - (2 * f2));
        }
        View view6 = this.LJ;
        if (view6 != null) {
            view6.setTranslationY(f);
        }
        View view7 = this.LIZLLL;
        if (view7 != null) {
            view7.setAlpha(1 - (2 * f2));
        }
        View view8 = this.LIZLLL;
        if (view8 != null) {
            view8.setTranslationY(f);
        }
        View view9 = this.LIZJ;
        if (view9 != null) {
            view9.setTranslationY(0.85f * f);
        }
        View view10 = this.LIZJ;
        if (view10 != null) {
            view10.setAlpha((2 * f2) - 1);
        }
        List<View> list = this.LJI;
        if (list != null) {
            for (View view11 : list) {
                if (view11 != null) {
                    view11.setAlpha(1 - (2 * f2));
                    view11.setTranslationY(f);
                }
            }
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.LIZ;
        if ((doubleColorBallAnimationView2 == null || doubleColorBallAnimationView2.getVisibility() != 0) && (doubleColorBallAnimationView = this.LIZ) != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.LIZ;
        if (doubleColorBallAnimationView3 != null) {
            doubleColorBallAnimationView3.setProgress(f2);
        }
        View view12 = this.LIZJ;
        if ((view12 == null || view12.getVisibility() != 0) && (view = this.LIZJ) != null) {
            view.setVisibility(0);
        }
        View view13 = this.LIZIZ;
        if ((view13 == null || view13.getVisibility() != 0) && (view2 = this.LIZIZ) != null) {
            view2.setVisibility(0);
        }
        View view14 = this.LIZIZ;
        if (view14 != null) {
            view14.setAlpha(1.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1313280kAd(DoubleColorBallAnimationView doubleColorBallAnimationView, View view, View view2, View view3, View view4, View view5, List<? extends View> list) {
        this.LIZ = doubleColorBallAnimationView;
        this.LIZIZ = view;
        this.LIZJ = view2;
        this.LIZLLL = view3;
        this.LJ = view4;
        this.LJFF = view5;
        this.LJI = list;
    }
}
