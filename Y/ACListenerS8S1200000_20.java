package Y;

import X.C0XNL;
import X.C1542660q8b;
import X.C19607911go;
import X.C826990WPm;
import X.C827010WPo;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.gamecp.business.GameAnnouncement;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.component.announcement.GameAnnouncementWidget;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.platform.IHostAction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ACListenerS8S1200000_20 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS8S1200000_20 aCListenerS8S1200000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S1200000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1200000_20.class.getName());
            LIZ$0(aCListenerS8S1200000_20, view);
        }
    }

    public static final void onClick$1(ACListenerS8S1200000_20 aCListenerS8S1200000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S1200000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1200000_20.class.getName());
            LIZ$1(aCListenerS8S1200000_20, view);
        }
    }

    public static final void onClick$2(ACListenerS8S1200000_20 aCListenerS8S1200000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS8S1200000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1200000_20.class.getName());
            LIZ$2(aCListenerS8S1200000_20, view);
        }
    }

    public static void LIZ$0(ACListenerS8S1200000_20 aCListenerS8S1200000_20, View view) {
        ((IContainer) aCListenerS8S1200000_20.l1).goBack();
        String simpleName = null;
        if (((C1542660q8b) aCListenerS8S1200000_20.l2).LIZ) {
            MonitorCenter.LIZJ.onEvent(aCListenerS8S1200000_20.s0, MapsKt__MapsKt.mapOf(TuplesKt.to("event_source", "event_source_title_bar"), TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("button_name", "back")), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1200000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.ui.AnnieXTitleBar$createBackButton$1$1", "com_bytedance_android_anniex_container_ui_AnnieXTitleBar$createBackButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS8S1200000_20 aCListenerS8S1200000_20, View view) {
        ((IContainer) aCListenerS8S1200000_20.l1).close();
        String simpleName = null;
        if (((C1542660q8b) aCListenerS8S1200000_20.l2).LIZ) {
            MonitorCenter.LIZJ.onEvent(aCListenerS8S1200000_20.s0, MapsKt__MapsKt.mapOf(TuplesKt.to("event_source", "event_source_title_bar"), TuplesKt.to("event_type", "event_type_click"), TuplesKt.to("button_name", "close")), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1200000_20.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.ui.AnnieXTitleBar$createCloseButton$1$1", "com_bytedance_android_anniex_container_ui_AnnieXTitleBar$createCloseButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS8S1200000_20 aCListenerS8S1200000_20, View view) {
        aCListenerS8S1200000_20.getClass();
        IHostAction hostAction = HostProxy.getHostService().getHostAction();
        Context context = view.getContext();
        GameAnnouncementWidget gameAnnouncementWidget = (GameAnnouncementWidget) aCListenerS8S1200000_20.l1;
        C826990WPm c826990WPm = (C826990WPm) aCListenerS8S1200000_20.l2;
        gameAnnouncementWidget.getClass();
        C827010WPo c827010WPo = GameAnnouncement.GameAnnouncementType.Companion;
        Integer numLIZLLL = c826990WPm.LIZLLL();
        c827010WPo.getClass();
        String string = "";
        if (C827010WPo.LIZ(numLIZLLL) == GameAnnouncement.GameAnnouncementType.VIDEO) {
            String strLIZIZ = c826990WPm.LIZIZ();
            if (strLIZIZ != null) {
                string = strLIZIZ;
            }
            string = C19607911go.LIZ(null, string, "promote_detail_announcement", "announcement").toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            String strLIZIZ2 = c826990WPm.LIZIZ();
            if (strLIZIZ2 != null) {
                string = strLIZIZ2;
            }
        }
        hostAction.handleSchema(context, string, new Bundle());
        String type = aCListenerS8S1200000_20.s0;
        Intrinsics.checkNotNullParameter(type, "type");
        GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_detail_announce_banner_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("media_type", type)), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS8S1200000_20.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.ann3.GameAnnouncementWidget$handleJumpWayBySchema$1", "com_bytedance_android_gamecp_business_gamedetail_component_announcement_GameAnnouncementWidget$handleJumpWayBySchema$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS8S1200000_20(GameAnnouncementWidget gameAnnouncementWidget, C826990WPm c826990WPm, int i) {
        this.$t = i;
        this.l1 = gameAnnouncementWidget;
        this.l2 = c826990WPm;
        this.s0 = "link";
    }

    public ACListenerS8S1200000_20(IContainer iContainer, C1542660q8b c1542660q8b, String str, int i) {
        this.$t = i;
        this.l1 = iContainer;
        this.l2 = c1542660q8b;
        this.s0 = str;
    }
}
