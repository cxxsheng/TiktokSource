package X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IRM, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IRM {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public final ConcurrentHashMap<String, Object> LIZLLL = new ConcurrentHashMap<>();

    public JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("cache", JSONObject.wrap(this.LIZLLL));
        jSONObject.putOpt("begin", Long.valueOf(this.LIZ));
        jSONObject.putOpt("end", Long.valueOf(this.LIZIZ));
        jSONObject.putOpt("status", Integer.valueOf(this.LIZJ));
        return jSONObject;
    }

    public final HashMap<String, String> LJ() {
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry<String, Object> entry : this.LIZLLL.entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    public void LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Object objOpt = json.opt("begin");
        if (objOpt != null && (objOpt instanceof Number)) {
            this.LIZ = ((Number) objOpt).longValue();
        }
        Object objOpt2 = json.opt("end");
        if (objOpt2 != null && (objOpt2 instanceof Number)) {
            this.LIZIZ = ((Number) objOpt2).longValue();
        }
        Object objOpt3 = json.opt("status");
        if (objOpt3 != null && (objOpt3 instanceof Number)) {
            this.LIZJ = ((Number) objOpt3).intValue();
        }
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("cache");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt4 = jSONObjectOptJSONObject.opt(next);
                if ((objOpt4 instanceof Number) || (objOpt4 instanceof String) || (objOpt4 instanceof Boolean) || (objOpt4 instanceof JSONObject) || (objOpt4 instanceof JSONArray)) {
                    this.LIZLLL.put(next, objOpt4);
                }
            }
        }
    }

    public final void LIZJ(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL.put(key, value);
    }

    public final void LIZIZ(long j, String key) {
        Number number;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.LIZLLL.get(key);
        if ((obj instanceof Number) && (number = (Number) obj) != null && (lValueOf = Long.valueOf(number.longValue())) != null) {
            this.LIZLLL.put(key, Long.valueOf(lValueOf.longValue() + j));
        } else {
            this.LIZLLL.put(key, Long.valueOf(j));
        }
    }
}
