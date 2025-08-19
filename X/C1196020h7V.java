package X;

import Y.AUListenerS23S0201000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeedbackEntranceIconStruct;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0h7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1196020h7V extends LinearLayout implements ByteXGenericLifecycleObserver {
    public static final C1195690h6y l = new C1195690h6y();
    public FeelGoodEntranceParams a;
    public final LifecycleOwner b;
    public final Keva c;
    public View d;
    public View e;
    public DmtTextView f;
    public CountDownTimer g;
    public CountDownTimer h;
    public CountDownTimer i;
    public AnimatorSet j;
    public Function0<Unit> k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            reset();
        }
    }

    public final View getEntranceView() {
        return this.d;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.b;
    }

    public final FeelGoodEntranceParams getParams() {
        return this.a;
    }

    public int getEntranceViewInitWidth() {
        return getEntranceViewInitRadius() * 2;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void reset() {
        LIZJ();
        this.a = null;
    }

    public void LIZJ() {
        LIZLLL(true);
        animate().cancel();
        setVisibility(8);
        this.a = null;
    }

    public int getEntranceViewInitRadius() {
        int iconRadius;
        FeedbackEntranceIconStruct feedbackEntranceIconStruct;
        FeelGoodEntranceParams feelGoodEntranceParams = this.a;
        if (feelGoodEntranceParams != null && (feedbackEntranceIconStruct = feelGoodEntranceParams.LJIIJ) != null) {
            iconRadius = feedbackEntranceIconStruct.getIconRadius();
        } else {
            iconRadius = 18;
        }
        return (int) C938603ev.LIZ(iconRadius);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void LJFF() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View view = this.d;
        if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
            layoutParams2.width = getEntranceViewInitWidth();
        }
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null && (layoutParams = dmtTextView.getLayoutParams()) != null) {
            layoutParams.width = 0;
        }
        DmtTextView dmtTextView2 = this.f;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.requestLayout();
        }
        DmtTextView dmtTextView3 = this.f;
        if (dmtTextView3 != null) {
            dmtTextView3.requestLayout();
        }
    }

    public void LJII() throws Resources.NotFoundException {
        CountDownTimer countDownTimer = this.h;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        FeelGoodEntranceParams feelGoodEntranceParams = this.a;
        if (feelGoodEntranceParams != null) {
            long j = feelGoodEntranceParams.LJIIIIZZ;
            if (j > 0) {
                CountDownTimer countDownTimer2 = new CountDownTimer(j, 1000L, new C1141020fgn() { // from class: X.0h7Z
                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onFinish() throws Resources.NotFoundException {
                        this.a.LJ();
                    }
                });
                this.h = countDownTimer2;
                countDownTimer2.start();
                return;
            }
        }
        LJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196020h7V.LJ():void");
    }

    public final void setEntranceView(View view) {
        this.d = view;
    }

    public final void setParams(FeelGoodEntranceParams feelGoodEntranceParams) {
        this.a = feelGoodEntranceParams;
    }

    public final void setOpenFeelGoodCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k = callback;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFeelGoodEntranceView", "com_ss_android_ugc_aweme_discover_widget_SearchFeelGoodEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZLLL(boolean z) {
        Integer numValueOf;
        FeelGoodEntranceParams feelGoodEntranceParams = this.a;
        if (feelGoodEntranceParams != null && (numValueOf = Integer.valueOf(feelGoodEntranceParams.LJII)) != null) {
            if (numValueOf.intValue() == 0) {
                View view = this.e;
                if (view != null && view.getVisibility() == 8) {
                    return;
                }
                CountDownTimer countDownTimer = this.h;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                CountDownTimer countDownTimer2 = this.g;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                View view2 = this.e;
                if (view2 != null) {
                    if (z) {
                        view2.animate().cancel();
                        view2.setVisibility(8);
                        return;
                    } else {
                        view2.animate().cancel();
                        view2.animate().alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0h7W
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                View view3 = this.a.e;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                            }
                        }).start();
                        return;
                    }
                }
                return;
            }
            if (numValueOf.intValue() == 1) {
                DmtTextView dmtTextView = this.f;
                if (dmtTextView != null && dmtTextView.getVisibility() == 8) {
                    return;
                }
                CountDownTimer countDownTimer3 = this.h;
                if (countDownTimer3 != null) {
                    countDownTimer3.cancel();
                }
                CountDownTimer countDownTimer4 = this.g;
                if (countDownTimer4 != null) {
                    countDownTimer4.cancel();
                }
                final DmtTextView dmtTextView2 = this.f;
                if (dmtTextView2 != null) {
                    if (z) {
                        AnimatorSet animatorSet = this.j;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        LJFF();
                        return;
                    }
                    AnimatorSet animatorSet2 = this.j;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                    }
                    TimonTransmit.android_view_View_post(dmtTextView2, new Runnable() { // from class: X.0h7a
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int width = dmtTextView2.getWidth();
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(this.f, "alpha", 1.0f, 0.0f).setDuration(400L);
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            duration.setStartDelay(100L);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            C1196020h7V c1196020h7V = this;
                            valueAnimatorOfFloat.setDuration(500L);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS23S0201000_26(width, valueAnimatorOfFloat, c1196020h7V, 1));
                            animatorSet3.playTogether(duration, valueAnimatorOfFloat);
                            final C1196020h7V c1196020h7V2 = this;
                            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0h7b
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationCancel(animation);
                                    c1196020h7V2.LJFF();
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    c1196020h7V2.LJFF();
                                }
                            });
                            animatorSet3.start();
                            this.getClass();
                        }
                    });
                }
            }
        }
    }

    public void LJI(float f, View view) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(view, "view");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        FeelGoodEntranceParams feelGoodEntranceParams = this.a;
        Integer num3 = null;
        if (feelGoodEntranceParams != null) {
            num = feelGoodEntranceParams.LJIILJJIL;
        } else {
            num = null;
        }
        if (num != null) {
            int iLIZ = (int) C938603ev.LIZ(1);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FeelGoodEntranceParams feelGoodEntranceParams2 = this.a;
            if (feelGoodEntranceParams2 != null) {
                num2 = feelGoodEntranceParams2.LJIILJJIL;
            } else {
                num2 = null;
            }
            Intrinsics.checkNotNull(num2);
            gradientDrawable.setStroke(iLIZ, C1184560gp1.LIZIZ(context, R.color.__res_0x7f06002e, num2.intValue(), false));
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            FeelGoodEntranceParams feelGoodEntranceParams3 = this.a;
            if (feelGoodEntranceParams3 != null) {
                num3 = feelGoodEntranceParams3.LJIILJJIL;
            }
            Intrinsics.checkNotNull(num3);
            gradientDrawable.setColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f061823, num3.intValue(), false));
        } else {
            gradientDrawable.setStroke((int) C938603ev.LIZ(1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06002e));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061823));
        }
        int i = (int) (2 * f);
        gradientDrawable.setSize(i, i);
        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, f, f, f, f});
        view.setBackground(gradientDrawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1196020h7V(com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams r14, android.content.Context r15, android.util.AttributeSet r16, int r17, androidx.lifecycle.LifecycleOwner r18, int r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196020h7V.<init>(com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams, android.content.Context, android.util.AttributeSet, int, androidx.lifecycle.LifecycleOwner, int):void");
    }
}
