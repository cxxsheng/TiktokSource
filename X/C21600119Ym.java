package X;

import Y.AUListenerS3S0100002_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19Ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21600119Ym implements InterfaceC202449143g {
    public final DoubleColorBallAnimationView LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public ValueAnimator LJIIIIZZ;

    @Override // X.InterfaceC202449143g
    public final /* synthetic */ void LIZ(boolean z) {
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        View view;
        View view2;
        Integer num = this.LJI;
        if (num != null && (view2 = this.LIZLLL) != null) {
            Intrinsics.checkNotNull(num);
            view2.setVisibility(num.intValue());
        }
        Integer num2 = this.LJII;
        if (num2 != null && (view = this.LJ) != null) {
            Intrinsics.checkNotNull(num2);
            view.setVisibility(num2.intValue());
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        ValueAnimator valueAnimator = this.LJIIIIZZ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        View view = this.LIZLLL;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.LJ;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.LIZJ;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
        View view5 = this.LIZIZ;
        if (view5 != null) {
            view5.setVisibility(4);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.LIZ;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.setCycleBias(1);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.LIZ;
        if (doubleColorBallAnimationView3 != null) {
            doubleColorBallAnimationView3.LIZIZ();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        float translationY;
        View view = this.LJFF;
        float translationY2 = 0.0f;
        if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            translationY2 = view2.getTranslationY();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS3S0100002_44(this, translationY2, translationY, 1));
        valueAnimatorOfFloat.setDuration((long) (translationY * 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.19Yo
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.LIZJ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.a.LJFF;
                if (view4 != null) {
                    view4.setTranslationY(0.0f);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                View view6 = this.a.LIZIZ;
                if (view6 != null) {
                    view6.setAlpha(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.LIZJ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.a.LJFF;
                if (view4 != null) {
                    view4.setTranslationY(0.0f);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                View view6 = this.a.LIZIZ;
                if (view6 != null) {
                    view6.setAlpha(0.0f);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        float translationY;
        View view = this.LJFF;
        float translationY2 = 0.0f;
        if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            translationY2 = view2.getTranslationY();
        }
        ValueAnimator valueAnimator = this.LJIIIIZZ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS3S0100002_44(this, translationY2, translationY, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.19Yn
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.LIZIZ;
                if (view3 != null) {
                    view3.setVisibility(4);
                }
                View view4 = this.a.LJFF;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setTranslationY(0.0f);
                }
                View view6 = this.a.LIZJ;
                if (view6 != null) {
                    view6.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.LIZIZ;
                if (view3 != null) {
                    view3.setVisibility(4);
                }
                View view4 = this.a.LJFF;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
                View view5 = this.a.LJFF;
                if (view5 != null) {
                    view5.setTranslationY(0.0f);
                }
                View view6 = this.a.LIZJ;
                if (view6 != null) {
                    view6.setTranslationY(0.0f);
                }
            }
        });
        valueAnimatorOfFloat.setDuration((long) (translationY * 2));
        this.LJIIIIZZ = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.LIZLLL;
        if (view4 != null) {
            view4.setVisibility(4);
        }
        View view5 = this.LJ;
        if (view5 != null) {
            view5.setVisibility(4);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.LIZ;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.setCycleBias(1);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.LIZ;
        if (doubleColorBallAnimationView3 != null) {
            doubleColorBallAnimationView3.LIZIZ();
        }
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
        View view5 = this.LIZJ;
        if (view5 != null) {
            view5.setTranslationY(f * 0.85f);
        }
        View view6 = this.LIZJ;
        if (view6 != null) {
            view6.setAlpha((2 * f2) - 1);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.LIZ;
        if ((doubleColorBallAnimationView2 == null || doubleColorBallAnimationView2.getVisibility() != 0) && (doubleColorBallAnimationView = this.LIZ) != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.LIZ;
        if (doubleColorBallAnimationView3 != null) {
            doubleColorBallAnimationView3.setProgress(f2);
        }
        View view7 = this.LIZJ;
        if ((view7 == null || view7.getVisibility() != 0) && (view = this.LIZJ) != null) {
            view.setVisibility(0);
        }
        View view8 = this.LIZIZ;
        if ((view8 == null || view8.getVisibility() != 0) && (view2 = this.LIZIZ) != null) {
            view2.setVisibility(0);
        }
        View view9 = this.LIZIZ;
        if (view9 != null) {
            view9.setAlpha(1.0f);
        }
    }

    public C21600119Ym(DoubleColorBallAnimationView doubleColorBallAnimationView, View view, View view2, View view3, View view4, View view5, Integer num, Integer num2) {
        Integer numValueOf;
        this.LIZ = doubleColorBallAnimationView;
        this.LIZIZ = view;
        this.LIZJ = view2;
        this.LIZLLL = view3;
        this.LJ = view4;
        this.LJFF = view5;
        this.LJI = num;
        this.LJII = num2;
        if (num == null) {
            if (view3 != null) {
                numValueOf = Integer.valueOf(view3.getVisibility());
            } else {
                numValueOf = null;
            }
            this.LJI = numValueOf;
        }
        if (num2 == null) {
            this.LJII = view4 != null ? Integer.valueOf(view4.getVisibility()) : null;
        }
    }
}
