package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0Itd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class ViewOnClickListenerC485180Itd implements View.OnClickListener {
    public final /* synthetic */ MpTimeLineReporterService a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ BdpAppContext c;
    public final /* synthetic */ C0J0K d;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC485180Itd.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC485180Itd viewOnClickListenerC485180Itd, View view) {
        String simpleName;
        viewOnClickListenerC485180Itd.a.reportTimelineGraph(new C485200Itf(viewOnClickListenerC485180Itd));
        viewOnClickListenerC485180Itd.d.dismissMenuDialog();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC485180Itd.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.TimelineGraphMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_TimelineGraphMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ViewOnClickListenerC485180Itd(C0J0K c0j0k, MpTimeLineReporterService mpTimeLineReporterService, Activity activity, BdpAppContext bdpAppContext) {
        this.d = c0j0k;
        this.a = mpTimeLineReporterService;
        this.b = activity;
        this.c = bdpAppContext;
    }
}
