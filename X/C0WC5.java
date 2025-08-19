package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WC5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WC5 {
    public static final Map<String, String> LIZIZ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        Object objOpt = jSONObject.opt("anchor_publish_param");
        if (objOpt instanceof JSONObject) {
            jSONObject2 = (JSONObject) objOpt;
        } else if (objOpt instanceof String) {
            try {
                jSONObject2 = new JSONObject((String) objOpt);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.add13", "papubp", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "publish params failed");
                jSONObject2 = new JSONObject();
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt2 = jSONObject2.opt(next);
            if (objOpt2 != null && (string = objOpt2.toString()) != null) {
                linkedHashMap.put(next, string);
            }
        }
        return linkedHashMap;
    }

    public static final Map<String, String> LIZJ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        Object objOpt = jSONObject.opt("anchor_track_params");
        if (objOpt instanceof JSONObject) {
            jSONObject2 = (JSONObject) objOpt;
        } else if (objOpt instanceof String) {
            try {
                jSONObject2 = new JSONObject((String) objOpt);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.add13", "parseTrackParams", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "track params failed");
                jSONObject2 = new JSONObject();
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt2 = jSONObject2.opt(next);
            if (objOpt2 != null && (string = objOpt2.toString()) != null) {
                linkedHashMap.put(next, string);
            }
        }
        return linkedHashMap;
    }

    public static final Map<String, String> LIZ(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        Object objOpt = jSONObject.opt(str);
        if (objOpt instanceof JSONObject) {
            jSONObject2 = (JSONObject) objOpt;
        } else if (objOpt instanceof String) {
            try {
                jSONObject2 = new JSONObject((String) objOpt);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.add13", "palifmp", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "publish mob params failed");
                jSONObject2 = new JSONObject();
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt2 = jSONObject2.opt(next);
            if (objOpt2 != null && (string = objOpt2.toString()) != null) {
                linkedHashMap.put(next, string);
            }
        }
        return linkedHashMap;
    }
}
