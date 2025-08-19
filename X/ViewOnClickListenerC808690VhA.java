package X;

import Y.AObjectS499S0100000_19;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0VhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class ViewOnClickListenerC808690VhA implements View.OnClickListener {
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ VcdTopFlowView b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC808690VhA.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC808690VhA(VcdTopFlowView vcdTopFlowView, AObjectS499S0100000_19 aObjectS499S0100000_19) {
        this.b = vcdTopFlowView;
        this.a = aObjectS499S0100000_19;
    }

    public static void LIZ(final ViewOnClickListenerC808690VhA viewOnClickListenerC808690VhA, View view) {
        String simpleName;
        viewOnClickListenerC808690VhA.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vcd_relation_acquire_bar_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView", "com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView$2", "com_ss_android_ugc_aweme_feed_ui_VcdTopFlowView$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        Context context = viewOnClickListenerC808690VhA.b.getContext();
        InterfaceC808540Vgv interfaceC808540Vgv = new InterfaceC808540Vgv() { // from class: X.0VhB
            @Override // X.InterfaceC808540Vgv
            public final void onSuccess() {
                DmtToast.makePositiveToast(this.LIZ.b.getContext(), R.string.__res_0x7f11b64f).show();
                this.LIZ.b.setVisibility(8);
                this.LIZ.b.getClass();
                Function0 function0 = this.LIZ.a;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.InterfaceC808540Vgv
            public final void onFailed(int i, String str) {
                C808710VhC.LIZ(this.LIZ.b.getContext(), Integer.valueOf(i));
            }
        };
        C808510Vgs c808510Vgs = C808510Vgs.LIZ;
        C808510Vgs.LIZJ.LIZLLL(context, interfaceC808540Vgv);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC808690VhA.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.VcdTopFlowView$2", "com_ss_android_ugc_aweme_feed_ui_VcdTopFlowView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
