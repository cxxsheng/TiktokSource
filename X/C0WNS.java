package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WNS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WNS {
    public static Object LIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            C823290WBg c823290WBg = new C823290WBg();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    c823290WBg.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.jso1", "copySafeFrom", "org/json/JSONException", ProfileManager.VERSION);
                    C21668519kO.LJIJJ().LJIILLIIL(Collections.singletonList("JsonHelper"), "Merge json object interrupted.", e, new Object[0]);
                }
            }
            return c823290WBg;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            JSONArray jSONArray2 = new JSONArray() { // from class: X.0jHe
                @Override // org.json.JSONArray
                public final synchronized JSONArray put(Object obj2) {
                    return super.put(C0WNS.LIZ(obj2));
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(int i, Object obj2) {
                    return super.put(i, C0WNS.LIZ(obj2));
                }

                @Override // org.json.JSONArray
                public final synchronized String toString() {
                    return super.toString();
                }

                @Override // org.json.JSONArray
                public final synchronized Object get(int i) {
                    return super.get(i);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray getJSONArray(int i) {
                    return super.getJSONArray(i);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONObject getJSONObject(int i) {
                    return super.getJSONObject(i);
                }

                @Override // org.json.JSONArray
                public final synchronized Object opt(int i) {
                    return super.opt(i);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray optJSONArray(int i) {
                    return super.optJSONArray(i);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONObject optJSONObject(int i) {
                    return super.optJSONObject(i);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(int i) {
                    return super.put(i);
                }

                @Override // org.json.JSONArray
                public final synchronized Object remove(int i) {
                    return super.remove(i);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONObject toJSONObject(JSONArray jSONArray3) {
                    return super.toJSONObject(jSONArray3);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(boolean z) {
                    return super.put(z);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(long j) {
                    return super.put(j);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(double d) {
                    return super.put(d);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(int i, double d) {
                    return super.put(i, d);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(int i, long j) {
                    return super.put(i, j);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(int i, int i2) {
                    return super.put(i, i2);
                }

                @Override // org.json.JSONArray
                public final synchronized JSONArray put(int i, boolean z) {
                    return super.put(i, z);
                }
            };
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    jSONArray2.put(jSONArray.get(i));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.dev4.ba.jso1", "copySafeFrom", "org/json/JSONException", ProfileManager.VERSION);
                    C21668519kO.LJIJJ().LJIILLIIL(Collections.singletonList("JsonHelper"), "Copy json array interrupted.", e2, new Object[0]);
                }
            }
            return jSONArray2;
        }
        return obj;
    }
}
