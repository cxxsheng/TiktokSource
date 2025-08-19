package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207371BKq extends FrameLayout {
    public final Lazy a;
    public final Lazy b;

    private final View getErrorView() {
        return (View) this.b.getValue();
    }

    private final DoubleColorBallAnimationView getLoadingView() {
        return (DoubleColorBallAnimationView) this.a.getValue();
    }

    public final void LIZ() {
        DoubleColorBallAnimationView loadingView;
        DoubleColorBallAnimationView loadingView2 = getLoadingView();
        if (loadingView2 != null && loadingView2.isAnimating() && (loadingView = getLoadingView()) != null) {
            loadingView.stopAnimate();
        }
        ViewUtils.LJIILJJIL(false, this, getLoadingView(), getErrorView());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2207371BKq(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d161f, this, true);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 57));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 9));
    }

    public final void LIZJ(HunterContext hunterContext) {
        C1EH0 c1eh0;
        LIZ();
        if (hunterContext == null) {
            return;
        }
        HunterConfig hunterConfig = hunterContext.LIZLLL;
        if (hunterConfig == null || (c1eh0 = hunterConfig.LIZIZ) == null || !Intrinsics.areEqual(c1eh0.LIZLLL, Boolean.FALSE)) {
            ViewUtils.LJIILIIL(this, 0);
            ViewUtils.LJIILIIL(getLoadingView(), 0);
            DoubleColorBallAnimationView loadingView = getLoadingView();
            if (loadingView != null) {
                loadingView.startAnimate();
            }
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.v.HunterStatusView", "com_bytedance_ies_ugc_aweme_hunter_view_HunterStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(HunterContext hunterContext, Function0<Unit> onRefresh) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1EH0 c1eh0;
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        LIZ();
        if (hunterContext == null) {
            return;
        }
        HunterConfig hunterConfig = hunterContext.LIZLLL;
        if (hunterConfig == null || (c1eh0 = hunterConfig.LIZIZ) == null || !Intrinsics.areEqual(c1eh0.LJ, Boolean.FALSE)) {
            ViewUtils.LJIILIIL(this, 0);
            ViewUtils.LJIILIIL(getErrorView(), 0);
            View errorView = getErrorView();
            if (errorView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(errorView, R.id.ci6)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(onRefresh, 1113));
            }
        }
    }
}
