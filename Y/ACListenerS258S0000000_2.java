package Y;

import X.AbstractC1587930rJc;
import X.C0C58;
import X.C0XNL;
import X.C1154750g2w;
import X.C16027069e;
import X.C1G7A;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C307650Buy;
import X.C911390ZiQ;
import X.InterfaceC307050Bu0;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.util.MusicUsageUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACListenerS258S0000000_2 implements View.OnClickListener {
    public final int $t;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
        }
    }

    public ACListenerS258S0000000_2(int i) {
        this.$t = i;
    }

    public static final void onClick$10(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) throws Resources.NotFoundException {
        MusicUsageUtil.LIZ(view.getContext(), "toast");
    }

    public static final void onClick$0(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$0(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$1(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$10(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$11(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$12(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$2(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$3(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$4(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$5(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$6(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$7(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$8(aCListenerS258S0000000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS258S0000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS258S0000000_2.class.getName());
            LIZ$9(aCListenerS258S0000000_2, view);
        }
    }

    public static void LIZ$1(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            iHostGameCP.checkInstallFailPushTips();
        }
        C911390ZiQ.LIZ("LAI-GamePushManager", "request game start to predict");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.BasicConfigView$2", "com_bytedance_android_live_ai_impl_devtools_BasicConfigView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tex.InfiniEditTextPanelBottomAreaScene$initView$2", "com_ss_android_ugc_aweme_tools_infini_text_InfiniEditTextPanelBottomAreaScene$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        aCListenerS258S0000000_2.getClass();
        if (view.getTag() instanceof AbstractC1587930rJc) {
            AbstractC1587930rJc abstractC1587930rJc = (AbstractC1587930rJc) view.getTag();
            view.getContext();
            abstractC1587930rJc.LJJIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS258S0000000_2.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ada.MessageListAdapter$1", "com_bytedance_android_livesdk_interactivity_publicscreen_adapter_MessageListAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        C1154750g2w.LIZ("#AAA345#");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$16", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$16_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        C0C58.LJIIL().LJJIFFI = "live_on_show";
        InterfaceC307050Bu0.T3.getClass();
        if (C307650Buy.LIZ() != null) {
            C307650Buy.LIZ().LLLLZI(2, 101, "video_apply_container_click", LinkApplyType.NORMAL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.InteractAudienceVideoWindowManager$3", "com_bytedance_android_live_liveinteract_interact_audience_InteractAudienceVideoWindowManager$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        aCListenerS258S0000000_2.getClass();
        view.setVisibility(8);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS258S0000000_2.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.LiveRoomCouponListFragment$16$1", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment$16$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        C1G7A.LIZ().LJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.reparo.ReparoInfoActivity$1", "com_bytedance_reparo_ReparoInfoActivity$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.v.MiniAppContainerView$11", "com_minigame_merge_miniapp_view_MiniAppContainerView$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LongPressLayout$1", "com_ss_android_ugc_aweme_feed_ui_LongPressLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.backCard.LivePreviewRoomBackCardWidget$updateDimCoverVisibility$1", "com_ss_android_ugc_aweme_feed_widget_backCard_LivePreviewRoomBackCardWidget$updateDimCoverVisibility$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        DebugHelper.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.debugBall.DebugPanelManager$initView$10$onSuccess$1", "com_ss_android_ugc_aweme_hamlet_impl_debugBall_DebugPanelManager$initView$10$onSuccess$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        aCListenerS258S0000000_2.getClass();
        Context context = view.getContext();
        String stringValue = SettingsManager.getInstance().getStringValue("aweme_setting_bind_url_setting", "http://www.cac.gov.cn/2017-08/25/c_1121541842.htm");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (!TextUtils.isEmpty(stringValue)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview/");
            smartRouteBuildRoute.withParam("url", stringValue);
            smartRouteBuildRoute.withParam("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060005));
            smartRouteBuildRoute.withParam("hide_status_bar", true);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS258S0000000_2.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.bin2.leg.BindUtils$3", "com_ss_android_ugc_aweme_account_business_bindmobile_legacy_BindUtils$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS258S0000000_2 aCListenerS258S0000000_2, View view) {
        String simpleName;
        aCListenerS258S0000000_2.getClass();
        RxBus.LIZJ().LIZ(new LiveEvent(6));
        HashMap map = new HashMap();
        map.put("leave_type", "click");
        C16027069e.LIZLLL(map);
        C2359291HGy.LIZLLL().sendLog("live_leave", map, C274780Aj3.class, Room.class);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS258S0000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarDouyinCloseBehavior$1", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarDouyinCloseBehavior$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS258S0000000_2(FragmentActivity fragmentActivity, String str, int i) {
        this.$t = i;
    }
}
