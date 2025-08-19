package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11LQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LQ {
    public static JSONObject LIZ;
    public static JSONObject LIZIZ;

    public static JSONObject LIZ() {
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObjectLIZ = C826920WPf.LIZ.LIZ();
        if (jSONObjectLIZ != null) {
            LIZ = jSONObjectLIZ.optJSONObject("download_settings");
        }
        if (LIZ == null) {
            LIZ = new JSONObject();
        }
        return LIZ;
    }

    public static JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = LIZIZ;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        C826910WPe c826910WPe = C826920WPf.LIZ;
        if (c826910WPe.LIZ() != null) {
            jSONObject = c826910WPe.LIZ().optJSONObject("h5_download_settings");
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectLIZ = LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObjectLIZ.opt(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.ut.GameCenterSettingsUtils", "gh5dowset1", "org/json/JSONException", ProfileManager.VERSION);
                C11LO.LIZIZ("GameCenterSettingsUtils", "getH5DownloadSettings", e);
            }
        }
        LIZIZ = jSONObject;
        return jSONObject;
    }

    public static JSONObject LIZJ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLIZ = LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObjectLIZ.opt(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.ut.GameCenterSettingsUtils", "merdowset1", "org/json/JSONException", ProfileManager.VERSION);
                C11LO.LIZIZ("GameCenterSettingsUtils", "mergeDownloadSettings", e);
            }
        }
        return jSONObject;
    }

    public static JSONObject LIZLLL(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.ut.GameCenterSettingsUtils", "merjsonob", "org/json/JSONException", ProfileManager.VERSION);
                C11LO.LIZIZ("GameCenterSettingsUtils", "mergeJSONObject", e);
            }
        }
        return jSONObject2;
    }
}
