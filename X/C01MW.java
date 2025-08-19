package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

@ABKey("rec_user_list_exit_strategy_config")
/* renamed from: X.01MW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MW {

    @Group(isDefault = true, value = "默认")
    public static final JsonObject LIZ = new JsonObject();

    public static JsonObject LIZIZ(int i) {
        String strValueOf = String.valueOf(i);
        ABManager aBManager = ABManager.getInstance();
        JsonObject jsonObject = LIZ;
        JsonObject jsonObject2 = (JsonObject) aBManager.getValueSafely(true, "rec_user_list_exit_strategy_config", 31744, JsonObject.class, jsonObject);
        if (jsonObject2 == null) {
            jsonObject2 = jsonObject;
        }
        JsonObject jsonObjectLIZ = LIZ(jsonObject2, strValueOf);
        if (jsonObjectLIZ != null) {
            return jsonObjectLIZ;
        }
        JsonObject jsonObject3 = (JsonObject) ABManager.getInstance().getValueSafely(true, "rec_user_list_exit_strategy_config", 31744, JsonObject.class, jsonObject);
        if (jsonObject3 != null) {
            jsonObject = jsonObject3;
        }
        JsonObject jsonObjectLIZ2 = LIZ(jsonObject, "default");
        if (jsonObjectLIZ2 != null) {
            return jsonObjectLIZ2;
        }
        return null;
    }

    public static JsonObject LIZ(JsonObject jsonObject, String str) {
        JsonObject asJsonObject;
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || asJsonObject.get("exit_days_after_close") == null || asJsonObject.get("close_times_threshold") == null) {
                return null;
            }
            if (asJsonObject.get("exit_days_after_click_close_threshold_times") == null) {
                return null;
            }
            return asJsonObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.mo.rec129", "gexistr3", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
