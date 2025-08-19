package Y;

import X.AbstractViewOnTouchListenerC452020HhF;
import X.C0FQE;
import X.C0HZA;
import X.C0WE2;
import X.C0XNL;
import X.C1152810fzo;
import X.C451370HgC;
import X.C451390HgE;
import X.C451470HgM;
import X.C452040HhH;
import X.C462490Hy8;
import X.C462540HyD;
import X.C628102Qi;
import X.InterfaceC1144120fln;
import X.InterfaceC452910Hig;
import X.RunnableC452520Hi3;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog;
import com.bytedance.android.push.permission.boot.component.GifPermissionDynamicActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.legacy.material.MaterialRetryGuideDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.ies.safemode.SmartProtected.fastboot.FastBootBlankActivity;
import com.bytedance.ies.safemode.SmartProtected.utils.dialog.CustomDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.view.panel.CaseInfoPanelDialog;
import com.bytedance.oscar.common.view.ui.settings.SettingsActivity;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.praisedialoglib.ui.PraiseDialogActivity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.project.ProjectActivity;
import com.bytedance.user.engagement.widget.view.MiuiSysPermissionDialog;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.larksso.LarkSSOActivity;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.im.test.TestMainActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ACListenerS47S0100000_10 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$19(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        MiuiSysPermissionDialog.m657onCreate$lambda4$lambda1((MiuiSysPermissionDialog) aCListenerS47S0100000_10.l0, view);
    }

    public static final void onClick$20(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        MiuiSysPermissionDialog.m658onCreate$lambda4$lambda2((MiuiSysPermissionDialog) aCListenerS47S0100000_10.l0, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PendingIntent.CanceledException {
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
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
        }
    }

    public static void LIZ$5(ACListenerS47S0100000_10 aCListenerS47S0100000_10) {
        int i;
        aCListenerS47S0100000_10.getClass();
        Context applicationContext = ((TestMainActivity) aCListenerS47S0100000_10.l0).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getPath());
        sb.append("/keva/repo/imsdk_");
        sb.append(C0FQE.LIZ());
        C628102Qi.LIZ(new File(StringBuilderCache.release(sb)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getPath());
        sb2.append("/keva/repo/imsdk_device_sp");
        C628102Qi.LIZ(new File(StringBuilderCache.release(sb2)));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getPath());
        sb3.append("/keva/repo/imsdk_sub_");
        sb3.append(C0FQE.LIZ());
        C628102Qi.LIZ(new File(StringBuilderCache.release(sb3)));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getPath());
        sb4.append("/keva/repo/imsdk_sub_device_sp");
        C628102Qi.LIZ(new File(StringBuilderCache.release(sb4)));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(C0FQE.LIZ());
        sb5.append("_im.db");
        applicationContext.deleteDatabase(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(C0FQE.LIZ());
        sb6.append("_im.db-mbak");
        applicationContext.deleteDatabase(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(C0FQE.LIZ());
        sb7.append("_im.db-wal");
        applicationContext.deleteDatabase(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(C0FQE.LIZ());
        sb8.append("_im.db-shm");
        applicationContext.deleteDatabase(StringBuilderCache.release(sb8));
        Context applicationContext2 = ((TestMainActivity) aCListenerS47S0100000_10.l0).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        Application application = ((TestMainActivity) aCListenerS47S0100000_10.l0).getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(applicationContext2.getPackageManager(), application.getPackageName());
        if (Build.VERSION.SDK_INT >= 31) {
            i = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
        } else {
            i = 0;
        }
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(applicationContext2, 0, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage, i);
        Object systemService = applicationContext2.getSystemService("alarm");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        ((AlarmManager) systemService).set(1, System.currentTimeMillis() + 1000, pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public static final void onClick$14(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ((GifPermissionDynamicActivity) aCListenerS47S0100000_10.l0).LIZIZ();
    }

    public static final void onClick$15(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ((GifPermissionDynamicActivity) aCListenerS47S0100000_10.l0).LIZIZ();
    }

    public static final void onClick$16(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ((GifPermissionDynamicActivity) aCListenerS47S0100000_10.l0).LIZIZ();
    }

    public static final void onClick$17(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ((InterfaceC452910Hig) aCListenerS47S0100000_10.l0).LIZLLL();
    }

    public ACListenerS47S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$0(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$1(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$1(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$10(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$10(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$11(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$11(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$12(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$12(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$13(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) throws PendingIntent.CanceledException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$13(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$18(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$14(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$2(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$2(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$3(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$3(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$4(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$4(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$5(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS47S0100000_10);
            throw null;
        }
        OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
        LIZ$5(aCListenerS47S0100000_10);
        throw null;
    }

    public static final void onClick$6(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$6(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$7(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$7(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$8(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$8(aCListenerS47S0100000_10, view);
        }
    }

    public static final void onClick$9(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS47S0100000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0100000_10.class.getName());
            LIZ$9(aCListenerS47S0100000_10, view);
        }
    }

    public static void LIZ$1(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        aCListenerS47S0100000_10.getClass();
        C0HZA.LJI("GoogleTstSysActivity", "[showCustomDialogView]on bottom agree button clicked");
        ((RunnableC452520Hi3) aCListenerS47S0100000_10.l0).c.LJII(true, "force_callback_show_success_for_user_click_app_agree");
        ((RunnableC452520Hi3) aCListenerS47S0100000_10.l0).c.LJI("user_click_app_dialog_agree", true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.GoogleTstSysActivity$4$1", "com_bytedance_android_push_permission_boot_component_GoogleTstSysActivity$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        C462540HyD.onEvent("evaluate_pop_bad", ((PraiseDialogActivity) aCListenerS47S0100000_10.l0).h);
        PraiseDialogActivity praiseDialogActivity = (PraiseDialogActivity) aCListenerS47S0100000_10.l0;
        praiseDialogActivity.i = true;
        praiseDialogActivity.finish();
        C462490Hy8.LIZLLL().getClass();
        C462490Hy8.LJFF();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.praisedialoglib.ui.PraiseDialogActivity$3", "com_bytedance_praisedialoglib_ui_PraiseDialogActivity$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        aCListenerS47S0100000_10.getClass();
        LuckyCatConfigManager.getInstance().login((ProjectActivity) aCListenerS47S0100000_10.l0, "", "project_mode", new InterfaceC1144120fln() { // from class: X.0Hnd
            @Override // X.InterfaceC1144120fln
            public final void loginFailed(int i, String str) {
            }

            @Override // X.InterfaceC1144120fln
            public final void loginSuccess() {
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$5", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        aCListenerS47S0100000_10.getClass();
        LuckyCatConfigManager.getInstance().startExcitingVideoAd((ProjectActivity) aCListenerS47S0100000_10.l0, "", "", "", 100, new JSONObject(), new C1152810fzo());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$7", "com_bytedance_ug_sdk_luckycat_impl_project_ProjectActivity$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        aCListenerS47S0100000_10.getClass();
        C0HZA.LJI("GoogleTstSysActivity", "[showCustomDialogView]on bottom reject button clicked");
        ((RunnableC452520Hi3) aCListenerS47S0100000_10.l0).c.LJII(true, "force_callback_show_success_for_user_click_app_reject");
        ((RunnableC452520Hi3) aCListenerS47S0100000_10.l0).c.LJI("user_click_app_dialog_reject", false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.GoogleTstSysActivity$4$2", "com_bytedance_android_push_permission_boot_component_GoogleTstSysActivity$4$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        ((com.tencent.connect.auth.a) aCListenerS47S0100000_10.l0).dismiss();
        if (!((com.tencent.connect.auth.a) aCListenerS47S0100000_10.l0).f14193m && ((com.tencent.connect.auth.a) aCListenerS47S0100000_10.l0).b != null) {
            ((com.tencent.connect.auth.a) aCListenerS47S0100000_10.l0).b.onCancel();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$9(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        C462540HyD.onEvent("evaluate_pop_good", ((PraiseDialogActivity) aCListenerS47S0100000_10.l0).h);
        PraiseDialogActivity praiseDialogActivity = (PraiseDialogActivity) aCListenerS47S0100000_10.l0;
        praiseDialogActivity.i = true;
        praiseDialogActivity.finish();
        C462490Hy8.LIZLLL().LJI(false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.praisedialoglib.ui.PraiseDialogActivity$2", "com_bytedance_praisedialoglib_ui_PraiseDialogActivity$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        LiveRecordPreviewDialog liveRecordPreviewDialog = (LiveRecordPreviewDialog) aCListenerS47S0100000_10.l0;
        if (liveRecordPreviewDialog.mediaPlayer != null && liveRecordPreviewDialog.isVisible()) {
            MediaPlayer mediaPlayer = ((LiveRecordPreviewDialog) aCListenerS47S0100000_10.l0).mediaPlayer;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                ((LiveRecordPreviewDialog) aCListenerS47S0100000_10.l0).pauseVideo();
            } else {
                ((LiveRecordPreviewDialog) aCListenerS47S0100000_10.l0).playVideo();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.LiveRecordPreviewDialog$initView$2", "com_bytedance_android_livesdk_chatroom_record_LiveRecordPreviewDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(((LarkSSOActivity) aCListenerS47S0100000_10.l0).a.getContext());
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.removeSessionCookie();
        cookieManager.removeAllCookie();
        cookieSyncManagerCreateInstance.sync();
        ((LarkSSOActivity) aCListenerS47S0100000_10.l0).W3();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.lar1.LarkSSOActivity$1", "com_ss_android_larksso_LarkSSOActivity$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        ((MaterialRetryGuideDialog) aCListenerS47S0100000_10.l0).reportAction("click");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intent intent = new Intent(appContextManager.getApplicationContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
        intent.setData(Uri.parse(((MaterialRetryGuideDialog) aCListenerS47S0100000_10.l0).btnSchema));
        intent.setFlags(268435456);
        String simpleName = null;
        ContextCompat.startActivity(applicationContext, intent, null);
        ((MaterialRetryGuideDialog) aCListenerS47S0100000_10.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.MaterialRetryGuideDialog$onCreate$6$1", "com_bytedance_android_ug_legacy_material_MaterialRetryGuideDialog$onCreate$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        aCListenerS47S0100000_10.getClass();
        LLog.LIZIZ("CaseInfoPanelDialog", "设置页click", new Object[0]);
        Intent intent = new Intent();
        Context context = C0WE2.LIZIZ;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Intent intent2 = intent.setClass(context, SettingsActivity.class);
        intent2.addFlags(268435456);
        Context context2 = C0WE2.LIZIZ;
        if (context2 == null) {
            Intrinsics.throwNpe();
        }
        String simpleName = null;
        ContextCompat.startActivity(context2, intent2, null);
        ((CaseInfoPanelDialog) aCListenerS47S0100000_10.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.pa.CaseInfoPanelDialog$clickRecorderOk$1", "com_bytedance_oscar_common_view_panel_CaseInfoPanelDialog$clickRecorderOk$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        aCListenerS47S0100000_10.getClass();
        com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZ("FastBootLauncher_FastBootBlankActivity", "showWebViewDialog click cancel", new Object[0]);
        FastBootBlankActivity fastBootBlankActivity = (FastBootBlankActivity) aCListenerS47S0100000_10.l0;
        CustomDialog customDialog = fastBootBlankActivity.a;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        try {
            fastBootBlankActivity.setResult(2);
            fastBootBlankActivity.finish();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.fas.fas24", "odican1", "java/lang/Throwable", ProfileManager.VERSION);
            com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZJ("FastBootLauncher_FastBootBlankActivity", th, "onDialogCancel failed", new Object[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.fas.FastBootBlankActivity$showWebViewDialog$1", "com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootBlankActivity$showWebViewDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) {
        String simpleName;
        aCListenerS47S0100000_10.getClass();
        com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZ("FastBootLauncher_FastBootBlankActivity", "showWebViewDialog click confirm", new Object[0]);
        final FastBootBlankActivity fastBootBlankActivity = (FastBootBlankActivity) aCListenerS47S0100000_10.l0;
        CustomDialog customDialog = fastBootBlankActivity.a;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        fastBootBlankActivity.setResult(3);
        fastBootBlankActivity.finish();
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0HhI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    HashMap<String, Long> mapLIZ = C464330I2q.LIZ(fastBootBlankActivity);
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("costTimeHashMap", mapLIZ);
                    ResultReceiver resultReceiver = fastBootBlankActivity.b;
                    if (resultReceiver != null) {
                        resultReceiver.send(1, bundle);
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "FastBootBlankActivity$onDialogConfirm$1_run");
                    final FastBootBlankActivity fastBootBlankActivity2 = fastBootBlankActivity;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0HhK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Application application = fastBootBlankActivity2.getApplication();
                            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(C452150HhS.LIZIZ(application));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                        }
                    }, 3500L);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.fas.FastBootBlankActivity$onDialogConfirm$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog.LIZJ("FastBootLauncher_FastBootBlankActivity", th, "onDialogConfirm failed", new Object[0]);
                    Application application = fastBootBlankActivity.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(C452150HhS.LIZIZ(application));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                }
            }
        }));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0100000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.fas.FastBootBlankActivity$showWebViewDialog$2", "com_bytedance_ies_safemode_SmartProtected_fastboot_FastBootBlankActivity$showWebViewDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS47S0100000_10 aCListenerS47S0100000_10, View view) throws PendingIntent.CanceledException {
        String simpleName;
        aCListenerS47S0100000_10.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick: on click of banner,mTargetIntent is ");
        sb.append(((AbstractViewOnTouchListenerC452020HhF) aCListenerS47S0100000_10.l0).b);
        C451470HgM.LIZ("IBannerNotification", StringBuilderCache.release(sb));
        AbstractViewOnTouchListenerC452020HhF abstractViewOnTouchListenerC452020HhF = (AbstractViewOnTouchListenerC452020HhF) aCListenerS47S0100000_10.l0;
        if (abstractViewOnTouchListenerC452020HhF.l) {
            C451470HgM.LIZ("IBannerNotification", "onClick: mNeedDismiss is true so banner has been dismiss,not jump");
        } else {
            abstractViewOnTouchListenerC452020HhF.LJJ(-1, false);
            C451370HgC c451370HgC = (C451370HgC) C451370HgC.LJJ();
            if (c451370HgC.d == null) {
                synchronized (c451370HgC) {
                    if (c451370HgC.d == null) {
                        c451370HgC.d = new C451390HgE();
                    }
                }
            }
            C451390HgE c451390HgE = c451370HgC.d;
            long j = ((AbstractViewOnTouchListenerC452020HhF) aCListenerS47S0100000_10.l0).d.id;
            ((HashSet) c451390HgE.LIZ).add(Long.valueOf(j));
            try {
                ((AbstractViewOnTouchListenerC452020HhF) aCListenerS47S0100000_10.l0).b.putExtra("from_banner_notification", true);
                AbstractViewOnTouchListenerC452020HhF abstractViewOnTouchListenerC452020HhF2 = (AbstractViewOnTouchListenerC452020HhF) aCListenerS47S0100000_10.l0;
                PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(abstractViewOnTouchListenerC452020HhF2.a, 0, abstractViewOnTouchListenerC452020HhF2.b, 67108864);
                AbstractViewOnTouchListenerC452020HhF abstractViewOnTouchListenerC452020HhF3 = (AbstractViewOnTouchListenerC452020HhF) aCListenerS47S0100000_10.l0;
                pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity.send(abstractViewOnTouchListenerC452020HhF3.a, 0, abstractViewOnTouchListenerC452020HhF3.b);
                Application application = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
                application.registerActivityLifecycleCallbacks(new C452040HhH(aCListenerS47S0100000_10, application));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.no.ban.AbsBannerNotification$3", "com_bytedance_notification_banner_AbsBannerNotification$3__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJFF("IBannerNotification", "error when show jump to target activity ", e);
                AbstractViewOnTouchListenerC452020HhF abstractViewOnTouchListenerC452020HhF4 = (AbstractViewOnTouchListenerC452020HhF) aCListenerS47S0100000_10.l0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("exception:");
                sb2.append(e.getLocalizedMessage());
                abstractViewOnTouchListenerC452020HhF4.LJJIIJ(StringBuilderCache.release(sb2), false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS47S0100000_10.toString());
                sb3.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.no.ban.AbsBannerNotification$3", "com_bytedance_notification_banner_AbsBannerNotification$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
