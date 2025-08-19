package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS25S0301000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0h7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196180h7l extends C1196020h7V {

    /* renamed from: m, reason: collision with root package name */
    public final Keva f3043m;
    public View n;
    public DmtTextView o;
    public CountDownTimer p;
    public CountDownTimer q;
    public AnimatorSet r;
    public float s;

    @Override // X.C1196020h7V, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean LJIIIIZZ() {
        if (Looper.myLooper() != null && Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View entranceView = getEntranceView();
        if (entranceView != null && (layoutParams2 = entranceView.getLayoutParams()) != null) {
            layoutParams2.width = getEntranceViewInitWidth();
        }
        DmtTextView dmtTextView = this.o;
        if (dmtTextView != null && (layoutParams = dmtTextView.getLayoutParams()) != null) {
            layoutParams.width = 0;
        }
        DmtTextView dmtTextView2 = this.o;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        View entranceView2 = getEntranceView();
        if (entranceView2 != null) {
            entranceView2.requestLayout();
        }
        DmtTextView dmtTextView3 = this.o;
        if (dmtTextView3 != null) {
            dmtTextView3.requestLayout();
        }
    }

    @Override // X.C1196020h7V
    public final void LJII() throws Resources.NotFoundException {
        CountDownTimer countDownTimer = this.q;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        FeelGoodEntranceParams params = getParams();
        if (params != null) {
            long j = params.LJIIIIZZ;
            if (j > 0) {
                CountDownTimer countDownTimer2 = new CountDownTimer(j, 1000L, new C1141020fgn() { // from class: X.0h7x
                    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                    public final void onFinish() throws Resources.NotFoundException {
                        this.a.LJ();
                    }
                });
                this.q = countDownTimer2;
                countDownTimer2.start();
                return;
            }
        }
        LJ();
    }

    public final void LJIIIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("FileName", "SearchCommodityFeelGoodEntranceView"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.w.SearchCommodityFeelGoodEntranceView", "reportAnimationNotInMainThread", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
        c1285320jRXLIZ.LIZ = "ec_search_animation_not_in_main_thread";
        c1285320jRXLIZ.LIZJ = jSONObject;
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196180h7l.LJ():void");
    }

    @Override // X.C1196020h7V, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchCommodityFeelGoodEntranceView", "com_ss_android_ugc_aweme_discover_widget_SearchCommodityFeelGoodEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1196020h7V
    public final void LIZLLL(boolean z) {
        Integer numValueOf;
        FeelGoodEntranceParams params = getParams();
        Boolean boolValueOf = null;
        if (params != null && (numValueOf = Integer.valueOf(params.LJII)) != null) {
            if (numValueOf.intValue() == 0) {
                View view = this.n;
                if (view != null && view.getVisibility() == 8) {
                    return;
                }
                CountDownTimer countDownTimer = this.q;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                CountDownTimer countDownTimer2 = this.p;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                View view2 = this.n;
                if (view2 != null) {
                    if (LJIIIIZZ()) {
                        if (z) {
                            view2.animate().cancel();
                            view2.setVisibility(8);
                            return;
                        } else {
                            view2.animate().cancel();
                            view2.animate().alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0h7p
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    View view3 = this.a.n;
                                    if (view3 != null) {
                                        view3.setVisibility(8);
                                    }
                                }
                            }).start();
                            return;
                        }
                    }
                    LJIIIZ();
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 1) {
                DmtTextView dmtTextView = this.o;
                if (dmtTextView != null && dmtTextView.getVisibility() == 8) {
                    return;
                }
                CountDownTimer countDownTimer3 = this.q;
                if (countDownTimer3 != null) {
                    countDownTimer3.cancel();
                }
                CountDownTimer countDownTimer4 = this.p;
                if (countDownTimer4 != null) {
                    countDownTimer4.cancel();
                }
                DmtTextView dmtTextView2 = this.o;
                if (dmtTextView2 != null) {
                    if (LJIIIIZZ()) {
                        if (z) {
                            AnimatorSet animatorSet = this.r;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            LJFF();
                            return;
                        }
                        EcommerceService.LIZ.getClass();
                        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                        if (ecommerceServiceLIZIZ != null) {
                            boolValueOf = Boolean.valueOf(ecommerceServiceLIZIZ.LJJ());
                        }
                        AnimatorSet animatorSet2 = this.r;
                        if (animatorSet2 != null) {
                            animatorSet2.cancel();
                        }
                        int width = dmtTextView2.getWidth();
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        ObjectAnimator duration = ObjectAnimator.ofFloat(this.o, "alpha", 1.0f, 0.0f).setDuration(400L);
                        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                        duration.setStartDelay(100L);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.setDuration(500L);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS25S0301000_26(width, valueAnimatorOfFloat, boolValueOf, this, 0));
                        animatorSet3.playTogether(duration, valueAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0h7o
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationCancel(animation);
                                this.a.LJFF();
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                this.a.LJFF();
                            }
                        });
                        animatorSet3.start();
                        return;
                    }
                    LJIIIZ();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1196180h7l(FeelGoodEntranceParams feelGoodEntranceParams, Context context) throws Throwable {
        Integer numValueOf;
        super(feelGoodEntranceParams, context, null, 0, null, 16);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3043m = Keva.getRepo("keva_repo_search_feelgood_component");
        this.s = 1.0f;
        FeelGoodEntranceParams params = getParams();
        if (params != null && (numValueOf = Integer.valueOf(params.LJII)) != null) {
            if (numValueOf.intValue() == 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3221, this, false);
                addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 1893));
                this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                return;
            }
            if (numValueOf.intValue() != 1) {
                return;
            }
            this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2f8_res_0x7f0ab901);
        }
    }
}
