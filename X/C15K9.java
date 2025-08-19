package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecuritySkyEyeConversationSettingsConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeActivity;

/* renamed from: X.15K9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15K9 {
    public static void LIZ(Activity activity, String str, String str2, ImSecurityInterventionConfig imSecurityInterventionConfig, ImSecuritySkyEyeConversationSettingsConfig imSecuritySkyEyeConversationSettingsConfig, String str3, long j, boolean z, String str4, String str5) {
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) ImSecuritySkyEyeActivity.class);
            intent.putExtra("biz_scene", str2);
            intent.putExtra("sky_eye_info", imSecuritySkyEyeConversationSettingsConfig);
            intent.putExtra("intervention_config_key", imSecurityInterventionConfig);
            intent.putExtra("oppo_user_id_key", str3);
            intent.putExtra("conversation_id_key", j);
            intent.putExtra("intervention_code_key", str);
            String strLJIIJJI = GsonUtil.LJIIJJI(imSecuritySkyEyeConversationSettingsConfig);
            if (strLJIIJJI == null) {
                strLJIIJJI = "";
            }
            intent.putExtra("sky_eye_raw_info", strLJIIJJI);
            intent.putExtra("sky_eye_info_is_group", z);
            intent.putExtra("sky_eye_extra", str4);
            if (str5 != null) {
                intent.putExtra("sky_eye_audio_path_key", str5);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
    }
}
