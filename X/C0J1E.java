package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0J1E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J1E {
    public static List<String> LIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.suf.suf3", "jarr2strli", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SuffixMetaParser", e);
        }
        return arrayList;
    }

    public static SuffixMetaEntity LIZIZ(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("shield_page");
        List<String> listLIZ = LIZ(jSONObject.optJSONArray("shareChannelBlackList"));
        SuffixMetaEntity suffixMetaEntity = new SuffixMetaEntity();
        suffixMetaEntity.b = strOptString;
        suffixMetaEntity.c = listLIZ;
        suffixMetaEntity.d = jSONObject.optInt("nativeOrH5", Integer.MIN_VALUE);
        suffixMetaEntity.e = jSONObject.optInt("app_switch", 0);
        jSONObject.optInt("liveNativeOrH5", Integer.MIN_VALUE);
        suffixMetaEntity.f = jSONObject.optString("aweme_user_id");
        suffixMetaEntity.g = jSONObject.optString("aweme_sec_user_id");
        suffixMetaEntity.h = jSONObject.optBoolean("aweme_allow_follow_callback");
        suffixMetaEntity.i = jSONObject.optInt("use_web_video_when_render_in_browser", Integer.MIN_VALUE);
        suffixMetaEntity.j = jSONObject.optBoolean("privacy_configured", false);
        suffixMetaEntity.k = jSONObject.optJSONObject("share_setting");
        jSONObject.optBoolean("allow_second_page_show_bottom_bar", false);
        suffixMetaEntity.l = jSONObject.optInt("body_type", 1);
        suffixMetaEntity.f8313m = jSONObject.optString("body_name", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("launch_app_scene_config");
        if (jSONObjectOptJSONObject != null) {
            SuffixMetaEntity.LaunchSceneConfig launchSceneConfig = new SuffixMetaEntity.LaunchSceneConfig();
            launchSceneConfig.a = LIZ(jSONObjectOptJSONObject.optJSONArray("launch_allow_list"));
            launchSceneConfig.b = LIZ(jSONObjectOptJSONObject.optJSONArray("launch_gray_list"));
            launchSceneConfig.c = LIZ(jSONObjectOptJSONObject.optJSONArray("download_allow_list"));
            launchSceneConfig.d = LIZ(jSONObjectOptJSONObject.optJSONArray("download_gray_list"));
            suffixMetaEntity.n = launchSceneConfig;
        }
        return suffixMetaEntity;
    }
}
