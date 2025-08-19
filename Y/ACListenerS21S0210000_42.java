package Y;

import X.C0HDD;
import X.C20530615Fd;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes38.dex */
public class ACListenerS21S0210000_42 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS21S0210000_42 aCListenerS21S0210000_42, DialogInterface dialogInterface, int i) {
        boolean z = aCListenerS21S0210000_42.z2;
        Context context = (Context) aCListenerS21S0210000_42.l0;
        Runnable runnable = (Runnable) aCListenerS21S0210000_42.l1;
        dialogInterface.dismiss();
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "notification_setting_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_setting_alert_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$checkNotificationActionWithResult$16", "(ZLandroid/content/Context;Ljava/lang/Runnable;Landroid/content/DialogInterface;I)V", ProfileManager.VERSION);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_deny", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$checkNotificationActionWithResult$16", "(ZLandroid/content/Context;Ljava/lang/Runnable;Landroid/content/DialogInterface;I)V", ProfileManager.VERSION);
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "NotificationGuide", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("guide_show_times", sharedPreferences.getInt("guide_show_times", 0) + 1);
        editorEdit.putLong("guide_last_time", System.currentTimeMillis());
        editorEdit.apply();
        if (runnable != null) {
            runnable.run();
        }
        EventBusWrapper.post(new C20530615Fd());
    }

    public static final void onClick$0(ACListenerS21S0210000_42 aCListenerS21S0210000_42, DialogInterface dialogInterface, int i) {
        Context context = (Context) aCListenerS21S0210000_42.l0;
        boolean z = aCListenerS21S0210000_42.z2;
        Runnable runnable = (Runnable) aCListenerS21S0210000_42.l1;
        try {
            C0HDD.LIZLLL(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.not7", "lambda$checkNotificationActionWithResult$15", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.SETTINGS"));
        }
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "notification_setting_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_setting_alert_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$checkNotificationActionWithResult$15", "(Landroid/content/Context;ZLjava/lang/Runnable;Landroid/content/DialogInterface;I)V", ProfileManager.VERSION);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("push_pre_permission_auth", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "lambda$checkNotificationActionWithResult$15", "(Landroid/content/Context;ZLjava/lang/Runnable;Landroid/content/DialogInterface;I)V", ProfileManager.VERSION);
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "NotificationGuide", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("guide_show_times", sharedPreferences.getInt("guide_show_times", 0) + 1);
        editorEdit.putLong("guide_last_time", System.currentTimeMillis());
        editorEdit.apply();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public ACListenerS21S0210000_42(boolean z, Context context, Runnable runnable, int i) {
        this.$t = i;
        if (i != 0) {
            this.z2 = z;
            this.l0 = context;
            this.l1 = runnable;
        } else {
            this.l0 = context;
            this.z2 = z;
            this.l1 = runnable;
        }
    }
}
