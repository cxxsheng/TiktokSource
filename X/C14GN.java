package X;

import Y.AUListenerS2S0100002_40;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.FeedRefreshAnimOptExperiment;
import com.ss.android.ugc.aweme.feed.event.RefreshFragmentType;
import com.ss.android.ugc.aweme.feed.event.RefreshType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.14GN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14GN implements InterfaceC202449143g {
    public final DoubleColorBallAnimationView LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final RefreshFragmentType LJIIIIZZ;
    public final String LJIIIZ;
    public boolean LJIIJ;
    public ValueAnimator LJIIJJI;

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
        ValueAnimator valueAnimator = this.LJIIJJI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZJ();
        }
        ALog.i(this.LJIIIZ, "onRefreshFinish");
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        View view = this.LJ;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.LJFF;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = this.LJFF;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        View view4 = this.LIZJ;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = this.LIZJ;
        if (view5 != null) {
            view5.setAlpha(1.0f);
        }
        View view6 = this.LIZIZ;
        if (view6 != null) {
            view6.setVisibility(4);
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
        EventBusWrapper.post(new C14GQ(true));
        ALog.i(this.LJIIIZ, "onRefreshStartManually");
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        float translationY;
        float translationY2 = 0.0f;
        EventBusWrapper.post(new C775980UPh(RefreshType.ABORT, 0.0f, 0.0f, this.LJIIIIZZ));
        View view = this.LJFF;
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
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS2S0100002_40(this, translationY2, translationY, 1));
        valueAnimatorOfFloat.setDuration((long) (translationY * 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.14GO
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
                ALog.i(this.a.LJIIIZ, "onReleaseAndScrollBack animation cacel");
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
                ALog.i(this.a.LJIIIZ, "onReleaseAndScrollBack animation end");
            }
        });
        valueAnimatorOfFloat.start();
        ALog.i(this.LJIIIZ, "onReleaseAndScrollBack");
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        float translationY;
        float translationY2 = 0.0f;
        EventBusWrapper.post(new C775980UPh(RefreshType.RELEASE_REFRESH, 0.0f, 0.0f, this.LJIIIIZZ));
        View view = this.LJFF;
        if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            translationY2 = view2.getTranslationY();
        }
        ValueAnimator valueAnimator = this.LJIIJJI;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS2S0100002_40(this, translationY2, translationY, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.14GP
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
                ALog.i(this.a.LJIIIZ, "onReleaseAndRefresh animation cacel");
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
                ALog.i(this.a.LJIIIZ, "onReleaseAndRefresh animation end");
            }
        });
        valueAnimatorOfFloat.setDuration((long) (translationY * 2));
        this.LJIIJJI = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        View view3 = this.LIZJ;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.LJ;
        if (view4 != null) {
            view4.setVisibility(4);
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
        EventBusWrapper.post(new C14GQ(true));
        ALog.i(this.LJIIIZ, "onReleaseAndRefresh");
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        View view;
        View view2;
        Number numberValueOf;
        float fFloatValue;
        Number numberValueOf2;
        EventBusWrapper.post(new C775980UPh(RefreshType.PULL, f, f2, this.LJIIIIZZ));
        View view3 = this.LJFF;
        if (view3 != null) {
            view3.setAlpha(C14GH.LIZIZ(f2));
        }
        View view4 = this.LJFF;
        if (view4 != null) {
            boolean z = this.LJIIJ;
            int i = C14GH.LIZ;
            if (z) {
                fFloatValue = (float) (f * 0.4d);
            } else if (FeedRefreshAnimOptExperiment.LIZ()) {
                if (f2 <= 0.5d) {
                    numberValueOf2 = Float.valueOf(C14GH.LIZ * f2 * 2);
                } else {
                    numberValueOf2 = Integer.valueOf(C14GH.LIZ);
                }
                fFloatValue = numberValueOf2.floatValue();
            } else {
                fFloatValue = f;
            }
            view4.setTranslationY(fFloatValue);
        }
        View view5 = this.LIZJ;
        if (view5 != null) {
            boolean z2 = this.LJIIJ;
            int i2 = C14GH.LIZ;
            if (!z2) {
                if (FeedRefreshAnimOptExperiment.LIZ()) {
                    double d = f2;
                    if (d <= 0.75d) {
                        numberValueOf = 0;
                    } else {
                        numberValueOf = Double.valueOf(C14GH.LIZIZ * (d - 0.75d) * 4);
                    }
                } else {
                    numberValueOf = Float.valueOf(f * 0.85f);
                }
                f = numberValueOf.floatValue();
            }
            view5.setTranslationY(f);
        }
        View view6 = this.LIZJ;
        if (view6 != null) {
            view6.setAlpha(C14GH.LIZ(f2));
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

    public C14GN(DoubleColorBallAnimationView doubleColorBallAnimationView, View view, View view2, View view3, View view4, View view5, Integer num, Integer num2, RefreshFragmentType fragmentType) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        this.LIZ = doubleColorBallAnimationView;
        this.LIZIZ = view;
        this.LIZJ = view2;
        this.LIZLLL = view3;
        this.LJ = view4;
        this.LJFF = view5;
        this.LJI = num;
        this.LJII = num2;
        this.LJIIIIZZ = fragmentType;
        this.LJIIIZ = "MainLoadingAnimation";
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
