package X;

import com.minigame.merge.miniapp.settings.keys.GameSettings;
import org.json.JSONObject;

/* renamed from: X.0JAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491870JAo {
    public static String LIZ() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_REVISIT_GUIDE_VIEW_CONFIG.toString());
        if (jSONObjectLIZIZ != null && (jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("add_favorite")) != null) {
            return jSONObjectOptJSONObject.optString("image_url");
        }
        return null;
    }
}
