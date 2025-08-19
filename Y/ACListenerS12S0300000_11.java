package Y;

import X.ActivityC489520J1n;
import X.C0J0F;
import X.C0J0J;
import X.C0J0O;
import X.C0J0X;
import X.C0J9U;
import X.C0JVG;
import X.C0XNL;
import X.C473260IaP;
import X.C482310Ip0;
import X.C483600Ir5;
import X.C489220J0j;
import X.C489240J0l;
import X.C489270J0o;
import X.C496360JRv;
import X.InterfaceC489530J1o;
import Y.ACListenerS12S0300000_11;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.view.View;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.media.chooser.view.ChooseMediaMenuDialog;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.about.AboutActivity;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.minigame.merge.miniapp.permission.PermissionSettingActivity;
import com.minigame.merge.miniapp.settings.ProjectSettingsActivity;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ACListenerS12S0300000_11 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
        }
    }

    public static final void onClick$0(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$0(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$1(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$1(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$2(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$2(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$3(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$3(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$4(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$4(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$5(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$5(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$6(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$6(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$7(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$7(aCListenerS12S0300000_11, view);
        }
    }

    public static final void onClick$8(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS12S0300000_11, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0300000_11.class.getName());
            LIZ$8(aCListenerS12S0300000_11, view);
        }
    }

    public static void LIZ$0(final ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        String simpleName;
        ((ChooseMediaMenuDialog) aCListenerS12S0300000_11.l2).requestSystemPermission((LinkedHashSet<String>) aCListenerS12S0300000_11.l0, new C0JVG() { // from class: X.0JVC
            @Override // X.C0JVG
            public final void onGranted() {
                BdpMediaService bdpMediaService = (BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class);
                ACListenerS12S0300000_11 aCListenerS12S0300000_112 = this.LIZ;
                bdpMediaService.startMediaPickActivity(((ChooseMediaMenuDialog) aCListenerS12S0300000_112.l2).mActivity, ((BdpAlbumConfig.Builder) aCListenerS12S0300000_112.l1).build(), ((ChooseMediaMenuDialog) this.LIZ.l2).mCallback);
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.v.ChooseMediaMenuDialog$4", "com_bytedance_bdp_appbase_media_chooser_view_ChooseMediaMenuDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        String simpleName;
        C483600Ir5.LIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_about_btn_click");
        C482310Ip0.LJJIIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_more_selected_btn_click", MenuItemEventType.ABOUT.getTypeName(), ((C0J0O) aCListenerS12S0300000_11.l2).isReady);
        ((C0J0O) aCListenerS12S0300000_11.l2).dismissMenuDialog();
        Intent intent = new Intent((Activity) aCListenerS12S0300000_11.l1, (Class<?>) AboutActivity.class);
        intent.putExtra("key_unique_id", ((BdpAppContext) aCListenerS12S0300000_11.l0).getUniqueId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aCListenerS12S0300000_11.l1, intent);
        ((Activity) aCListenerS12S0300000_11.l1).overridePendingTransition(C496360JRv.LJIIIZ(), R.anim.minigame_microapp_i_stay_out);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.AboutMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_AboutMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(final ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        String typeName;
        String simpleName;
        aCListenerS12S0300000_11.getClass();
        C0J9U.LJFF(new Runnable() { // from class: X.0J0q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((FavoriteUtils) ((C489270J0o) this.a.l2).getAppContext().getService(FavoriteUtils.class)).onClickFavoriteAction((Activity) this.a.l0, true);
            }
        }, ThreadPools.longIO(), true);
        BdpAppContext bdpAppContext = (BdpAppContext) aCListenerS12S0300000_11.l1;
        if (((FavoriteUtils) ((C489270J0o) aCListenerS12S0300000_11.l2).getAppContext().getService(FavoriteUtils.class)).isCollected()) {
            typeName = MenuItemEventType.COLLECT_CANCEL.getTypeName();
        } else {
            typeName = MenuItemEventType.COLLECT.getTypeName();
        }
        C482310Ip0.LJJIIZ(bdpAppContext, "mp_more_selected_btn_click", typeName, ((C489270J0o) aCListenerS12S0300000_11.l2).isReady);
        ((C489270J0o) aCListenerS12S0300000_11.l2).dismissMenuDialog();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.FavoriteMiniAppMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_FavoriteMiniAppMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS12S0300000_11 r11, android.view.View r12) {
        /*
            java.lang.Object r0 = r11.l2
            X.0J0e r0 = (X.C489170J0e) r0
            r0.dismissMenuDialog()
            java.lang.Object r3 = r11.l0
            com.bytedance.bdp.appbase.context.BdpAppContext r3 = (com.bytedance.bdp.appbase.context.BdpAppContext) r3
            com.minigame.merge.miniapp.titlemenu.MenuItemEventType r0 = com.minigame.merge.miniapp.titlemenu.MenuItemEventType.FEEDBACK
            java.lang.String r2 = r0.getTypeName()
            java.lang.Object r0 = r11.l2
            X.0J0e r0 = (X.C489170J0e) r0
            boolean r1 = r0.isReady
            java.lang.String r0 = "mp_more_selected_btn_click"
            X.C482310Ip0.LJJIIZ(r3, r0, r2, r1)
            java.lang.Object r2 = r11.l0
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = (com.bytedance.bdp.appbase.context.BdpAppContext) r2
            X.0IaP r1 = new X.0IaP
            java.lang.String r0 = "mp_feedback_click"
            r4 = 0
            r1.<init>(r0, r2, r4, r4)
            r1.LIZ()
            java.lang.Object r0 = r11.l2
            X.0J0e r0 = (X.C489170J0e) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            com.bytedance.bdp.appbase.core.IAppInfo r2 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService> r0 = com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r1 = r1.getService(r0)
            com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService r1 = (com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService) r1
            if (r1 == 0) goto L69
            com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo r5 = new com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo
            java.lang.String r6 = r2.getAppId()
            int r7 = r2.getType()
            java.lang.String r8 = r2.getAppName()
            java.lang.String r9 = r2.getVersion()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo$VersionType r10 = r2.getVersionType()
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.Object r0 = r11.l1
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r1.feedbackIntercept(r0, r5)
            if (r0 == 0) goto L69
            goto L8f
        L69:
            java.lang.Object r1 = r11.l1
            android.app.Activity r1 = (android.app.Activity) r1
            java.lang.Object r0 = r11.l2
            X.0J0e r0 = (X.C489170J0e) r0
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r0.getAppContext()
            android.content.Intent r1 = X.C0JED.LIZ(r1, r0)
            java.lang.Object r0 = r11.l1
            android.app.Activity r0 = (android.app.Activity) r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r0, r1)
            java.lang.Object r1 = r11.l0
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = (com.bytedance.bdp.appbase.context.BdpAppContext) r1
            java.lang.Class<com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper> r0 = com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper r0 = (com.minigame.merge.miniapp.feedback.msg.FeedBackRedDotTipsHelper) r0
            r0.feedbackItemRedDotViewClick()
        L8f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ldb
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ldb
            if (r0 == 0) goto Le7
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ldb
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ldb
            if (r0 == 0) goto Le7
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ldb
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ldb
            r2.<init>()     // Catch: java.lang.Exception -> Ldb
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ldb
            r2.append(r0)     // Catch: java.lang.Exception -> Ldb
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ldb
            java.lang.String r0 = r11.toString()     // Catch: java.lang.Exception -> Ldb
            r2.append(r0)     // Catch: java.lang.Exception -> Ldb
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ldb
            if (r12 == 0) goto Lc8
            java.lang.Class r0 = r12.getClass()     // Catch: java.lang.Exception -> Ldb
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ldb
        Lc8:
            r2.append(r4)     // Catch: java.lang.Exception -> Ldb
            r2.append(r1)     // Catch: java.lang.Exception -> Ldb
            r2.append(r3)     // Catch: java.lang.Exception -> Ldb
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ldb
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ldb
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ldb
            return
        Ldb:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.tit2.it.FeedbackAndHelperMenuItem$1"
            java.lang.String r2 = "com_minigame_merge_miniapp_titlemenu_item_FeedbackAndHelperMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS12S0300000_11.LIZ$3(Y.ACListenerS12S0300000_11, android.view.View):void");
    }

    public static void LIZ$4(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        String simpleName;
        C483600Ir5.LIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_engineering_mode_click");
        Activity activity = (Activity) aCListenerS12S0300000_11.l1;
        Activity activity2 = (Activity) aCListenerS12S0300000_11.l1;
        String uniqueId = ((BdpAppContext) aCListenerS12S0300000_11.l0).getUniqueId();
        Intent intent = new Intent(activity2, (Class<?>) ProjectSettingsActivity.class);
        intent.putExtra("key_unique_id", uniqueId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(intent));
        ((Activity) aCListenerS12S0300000_11.l1).overridePendingTransition(C496360JRv.LJIIIZ(), R.anim.minigame_microapp_i_stay_out);
        ((C0J0J) aCListenerS12S0300000_11.l2).dismissMenuDialog();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.ProjectModeMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_ProjectModeMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        InterfaceC489530J1o interfaceC489530J1o;
        C482310Ip0.LJJIIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_more_selected_btn_click", MenuItemEventType.RESTART.getTypeName(), ((C0J0X) aCListenerS12S0300000_11.l2).isReady);
        String simpleName = null;
        new C473260IaP("mp_restart_miniapp", (BdpAppContext) aCListenerS12S0300000_11.l0, null, null).LIZ();
        ((C0J0X) aCListenerS12S0300000_11.l2).dismissMenuDialog();
        Activity activity = (Activity) aCListenerS12S0300000_11.l1;
        if ((activity instanceof ActivityC489520J1n) && (interfaceC489530J1o = ((ActivityC489520J1n) activity).c) != null) {
            interfaceC489530J1o.onStop();
        }
        ((LaunchAppService) ((BdpAppContext) aCListenerS12S0300000_11.l0).getService(LaunchAppService.class)).restartApp(false, "restart menu item");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.RestartMiniAppMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_RestartMiniAppMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(final ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        String simpleName;
        C483600Ir5.LIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_settings_btn_click");
        C482310Ip0.LJJIIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_more_selected_btn_click", MenuItemEventType.SETTING.getTypeName(), ((C489220J0j) aCListenerS12S0300000_11.l2).isReady);
        ((C489220J0j) aCListenerS12S0300000_11.l2).dismissMenuDialog();
        new BdpActivityResultRequest((Activity) aCListenerS12S0300000_11.l1).startForResult(PermissionSettingActivity.genIntent((BdpAppContext) aCListenerS12S0300000_11.l0, (Activity) aCListenerS12S0300000_11.l1), new BdpActivityResultRequest.Callback() { // from class: X.0J0n
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent) {
                if (i2 == 51 && intent != null) {
                    AuthorizeManager authorizeManager = ((AuthorizationService) ((BdpAppContext) this.LIZ.l0).getService(AuthorizationService.class)).getAuthorizeManager();
                    Map map = (Map) intent.getSerializableExtra("extra_change_permission_map");
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            authorizeManager.setGranted(((Integer) entry.getKey()).intValue(), ((Boolean) entry.getValue()).booleanValue());
                        }
                    }
                    BdpAppContext appContext = ((C489220J0j) this.LIZ.l2).getAppContext();
                    boolean zIsGranted = authorizeManager.isGranted(MiniGamePermissions.SCREEN_RECORD);
                    int i3 = C482310Ip0.LIZIZ;
                    C0J9U.LJFF(new RunnableC482490IpI(appContext, zIsGranted), ThreadPools.backGround(), true);
                    AppBrandLogger.d("SettingsMenuItem", "change permission");
                }
            }
        });
        ((Activity) aCListenerS12S0300000_11.l1).overridePendingTransition(C496360JRv.LJIIIZ(), R.anim.minigame_microapp_i_stay_out);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.SettingsMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_SettingsMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        String simpleName;
        if (((C0J0F) aCListenerS12S0300000_11.l2).a.isVConsoleSwitchOn()) {
            C483600Ir5.LIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_debug_close_click");
            ((C0J0F) aCListenerS12S0300000_11.l2).a.setVConsoleSwitchOn((Activity) aCListenerS12S0300000_11.l1, false, "click");
        } else {
            C483600Ir5.LIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_debug_open_click");
            ((C0J0F) aCListenerS12S0300000_11.l2).a.setVConsoleSwitchOn((Activity) aCListenerS12S0300000_11.l1, true, "click");
        }
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (ProcessUtil.checkProcessExist(hostApplication, hostApplication.getPackageName())) {
            ((C0J0F) aCListenerS12S0300000_11.l2).dismissMenuDialog();
            ((LaunchAppService) ((BdpAppContext) aCListenerS12S0300000_11.l0).getService(LaunchAppService.class)).restartApp(false, "v-console");
        } else {
            ProcessUtils.killCurrentMiniAppProcess();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.VConsonleMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_VConsonleMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS12S0300000_11 aCListenerS12S0300000_11, View view) {
        String simpleName;
        C482310Ip0.LJJIIZ((BdpAppContext) aCListenerS12S0300000_11.l0, "mp_more_selected_btn_click", MenuItemEventType.CAMERA.getTypeName(), ((C489240J0l) aCListenerS12S0300000_11.l1).isReady);
        ShareService shareService = (ShareService) ((BdpAppContext) aCListenerS12S0300000_11.l0).getService(ShareService.class);
        final Activity activity = (Activity) aCListenerS12S0300000_11.l2;
        final BdpAppContext bdpAppContext = (BdpAppContext) aCListenerS12S0300000_11.l0;
        shareService.getShareInfo(UGCMonitor.TYPE_VIDEO, true, new ShareService.OnGetShareInfoListener() { // from class: X.0J0r
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
            public final void onFail(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
            public final void onSuccess(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).share(activity, ShareInfoModel.parse(bdpAppContext, result), null);
            }
        });
        ((C489240J0l) aCListenerS12S0300000_11.l1).dismissMenuDialog();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0300000_11.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.men.PaiDouyinMenuItem$initView$1", "com_ss_android_ugc_aweme_minigame_merge_bdp_service_menu_PaiDouyinMenuItem$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS12S0300000_11(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
