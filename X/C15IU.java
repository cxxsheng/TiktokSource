package X;

import Y.ACListenerS21S0210000_42;
import Y.ADListenerS722S0100000_42;
import Y.AObjectS203S0200000_42;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* renamed from: X.15IU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IU extends C0HDD {
    public static boolean LIZ;

    public static void LJIIL() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && !C0HDD.LIZJ(currentActivity)) {
            C20525315Dc c20525315Dc = new C20525315Dc();
            c20525315Dc.LIZ = new WeakReference<>(currentActivity);
            AwemePaasTargetUtilsKt.call(new AObjectS203S0200000_42(currentActivity, c20525315Dc, 5));
            return;
        }
        C454070HkY.LIZ().unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_COMMENT);
    }

    public static void LJII(boolean z) {
        String str;
        if (z) {
            str = "Allow";
        } else {
            str = "Don't Allow";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_permission_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "mobPushPermissionResult", "(Z)V", ProfileManager.VERSION);
    }

    public static void LJIIIZ(int i) {
        if (i == 1) {
            C1304180jvx.LIZ().storeInt("publish_show_times", C1304180jvx.LIZ().getInt("publish_show_times", 0) + 1);
        } else {
            C1304180jvx.LIZ().storeInt("launch_show_times", C1304180jvx.LIZ().getInt("launch_show_times", 0) + 1);
        }
        C1304180jvx.LIZ().storeLong("show_last_time", System.currentTimeMillis());
    }

    public static boolean LJIIJJI(int i) {
        if (!LIZ && !C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
            long j = C1304180jvx.LIZ().getLong("permission_deny_time", 0L);
            if (j != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                TimeUnit timeUnit = TimeUnit.DAYS;
                if (jCurrentTimeMillis >= timeUnit.toMillis(3L)) {
                    if (System.currentTimeMillis() - C1304180jvx.LIZ().getLong("show_last_time", 0L) < timeUnit.toMillis(SettingsManager.getInstance().getIntValue("push_guide_interval", 7))) {
                        return false;
                    }
                    if (i == 1) {
                        if (C1304180jvx.LIZ().getInt("publish_show_times", 0) >= SettingsManager.getInstance().getIntValue("max_publish_push_guide", 2)) {
                            return false;
                        }
                    } else if (C1304180jvx.LIZ().getInt("launch_show_times", 0) >= SettingsManager.getInstance().getIntValue("max_launch_push_guide", 2)) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJ(final Context context, final boolean z) {
        if (LJIIIIZZ(context, z)) {
            try {
                if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                    return;
                }
                Worker.postMain(new Runnable() { // from class: X.15I4
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Runnable c = null;
                    public final /* synthetic */ C15IR d = null;
                    public final /* synthetic */ boolean e = false;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C15IU.LJFF(context, z, this.c, this.d, this.e);
                    }
                });
                C1304180jvx.LIZ().storeBoolean("noticeGuideShown", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.not7", "checkNotification", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean LJIIIIZZ(Context context, boolean z) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "NotificationGuide", 0);
        if (C0HDD.LIZJ(context)) {
            return false;
        }
        if (z) {
            return true;
        }
        int i = sharedPreferences.getInt("guide_show_times", 0);
        int intValue = ABManager.getInstance().getIntValue(true, "show_push_pre_permission_view_max_times", 31744, 1);
        if (intValue < 1) {
            intValue = 1;
        }
        if (i >= intValue) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - sharedPreferences.getLong("guide_last_time", 0L);
        int intValue2 = ABManager.getInstance().getIntValue(true, "show_push_pre_permission_view_max_times", 31744, 1);
        if (intValue2 < 1) {
            intValue2 = 1;
        }
        if (jCurrentTimeMillis < intValue2 * 60000) {
            return false;
        }
        return true;
    }

    public static Dialog LJI(Context context, int i, C15I2 c15i2) {
        if (LJIIJJI(i)) {
            if (i == 1) {
                return LJIIJ(context, context.getString(R.string.__res_0x7f117292), context.getString(R.string.__res_0x7f11728f), R.drawable.__res_0x7f080ec9, i, c15i2);
            }
            return LJIIJ(context, context.getString(R.string.__res_0x7f117291), context.getString(R.string.__res_0x7f11728f), R.drawable.__res_0x7f080eca, i, c15i2);
        }
        return null;
    }

    public static Dialog LJFF(Context context, boolean z, Runnable runnable, C15IR c15ir, boolean z2) {
        String cache;
        DmtDialog dmtDialogCreate;
        Dialog dialogShowDmtDialog;
        if (LJIIIIZZ(context, z)) {
            try {
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity.isFinishing()) {
                        return null;
                    }
                    ACListenerS21S0210000_42 aCListenerS21S0210000_42 = new ACListenerS21S0210000_42(z, context, runnable, 0);
                    ACListenerS21S0210000_42 aCListenerS21S0210000_422 = new ACListenerS21S0210000_42(z, context, runnable, 1);
                    if (z2) {
                        dialogShowDmtDialog = new AlertDialog.Builder(context).setTitle(R.string.__res_0x7f117fde).setMessage(R.string.__res_0x7f117fe1).setPositiveButton(R.string.__res_0x7f117fe0, aCListenerS21S0210000_42).setNegativeButton(R.string.__res_0x7f117fdf, aCListenerS21S0210000_422).create();
                        dmtDialogCreate = null;
                    } else {
                        DmtDialog.Builder builder = new DmtDialog.Builder(context);
                        builder.setIcon(R.drawable.__res_0x7f080eca);
                        String cache2 = SharePrefCache.inst().getRequestNotificationTitle().getCache();
                        if (TextUtils.isEmpty(cache2)) {
                            cache2 = context.getString(R.string.__res_0x7f118bd6);
                        }
                        builder.setTitle(cache2);
                        if (z) {
                            cache = context.getString(R.string.__res_0x7f11234a);
                        } else {
                            cache = SharePrefCache.inst().getRequestNotificationText().getCache();
                            if (TextUtils.isEmpty(cache)) {
                                cache = context.getString(R.string.__res_0x7f112349);
                            }
                        }
                        builder.setMessage(cache);
                        builder.setPositiveButton(R.string.__res_0x7f110e8e, (DialogInterface.OnClickListener) aCListenerS21S0210000_42, true);
                        builder.setNegativeButton(R.string.__res_0x7f115025, (DialogInterface.OnClickListener) aCListenerS21S0210000_422, true);
                        dmtDialogCreate = builder.create();
                        dialogShowDmtDialog = null;
                    }
                    if (activity.isFinishing()) {
                        return null;
                    }
                    try {
                        if (dialogShowDmtDialog != null) {
                            dialogShowDmtDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0nik
                                @Override // android.content.DialogInterface.OnShowListener
                                public final void onShow(DialogInterface dialogInterface) {
                                    if (dialogInterface instanceof AlertDialog) {
                                        AlertDialog alertDialog = (AlertDialog) dialogInterface;
                                        alertDialog.getButton(-1).setTextColor(ViewCompat.MEASURED_STATE_MASK);
                                        alertDialog.getButton(-2).setTextColor(ViewCompat.MEASURED_STATE_MASK);
                                    }
                                }
                            });
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialogShowDmtDialog);
                        } else {
                            dialogShowDmtDialog = dmtDialogCreate.showDmtDialog();
                        }
                    } catch (Exception e) {
                        e = e;
                        dialogShowDmtDialog = null;
                    }
                    try {
                        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS722S0100000_42(c15ir, 21));
                        if (z) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "notification_setting_page");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_setting_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "checkNotificationActionWithResult", "(Landroid/content/Context;ZLjava/lang/Runnable;Lcom/ss/android/ugc/aweme/utils/NotificationsHelper$OnCancelListener;Z)Landroid/app/Dialog;", ProfileManager.VERSION);
                        } else {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "checkNotificationActionWithResult", "(Landroid/content/Context;ZLjava/lang/Runnable;Lcom/ss/android/ugc/aweme/utils/NotificationsHelper$OnCancelListener;Z)Landroid/app/Dialog;", ProfileManager.VERSION);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.not7", "checkNotificationActionWithResult", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C1304180jvx.LIZ().storeBoolean("noticeGuideShown", true);
                        return dialogShowDmtDialog;
                    }
                    C1304180jvx.LIZ().storeBoolean("noticeGuideShown", true);
                    return dialogShowDmtDialog;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.not7", "checkNotificationActionWithResult", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        } else if (c15ir != null) {
            c15ir.onCancel();
            return null;
        }
        return null;
    }

    public static Dialog LJIIJ(final Context context, String str, String str2, int i, final int i2, C15I2 c15i2) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.15Fe
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                Context context2 = context;
                int i4 = i2;
                try {
                    C0HDD.LIZLLL(context2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.not7", "lambda$showNotificationDialog$12", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, new Intent("android.settings.SETTINGS"));
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$showNotificationDialog$12", "(Landroid/content/Context;ILandroid/content/DialogInterface;I)V", ProfileManager.VERSION);
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                C15IU.LJIIIZ(i4);
            }
        };
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: X.15Fc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                int i4 = i2;
                dialogInterface.dismiss();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_deny", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$showNotificationDialog$13", "(ILandroid/content/DialogInterface;I)V", ProfileManager.VERSION);
                EventBusWrapper.post(new C20530615Fd());
                C15IU.LJIIIZ(i4);
            }
        };
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setIcon(i);
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setPositiveButton(R.string.__res_0x7f11728d, onClickListener, true);
        builder.setNegativeButton(R.string.__res_0x7f11728e, onClickListener2, true);
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
        dialogShowDmtDialog.setCancelable(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS722S0100000_42(c15i2, 22));
        LIZ = true;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "showNotificationDialog", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILcom/ss/android/ugc/aweme/utils/NotificationsHelper$OnCancelListener;)Landroid/app/Dialog;", ProfileManager.VERSION);
        return dialogShowDmtDialog;
    }
}
