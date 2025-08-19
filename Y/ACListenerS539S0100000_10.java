package Y;

import X.C0HDB;
import X.C0HDE;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMVoicePermissionFixSetting;
import com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameOutProxyActivity;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import kotlin.Lazy;

/* loaded from: classes3.dex */
public class ACListenerS539S0100000_10 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS539S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$3(ACListenerS539S0100000_10 aCListenerS539S0100000_10, DialogInterface dialogInterface, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aCListenerS539S0100000_10.l0, new Intent("android.intent.action.VIEW", Uri.parse("https://d.alipay.com")));
    }

    public static final void onClick$4(ACListenerS539S0100000_10 aCListenerS539S0100000_10, DialogInterface dialogInterface, int i) {
        Lazy lazy = ABIMVoicePermissionFixSetting.LIZ;
        if (((Boolean) ABIMVoicePermissionFixSetting.LIZ.getValue()).booleanValue()) {
            FactoryPermissionUtils.openSettingActivity((Context) aCListenerS539S0100000_10.l0);
        } else {
            C0HDB.LIZIZ((Context) aCListenerS539S0100000_10.l0);
        }
    }

    public static final void onClick$1(ACListenerS539S0100000_10 aCListenerS539S0100000_10, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("miui.intent.action.PERMISSION_APP_EDITOR_ACTIVITY");
        intent.addFlags(268435456);
        intent.putExtra("extra_permission_id", 67108864L);
        intent.putExtra("extra_permission_name", "动态壁纸服务");
        intent.putExtra("extra_permission_group", "262144");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aCListenerS539S0100000_10.l0, intent);
    }

    public static final void onClick$2(ACListenerS539S0100000_10 aCListenerS539S0100000_10, DialogInterface dialogInterface, int i) {
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(((CloudGameOutProxyActivity) aCListenerS539S0100000_10.l0).getPackageManager(), ((CloudGameOutProxyActivity) aCListenerS539S0100000_10.l0).getPackageName());
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((CloudGameOutProxyActivity) aCListenerS539S0100000_10.l0, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
        }
        ((CloudGameOutProxyActivity) aCListenerS539S0100000_10.l0).finish();
    }

    public static final void onClick$5(ACListenerS539S0100000_10 aCListenerS539S0100000_10, DialogInterface dialogInterface, int i) {
        try {
            C0HDE.LIZJ((Context) aCListenerS539S0100000_10.l0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.h.NotificationsHelper$showNotifyConfirm$positiveListener$1", "ocl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) ((Context) aCListenerS539S0100000_10.l0), new Intent("android.settings.SETTINGS"));
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$6(ACListenerS539S0100000_10 aCListenerS539S0100000_10, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package:");
        sb.append(((Activity) aCListenerS539S0100000_10.l0).getPackageName());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) aCListenerS539S0100000_10.l0, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb))), 1911);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS539S0100000_10 r9, android.content.DialogInterface r10, int r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS539S0100000_10.onClick$0(Y.ACListenerS539S0100000_10, android.content.DialogInterface, int):void");
    }
}
