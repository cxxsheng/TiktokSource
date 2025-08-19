package X;

import Y.AUListenerS2S0100002_40;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.event.RefreshFragmentType;
import com.ss.android.ugc.aweme.feed.event.RefreshType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.14GR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14GR implements InterfaceC202449143g {
    public final View LIZ;
    public final View LIZIZ;
    public final DoubleColorBallAnimationView LIZJ;
    public final TextView LIZLLL;
    public final C1BUD LJ;
    public final String LJFF;
    public final RefreshFragmentType LJI;
    public ValueAnimator LJII;
    public ValueAnimator LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        LIZ(false);
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onRefreshStartManually");
        ValueAnimator valueAnimator = this.LJIIIIZZ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJII;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        View view = this.LIZ;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
        }
        View view3 = this.LIZIZ;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        LIZIZ(true, false);
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        float translationY;
        C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onReleaseAndRefresh");
        float translationY2 = 0.0f;
        EventBusWrapper.post(new C775980UPh(RefreshType.RELEASE_REFRESH, 0.0f, 0.0f, this.LJI));
        View view = this.LIZ;
        if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            translationY2 = view2.getTranslationY();
        }
        ValueAnimator valueAnimator = this.LJIIIIZZ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS2S0100002_40(this, translationY2, translationY, 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.14GT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView = this.a.LIZLLL;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                View view3 = this.a.LIZ;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = this.a.LIZ;
                if (view4 != null) {
                    view4.setTranslationY(0.0f);
                }
                View view5 = this.a.LIZIZ;
                if (view5 != null) {
                    view5.setTranslationY(0.0f);
                }
                C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onReleaseAndRefresh animation cacel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView = this.a.LIZLLL;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                View view3 = this.a.LIZ;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = this.a.LIZ;
                if (view4 != null) {
                    view4.setTranslationY(0.0f);
                }
                View view5 = this.a.LIZIZ;
                if (view5 != null) {
                    view5.setTranslationY(0.0f);
                }
                C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onReleaseAndRefresh animation end");
            }
        });
        valueAnimatorOfFloat.setDuration((long) (translationY * 2));
        this.LJIIIIZZ = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        View view3 = this.LIZIZ;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZJ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(4);
        }
        LIZIZ(true, false);
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        float translationY;
        C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onReleaseAndScrollBack");
        float translationY2 = 0.0f;
        EventBusWrapper.post(new C775980UPh(RefreshType.ABORT, 0.0f, 0.0f, this.LJI));
        View view = this.LIZ;
        if (view != null) {
            translationY = view.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            translationY2 = view2.getTranslationY();
        }
        ValueAnimator valueAnimator = this.LJII;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS2S0100002_40(this, translationY2, translationY, 3));
        valueAnimatorOfFloat.setDuration((long) Math.abs(translationY2 * 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.14GS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.LIZIZ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.a.LIZ;
                if (view4 != null) {
                    view4.setTranslationY(0.0f);
                }
                View view5 = this.a.LIZ;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                TextView textView = this.a.LIZLLL;
                if (textView != null) {
                    textView.setAlpha(0.0f);
                }
                C14GR c14gr = this.a;
                c14gr.LJIIIZ = false;
                c14gr.LJIIJ = false;
                C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onReleaseAndScrollBack animation cacel");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.LIZIZ;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.a.LIZ;
                if (view4 != null) {
                    view4.setTranslationY(0.0f);
                }
                View view5 = this.a.LIZ;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                TextView textView = this.a.LIZLLL;
                if (textView != null) {
                    textView.setAlpha(0.0f);
                }
                C14GR c14gr = this.a;
                c14gr.LJIIIZ = false;
                c14gr.LJIIJ = false;
                C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onReleaseAndScrollBack animation end");
            }
        });
        this.LJII = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        LIZIZ(false, false);
    }

    @Override // X.InterfaceC202449143g
    public final void LIZ(boolean z) {
        C1BU5.LIZIZ.LIZLLL("TabInnerMainLoading", "onRefreshFinish");
        ValueAnimator valueAnimator = this.LJII;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.LJIIIIZZ;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        LIZIZ(false, z);
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setTranslationY(0.0f);
        }
        View view3 = this.LIZ;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        this.LJIIIZ = false;
        this.LJIIJ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r10, boolean r11) {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            java.lang.String r4 = ""
            if (r1 == 0) goto L54
            java.lang.String r0 = r9.LJFF
            if (r0 != 0) goto Ld
            r0 = r4
        Ld:
            android.view.View r0 = r1.getTabView(r0)
            if (r0 == 0) goto L54
            int r3 = r0.getWidth()
        L17:
            r5 = r10
            if (r5 == 0) goto L3c
            if (r3 <= 0) goto L3c
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            androidx.lifecycle.LifecycleOwner r2 = r0.getMainActivityLifecycleOwner()
            if (r2 == 0) goto L3c
            X.0Up6 r1 = X.C788130Up6.LIZ
            java.lang.Class<X.1BQn> r0 = X.InterfaceC2208901BQn.class
            r1.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r1 = X.C788130Up6.LJFF(r0, r2)
            X.1BQn r1 = (X.InterfaceC2208901BQn) r1
            if (r1 == 0) goto L3c
            java.lang.String r0 = r9.LJFF
            if (r0 == 0) goto L38
            r4 = r0
        L38:
            r0 = 1
            r1.C90(r4, r0)
        L3c:
            X.14GQ r0 = new X.14GQ
            r0.<init>(r5)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            if (r3 <= 0) goto L53
            X.1BUD r3 = r9.LJ
            if (r3 == 0) goto L53
            java.lang.String r4 = r9.LJFF
            r7 = 0
            r8 = 8
            r6 = r11
            X.C1BUD.LIZJ(r3, r4, r5, r6, r7, r8)
        L53:
            return
        L54:
            r3 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14GR.LIZIZ(boolean, boolean):void");
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        View view;
        TextView textView;
        Number numberValueOf;
        Number numberValueOf2;
        EventBusWrapper.post(new C775980UPh(RefreshType.PULL, f, f2, this.LJI));
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setAlpha(C14GH.LIZIZ(f2));
        }
        View view3 = this.LIZ;
        if (view3 != null) {
            if (f2 <= 0.5d) {
                numberValueOf2 = Float.valueOf(6 * f2 * 2);
            } else {
                numberValueOf2 = 6;
            }
            view3.setTranslationY(numberValueOf2.floatValue());
        }
        View view4 = this.LIZIZ;
        if (view4 != null) {
            double d = f2;
            if (d <= 0.75d) {
                numberValueOf = -10;
            } else {
                numberValueOf = Double.valueOf((-10) * (1 - ((d - 0.75d) * 4)));
            }
            view4.setTranslationY(numberValueOf.floatValue());
        }
        View view5 = this.LIZIZ;
        if (view5 != null) {
            view5.setAlpha(C14GH.LIZ(f2));
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZJ;
        if (doubleColorBallAnimationView != null && doubleColorBallAnimationView.getVisibility() == 0) {
            this.LIZJ.setVisibility(4);
        }
        View view6 = this.LIZIZ;
        if ((view6 == null || view6.getVisibility() != 0) && (view = this.LIZIZ) != null) {
            view.setVisibility(0);
        }
        TextView textView2 = this.LIZLLL;
        if ((textView2 == null || textView2.getVisibility() != 0) && (textView = this.LIZLLL) != null) {
            textView.setVisibility(0);
        }
        TextView textView3 = this.LIZLLL;
        if (textView3 != null) {
            textView3.setAlpha(1.0f);
        }
        if (!this.LJIIIZ) {
            this.LJIIIZ = true;
            C2209801BTz.LIZ(this.LIZLLL, this.LJFF);
        }
        if (!this.LJIIJ && f2 >= 1.0f) {
            this.LJIIJ = true;
            try {
                TextView textView4 = this.LIZLLL;
                if (textView4 != null) {
                    textView4.performHapticFeedback(0, 1);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.loa5.tab46", "orea5pulthr1", "java/lang/Throwable", ProfileManager.VERSION);
                C1BU5.LIZIZ.LIZIZ("TabInnerMainLoading", "onReachPullThreshold crash", th);
            }
        }
    }

    public C14GR(View view, View view2, DoubleColorBallAnimationView doubleColorBallAnimationView, TextView textView, C1BS9 c1bs9, String str, RefreshFragmentType fragmentType) {
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = doubleColorBallAnimationView;
        this.LIZLLL = textView;
        this.LJ = c1bs9;
        this.LJFF = str;
        this.LJI = fragmentType;
    }
}
