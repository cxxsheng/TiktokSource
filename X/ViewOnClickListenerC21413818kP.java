package X;

import Y.ARunnableS175S0200000_44;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.18kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnClickListenerC21413818kP extends RelativeLayout implements View.OnClickListener {
    public C289460BGb a;
    public InterfaceC21414018kR b;
    public C21414318kU c;
    public final Map<Integer, View> d = new LinkedHashMap();

    public final View LIZ(int i) {
        Map<Integer, View> map = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = map.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return null;
            }
            map.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final InterfaceC21414018kR getFeedbackViewCallback() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC21414018kR interfaceC21414018kR = this.b;
        if (interfaceC21414018kR != null) {
            interfaceC21414018kR.LIZIZ(0);
        }
    }

    public final void setData(List<C289450BGa> list) {
        TimonTransmit.android_view_View_post(this, new ARunnableS175S0200000_44(list, this, 38));
    }

    public final void setDislikeData(List<C21423118lu> list) {
        TimonTransmit.android_view_View_post(this, new ARunnableS175S0200000_44(list, this, 39));
    }

    public static final void setReportViewVisible$lambda$0(ViewOnClickListenerC21413818kP this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View viewLIZ = this$0.LIZ(R.id._25__res_0x7f0abd1f);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(0);
        }
        View viewLIZ2 = this$0.LIZ(R.id.j82);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21413818kP.class.getName());
            LIZIZ(this, view);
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
                CatcherTrace.reportThrowable(e, "c.b.a.ad.reward.fee2.FeedbackView", "com_bytedance_android_ad_reward_feedback_FeedbackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFeedbackViewCallback(InterfaceC21414018kR feedbackViewCallback) {
        Intrinsics.checkNotNullParameter(feedbackViewCallback, "feedbackViewCallback");
        this.b = feedbackViewCallback;
        this.c = new C21414318kU(getContext(), this.b);
        ((GridView) LIZ(R.id.j8q)).setAdapter((ListAdapter) this.c);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.18kQ] */
    public ViewOnClickListenerC21413818kP(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d20c5, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1x6_res_0x7f0ab58d), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._18p_res_0x7f0ab734), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._2h1_res_0x7f0ab94c), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._151_res_0x7f0ab6c8), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._3lf_res_0x7f0ac02a), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._0db_res_0x7f0aabea), this);
        this.a = new C289460BGb(getContext(), new InterfaceC289480BGd() { // from class: X.18kQ
            @Override // X.InterfaceC289480BGd
            public final void LJIILL(int i, String reportTypeName) {
                Intrinsics.checkNotNullParameter(reportTypeName, "reportTypeName");
                InterfaceC21414018kR interfaceC21414018kR = this.LIZ.b;
                if (interfaceC21414018kR != null) {
                    interfaceC21414018kR.LIZ(i, reportTypeName, null);
                }
            }
        });
        ((GridView) LIZ(R.id.j82)).setAdapter((ListAdapter) this.a);
    }

    public static final void setWebReportStyle$lambda$1(ViewOnClickListenerC21413818kP this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View viewLIZ = this$0.LIZ(R.id._3lf_res_0x7f0ac02a);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(0);
        }
        View viewLIZ2 = this$0.LIZ(R.id._151_res_0x7f0ab6c8);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(0);
        }
        View viewLIZ3 = this$0.LIZ(R.id._1x6_res_0x7f0ab58d);
        if (viewLIZ3 != null) {
            viewLIZ3.setVisibility(8);
        }
        View viewLIZ4 = this$0.LIZ(R.id._18p_res_0x7f0ab734);
        if (viewLIZ4 != null) {
            viewLIZ4.setVisibility(8);
        }
        View viewLIZ5 = this$0.LIZ(R.id._2h1_res_0x7f0ab94c);
        if (viewLIZ5 != null) {
            viewLIZ5.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.ViewOnClickListenerC21413818kP r5, android.view.View r6) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC21413818kP.LIZIZ(X.18kP, android.view.View):void");
    }
}
