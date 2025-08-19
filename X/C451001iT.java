package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01iT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C451001iT {
    public static JSONObject LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.JsonUtils", "deecop", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static JSONObject LIZIZ(JSONObject... jSONObjectArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (JSONObject jSONObject2 : jSONObjectArr) {
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject2.get(next));
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.JsonUtils", "mergeJSONObjects", "org/json/JSONException", ProfileManager.VERSION);
            e.getMessage();
        }
        return jSONObject;
    }

    public static List<Object> LIZJ(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objLIZLLL = jSONArray.get(i);
            if (objLIZLLL instanceof JSONArray) {
                objLIZLLL = LIZJ((JSONArray) objLIZLLL);
            } else if (objLIZLLL instanceof JSONObject) {
                objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
            }
            arrayList.add(objLIZLLL);
        }
        return arrayList;
    }

    public static Map<String, Object> LJ(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                try {
                    map.putAll(LJ(jSONObjectOptJSONObject));
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.JsonUtils", "tstrma", "java/lang/NullPointerException", ProfileManager.VERSION);
                    e.getMessage();
                }
            } else {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    public static Map<String, String> LIZLLL(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object objLIZLLL = jSONObject.get(next);
                if (objLIZLLL instanceof JSONArray) {
                    objLIZLLL = LIZJ((JSONArray) objLIZLLL);
                } else if (objLIZLLL instanceof JSONObject) {
                    objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
                }
                map.put(next, objLIZLLL.toString());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.JsonUtils", "tma", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return map;
    }
}
