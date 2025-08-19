package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.platform.IOpenMainService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J1Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J1Y {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(int i) {
        return (i == 2 || i == 3 || i == 4 || i == 100 || i == 101) ? false : true;
    }

    public static boolean LIZLLL(int i) {
        return i == 1 || i == 202 || i == 203;
    }

    public static boolean LJ(int i) {
        return i == 3 || i == 101 || i == 201 || i == 203 || i == 1;
    }

    public static boolean LJFF(int i) {
        return i == 2 || i == 3 || i == 100 || i == 101;
    }

    public static int LIZIZ(int i, boolean z, boolean z2) {
        int i2;
        if (z2 && z && i != 1) {
            i2 = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            i2 = i;
        }
        AppBrandLogger.i("ActivityExitHelper", "getCorrectExitType exitType:", Integer.valueOf(i), "correctExitType:", Integer.valueOf(i2));
        return i2;
    }

    public static void LIZ(Activity activity, boolean z, boolean z2, boolean z3, String str) {
        boolean z4;
        ActivityC489520J1n activityC489520J1n;
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
        if (activity == null) {
            return;
        }
        if ((Intrinsics.areEqual(str, "miniapk") || Intrinsics.areEqual(str, "desktop")) && ProcessUtil.isMainProcess(HostAppInfoUtil.getHostApplication())) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            HostAppInfoUtil.getHostApplication();
            if (C485420Iu1.LIZ(true, GameSettings.MGL_MINIAPK_EXIT_RETURN_MAIN) && (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(activity.getPackageManager(), activity.getPackageName())) != null) {
                intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(67108864);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                BdpLogger.d("ActivityExitHelper", "miniapkOrDesktopGoToMain use startActivity");
            }
        }
        BdpLogger.i("ActivityExitHelper", "finish isFinishApp:", Boolean.valueOf(z), "isRemoveTask:", Boolean.valueOf(z2), "isInHostStack:", Boolean.valueOf(z3));
        if ((activity instanceof ActivityC489520J1n) && (activityC489520J1n = (ActivityC489520J1n) activity) != null) {
            activityC489520J1n.d = z;
        }
        if (((IOpenMainService) BdpManager.getInst().getService(IOpenMainService.class)).bypassMain()) {
            C485620IuL.LIZLLL().tryOpenMainActivity();
        }
        if (z) {
            if (z2 && !z3) {
                activity.finishAndRemoveTask();
                BdpLogger.d("ActivityExitHelper", "Activity finishAndRemoveTask activity:", activity);
                return;
            } else {
                activity.finish();
                BdpLogger.d("ActivityExitHelper", "Activity finish activity:", activity);
                return;
            }
        }
        try {
            if (!z3) {
                activity.moveTaskToBack(true);
            } else {
                activity.finish();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.con.act79", "exiapp", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ActivityExitHelper", "onActivityExit", e);
        }
        BdpLogger.d("ActivityExitHelper", "moveTaskToBack activity:", activity);
    }
}
