package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.ImSecuritySkyEyeGlobalActivity;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20543415Kb {
    @JvmStatic
    public static void LIZ(Activity activity, String scene, String toastCode, long j, String extra, SkyEyeContentConfig config, String launchFrom) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        if (launchFrom.length() > 0) {
            C15KV.LIZ.getClass();
            C15KV.LIZLLL = toastCode;
            C15KV.LJ = j;
        }
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) ImSecuritySkyEyeGlobalActivity.class);
            intent.putExtra("extra_scene", scene);
            intent.putExtra("extra_toast_code", toastCode);
            intent.putExtra("extra_biz_id", j);
            intent.putExtra("extra_extra", extra);
            intent.putExtra("extra_config", config);
            intent.putExtra("extra_launch_from", launchFrom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
    }
}
