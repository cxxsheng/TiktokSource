package X;

import O.O;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.14GI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14GI implements InterfaceC202449143g {
    public final Function0<View> LIZ;
    public final Function0<View> LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final Integer LJ;
    public long LJFF;
    public float LJI;

    @Override // X.InterfaceC202449143g
    public final /* synthetic */ void LIZ(boolean z) {
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        onRefreshStartManually();
        ALog.i("SwipeRefreshHelper", "onReleaseAndRefresh");
    }

    public final DoubleColorBallAnimationView LIZJ() {
        View viewInvoke;
        Function0<View> function0 = this.LIZIZ;
        if (function0 != null) {
            viewInvoke = function0.invoke();
        } else {
            viewInvoke = null;
        }
        if (!(viewInvoke instanceof DoubleColorBallAnimationView)) {
            return null;
        }
        return (DoubleColorBallAnimationView) viewInvoke;
    }

    public final View LIZLLL() {
        View viewInvoke;
        C1365210lWO c1365210lWO;
        Function0<View> function0 = this.LIZ;
        if (function0 != null) {
            viewInvoke = function0.invoke();
        } else {
            viewInvoke = null;
        }
        if (!(viewInvoke instanceof C1365210lWO) || (c1365210lWO = (C1365210lWO) viewInvoke) == null) {
            return null;
        }
        return c1365210lWO.getTitleLayout();
    }

    public final View LIZIZ() {
        View viewInvoke;
        ViewParent parent;
        Function0<View> function0 = this.LIZ;
        if (function0 != null) {
            viewInvoke = function0.invoke();
        } else {
            viewInvoke = null;
        }
        if ((viewInvoke instanceof C1365210lWO) && viewInvoke != null) {
            parent = viewInvoke.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null) {
            viewLIZIZ.setAlpha(1.0f);
        }
        View viewLIZIZ2 = LIZIZ();
        if (viewLIZIZ2 != null) {
            viewLIZIZ2.setTranslationY(0.0f);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationViewLIZJ = LIZJ();
        if (doubleColorBallAnimationViewLIZJ != null) {
            doubleColorBallAnimationViewLIZJ.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationViewLIZJ2 = LIZJ();
        if (doubleColorBallAnimationViewLIZJ2 != null) {
            doubleColorBallAnimationViewLIZJ2.LIZJ();
        }
        View viewLIZLLL = LIZLLL();
        if (viewLIZLLL != null) {
            viewLIZLLL.setAlpha(1.0f);
        }
        View viewLIZLLL2 = LIZLLL();
        if (viewLIZLLL2 != null) {
            viewLIZLLL2.setVisibility(0);
        }
        Integer num = this.LJ;
        if (num != null) {
            int iIntValue = num.intValue();
            View view = this.LIZJ;
            if (view != null) {
                view.setVisibility(iIntValue);
            }
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.LIZLLL;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        ALog.i("SwipeRefreshHelper", "onRefreshFinish");
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null) {
            viewLIZIZ.setAlpha(1.0f);
        }
        View viewLIZIZ2 = LIZIZ();
        if (viewLIZIZ2 != null) {
            viewLIZIZ2.setTranslationY(0.0f);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationViewLIZJ = LIZJ();
        if (doubleColorBallAnimationViewLIZJ != null) {
            doubleColorBallAnimationViewLIZJ.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationViewLIZJ2 = LIZJ();
        if (doubleColorBallAnimationViewLIZJ2 != null) {
            doubleColorBallAnimationViewLIZJ2.LIZIZ();
        }
        View viewLIZLLL = LIZLLL();
        if (viewLIZLLL != null) {
            viewLIZLLL.setAlpha(0.0f);
        }
        Integer tabTitleLayoutVisibilityOnSwipeRefreshStartManually = C20639115ik.LIZIZ.getTabTitleLayoutVisibilityOnSwipeRefreshStartManually();
        if (tabTitleLayoutVisibilityOnSwipeRefreshStartManually != null) {
            int iIntValue = tabTitleLayoutVisibilityOnSwipeRefreshStartManually.intValue();
            View viewLIZLLL2 = LIZLLL();
            if (viewLIZLLL2 != null) {
                viewLIZLLL2.setVisibility(iIntValue);
            }
        }
        View view = this.LIZJ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.LIZLLL;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        ALog.i("SwipeRefreshHelper", "onRefreshStartManually");
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        final float translationY;
        int height;
        View viewLIZIZ = LIZIZ();
        final float translationY2 = 0.0f;
        if (viewLIZIZ != null) {
            translationY = viewLIZIZ.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view = this.LIZLLL;
        if (view != null) {
            translationY2 = view.getTranslationY();
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            height = view2.getHeight();
        } else {
            height = 0;
        }
        final float f = height * (-0.1f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.14GJ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                View view3 = this.a.LIZLLL;
                if (view3 != null) {
                    float f2 = f;
                    view3.setTranslationY(f2 - ((f2 - translationY2) * fFloatValue));
                }
                View viewLIZIZ2 = this.a.LIZIZ();
                if (viewLIZIZ2 != null) {
                    viewLIZIZ2.setTranslationY(translationY * fFloatValue);
                }
                View viewLIZIZ3 = this.a.LIZIZ();
                if (viewLIZIZ3 != null) {
                    viewLIZIZ3.setAlpha(RangesKt___RangesKt.coerceAtLeast(1 - (2 * fFloatValue), 0.0f));
                }
                View viewLIZLLL = this.a.LIZLLL();
                if (viewLIZLLL != null) {
                    viewLIZLLL.setAlpha(RangesKt___RangesKt.coerceAtLeast((fFloatValue * 2) - 1, 0.0f));
                }
            }
        });
        valueAnimatorOfFloat.setDuration((long) (translationY * 10));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.14GK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.onRefreshFinish();
                ALog.i("SwipeRefreshHelper", "onReleaseAndScrollBack animation cacel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.onRefreshFinish();
                ALog.i("SwipeRefreshHelper", "onReleaseAndScrollBack animation end");
            }
        });
        valueAnimatorOfFloat.start();
        ALog.i("SwipeRefreshHelper", "onReleaseAndScrollBack");
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        View view;
        View viewLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        int height;
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null) {
            viewLIZIZ.setAlpha(C14GH.LIZIZ(f2));
        }
        View viewLIZIZ2 = LIZIZ();
        if (viewLIZIZ2 != null) {
            View viewLIZIZ3 = LIZIZ();
            if (viewLIZIZ3 != null) {
                height = viewLIZIZ3.getHeight();
            } else {
                height = 0;
            }
            viewLIZIZ2.setTranslationY(height * 0.1f * f2);
        }
        View view2 = this.LIZLLL;
        if (view2 != null) {
            view2.setTranslationY(view2.getHeight() * 0.1f * (f2 - 1));
        }
        View view3 = this.LIZLLL;
        if (view3 != null) {
            view3.setAlpha(C14GH.LIZ(f2));
        }
        View view4 = this.LIZLLL;
        if ((view4 == null || view4.getVisibility() != 0) && (view = this.LIZLLL) != null) {
            view.setVisibility(0);
        }
        View viewLIZLLL2 = LIZLLL();
        if ((viewLIZLLL2 == null || viewLIZLLL2.getVisibility() != 0) && (viewLIZLLL = LIZLLL()) != null) {
            viewLIZLLL.setVisibility(0);
        }
        View viewLIZLLL3 = LIZLLL();
        if (viewLIZLLL3 != null) {
            viewLIZLLL3.setAlpha(1.0f);
        }
        if (f2 >= 1.0f && this.LJI < 1.0f) {
            try {
                if (System.currentTimeMillis() - this.LJFF > 550.0f) {
                    this.LJFF = System.currentTimeMillis();
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
                        Window window = topActivity.getWindow();
                        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setHapticFeedbackEnabled(true);
                        }
                        Window window2 = topActivity.getWindow();
                        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.performHapticFeedback(3);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.swi24.swi25", "trivib1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, O.C("SwipeRefreshHelper triggerVibrator error: ", e.getMessage()));
            }
        }
        this.LJI = f2;
        Integer indicatorVisibilityOnSwipeRefreshOverScroll = C20639115ik.LIZIZ.getIndicatorVisibilityOnSwipeRefreshOverScroll();
        if (indicatorVisibilityOnSwipeRefreshOverScroll != null) {
            int iIntValue = indicatorVisibilityOnSwipeRefreshOverScroll.intValue();
            View view5 = this.LIZJ;
            if (view5 != null) {
                view5.setVisibility(iIntValue);
            }
        }
    }

    public C14GI(View view, View view2, Function0 function0, Function0 function02) {
        Integer numValueOf;
        this.LIZ = function0;
        this.LIZIZ = function02;
        this.LIZJ = view;
        this.LIZLLL = view2;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        } else {
            numValueOf = null;
        }
        this.LJ = numValueOf;
    }
}
