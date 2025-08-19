package Y;

import X.C0B3X;
import X.C0BG7;
import X.C0XNL;
import X.C12ZT;
import X.C1597880rZf;
import X.C2594609zR;
import X.C289910BHu;
import X.C603250Nea;
import X.C603390Neo;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.TabKitPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS3S1200000_6 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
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
        }
    }

    public static final void onClick$0(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S1200000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1200000_6.class.getName());
            LIZ$0(aCListenerS3S1200000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S1200000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1200000_6.class.getName());
            LIZ$1(aCListenerS3S1200000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS3S1200000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1200000_6.class.getName());
            LIZ$2(aCListenerS3S1200000_6, view);
        }
    }

    public static final void onClick$3(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS3S1200000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1200000_6.class.getName());
            LIZ$3(aCListenerS3S1200000_6, view);
        }
    }

    public static final void onClick$4(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS3S1200000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1200000_6.class.getName());
            LIZ$4(aCListenerS3S1200000_6, view);
        }
    }

    public static final void onClick$5(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS3S1200000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1200000_6.class.getName());
            LIZ$5(aCListenerS3S1200000_6, view);
        }
    }

    public static final void onClick$6(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS3S1200000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1200000_6.class.getName());
            LIZ$6(aCListenerS3S1200000_6, view);
        }
    }

    public static void LIZ$0(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        String simpleName;
        C0B3X linkPanelTransitService;
        Context context = ((AudioTalkSettingFragment) aCListenerS3S1200000_6.l1).getContext();
        DataCenter dataCenter = ((AudioTalkSettingFragment) aCListenerS3S1200000_6.l1).l;
        String str = aCListenerS3S1200000_6.s0;
        ILinkmicInteractItem iLinkmicInteractItem = (ILinkmicInteractItem) aCListenerS3S1200000_6.l2;
        if (context != null && dataCenter != null && (linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService()) != null) {
            ((LinkPanelTransitService) linkPanelTransitService).LIZIZ(context, dataCenter, str, iLinkmicInteractItem);
        }
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS3S1200000_6.l1;
        ILinkmicInteractItem iLinkmicInteractItem2 = (ILinkmicInteractItem) aCListenerS3S1200000_6.l2;
        audioTalkSettingFragment.getClass();
        if (iLinkmicInteractItem2.getType() == 5) {
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LJ;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1200000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.AudioTalkSettingFragment$updateForemostPlayMethodPanel$5$2", "com_bytedance_android_live_liveinteract_linkpanel_fragment_AudioTalkSettingFragment$updateForemostPlayMethodPanel$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        String simpleName;
        C0B3X linkPanelTransitService;
        Context context = ((AudioTalkSettingFragment) aCListenerS3S1200000_6.l1).getContext();
        DataCenter dataCenter = ((AudioTalkSettingFragment) aCListenerS3S1200000_6.l1).l;
        String str = aCListenerS3S1200000_6.s0;
        ILinkmicInteractItem iLinkmicInteractItem = (ILinkmicInteractItem) aCListenerS3S1200000_6.l2;
        if (context != null && dataCenter != null && (linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService()) != null) {
            ((LinkPanelTransitService) linkPanelTransitService).LIZIZ(context, dataCenter, str, iLinkmicInteractItem);
        }
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS3S1200000_6.l1;
        ILinkmicInteractItem iLinkmicInteractItem2 = (ILinkmicInteractItem) aCListenerS3S1200000_6.l2;
        audioTalkSettingFragment.getClass();
        if (iLinkmicInteractItem2.getType() == 5) {
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LJ;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1200000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.AudioTalkSettingFragment$updateForemostPlayMethodPanel$6$2", "com_bytedance_android_live_liveinteract_linkpanel_fragment_AudioTalkSettingFragment$updateForemostPlayMethodPanel$6$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        String simpleName;
        C0B3X linkPanelTransitService;
        Context context = ((VideoTalkSettingFragment) aCListenerS3S1200000_6.l1).getContext();
        DataCenter dataCenter = ((VideoTalkSettingFragment) aCListenerS3S1200000_6.l1).n;
        String str = aCListenerS3S1200000_6.s0;
        ILinkmicInteractItem iLinkmicInteractItem = (ILinkmicInteractItem) aCListenerS3S1200000_6.l2;
        if (context != null && dataCenter != null && (linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService()) != null) {
            ((LinkPanelTransitService) linkPanelTransitService).LJIIJ(context, dataCenter, str, iLinkmicInteractItem, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1200000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.VideoTalkSettingFragment$updateForemostPlayMethodPanel$1$2", "com_bytedance_android_live_liveinteract_linkpanel_fragment_VideoTalkSettingFragment$updateForemostPlayMethodPanel$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        String simpleName;
        C0B3X linkPanelTransitService;
        Context context = ((VideoTalkSettingFragment) aCListenerS3S1200000_6.l1).getContext();
        DataCenter dataCenter = ((VideoTalkSettingFragment) aCListenerS3S1200000_6.l1).n;
        String str = aCListenerS3S1200000_6.s0;
        ILinkmicInteractItem iLinkmicInteractItem = (ILinkmicInteractItem) aCListenerS3S1200000_6.l2;
        if (context != null && dataCenter != null && (linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService()) != null) {
            Intrinsics.checkNotNull(iLinkmicInteractItem, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem");
            ((LinkPanelTransitService) linkPanelTransitService).LJIIJ(context, dataCenter, str, iLinkmicInteractItem, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1200000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.VideoTalkSettingFragment$updateForemostPlayMethodPanel$2$2", "com_bytedance_android_live_liveinteract_linkpanel_fragment_VideoTalkSettingFragment$updateForemostPlayMethodPanel$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        String simpleName;
        aCListenerS3S1200000_6.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle schema ");
        sb.append(aCListenerS3S1200000_6.s0);
        ALogger.i("CommonTrayView", StringBuilderCache.release(sb));
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(((C1597880rZf) aCListenerS3S1200000_6.l1).getContext(), aCListenerS3S1200000_6.s0);
        }
        ITrayEffectMessage msg = (ITrayEffectMessage) aCListenerS3S1200000_6.l2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2594609zR.LIZ("livesdk_common_tray_click", msg);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS3S1200000_6.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.com.CommonTrayView$bind$1", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_common_CommonTrayView$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) {
        ArrayList<C0BG7> arrayList;
        C603250Nea c603250NeaLLJLILLLLZIIL = ((TabKitPresenter) aCListenerS3S1200000_6.l1).LLJLILLLLZIIL();
        if (c603250NeaLLJLILLLLZIIL != null && (arrayList = c603250NeaLLJLILLLLZIIL.K) != null) {
            C603390Neo c603390Neo = (C603390Neo) aCListenerS3S1200000_6.l2;
            Iterator<C0BG7> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LJLLL(c603390Neo);
            }
        }
        ECRouterService.INSTANCE.openSchema(view.getContext(), aCListenerS3S1200000_6.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS3S1200000_6.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.TabKitPresenter$initBottomTabBar$1$2", "com_bytedance_android_shopping_store_tabkit_TabKitPresenter$initBottomTabBar$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS3S1200000_6 aCListenerS3S1200000_6, View view) throws Throwable {
        String simpleName;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!((AwemeAuthFragment) aCListenerS3S1200000_6.l1).isSwitchingAccount()) {
            ((AwemeAuthFragment) aCListenerS3S1200000_6.l1).deleteCustomUser(aCListenerS3S1200000_6.s0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C12ZT) aCListenerS3S1200000_6.l2, R.id._32x_res_0x7f0ac2ea);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
                LinearLayout authPageUsers = ((AwemeAuthFragment) aCListenerS3S1200000_6.l1).getAuthPageUsers();
                Intrinsics.checkNotNullExpressionValue(authPageUsers, "access$getAuthPageUsers(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(authPageUsers, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id._32x_res_0x7f0ac2ea)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(((AwemeAuthFragment) aCListenerS3S1200000_6.l1).getAuthCustomUsersLayout(), (C12ZT) aCListenerS3S1200000_6.l2);
            if (((AwemeAuthFragment) aCListenerS3S1200000_6.l1).getCreateUserLayout().getVisibility() == 8) {
                ((AwemeAuthFragment) aCListenerS3S1200000_6.l1).getCreateUserLayout().setVisibility(0);
                DmtTextView authUserCountLimitDesc = ((AwemeAuthFragment) aCListenerS3S1200000_6.l1).getAuthUserCountLimitDesc();
                if (authUserCountLimitDesc != null) {
                    authUserCountLimitDesc.setVisibility(8);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1200000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AwemeAuthFragment$addCustomUser$1$1$1", "com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment$addCustomUser$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S1200000_6(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
