package X;

import com.tt.miniapp.settings.util.SettingsUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0x2T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807940x2T {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ() {
        JSONObject hostJson = SettingsUtil.getHostJson("tma_publish_video_config");
        if (hostJson != null) {
            return hostJson.optJSONObject("stickers");
        }
        return null;
    }

    public static JSONObject LIZIZ() {
        JSONObject hostJson = SettingsUtil.getHostJson("tma_publish_video_config");
        if (hostJson != null) {
            return hostJson.optJSONObject(MiPushMessage.KEY_TITLE);
        }
        return null;
    }
}
