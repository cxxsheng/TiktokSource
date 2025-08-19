package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ISC, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0ISC {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>(16);

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureInfo(featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public JSONObject LJIIIIZZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.LIZ.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : this.LIZ.entrySet()) {
                    if (!(entry.getValue() instanceof Number) && !(entry.getValue() instanceof String) && !(entry.getValue() instanceof Boolean) && !(entry.getValue() instanceof JSONArray) && !(entry.getValue() instanceof JSONObject) && !(entry.getValue() instanceof Collection) && !(entry.getValue() instanceof Map) && !(entry.getValue() instanceof Object[])) {
                        entry.getKey();
                        Objects.toString(entry.getValue());
                    } else {
                        jSONObject2.putOpt(entry.getKey(), JSONObject.wrap(entry.getValue()));
                    }
                }
                jSONObject.put("map", jSONObject2);
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fea.inf7.bas106", "tjson", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public final Object LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.get(key);
    }

    public final boolean LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.containsKey(key);
    }

    public void LIZJ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("map");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectOptJSONObject.opt(next);
                if (objOpt != null) {
                    this.LIZ.putIfAbsent(next, objOpt);
                }
            }
        }
    }

    public final void LJFF(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LIZ.put(key, obj);
        } else {
            this.LIZ.remove(key);
        }
    }

    public final void LJI(String key, Number number, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (number != null) {
            if (z && number.floatValue() < 0.0f) {
                return;
            }
            this.LIZ.put(key, number);
            return;
        }
        this.LIZ.remove(key);
    }

    public final Number LIZ(String key, Number number, boolean z) {
        Number number2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (number != null) {
            float fFloatValue = number.floatValue();
            if (z && fFloatValue <= 0.0f) {
                Object obj = this.LIZ.get(key);
                if (!(obj instanceof Number)) {
                    return null;
                }
                return (Number) obj;
            }
            Object obj2 = this.LIZ.get(key);
            if ((obj2 instanceof Number) && (number2 = (Number) obj2) != null) {
                fFloatValue += number2.floatValue();
            }
            this.LIZ.put(key, Float.valueOf(fFloatValue));
            return Float.valueOf(fFloatValue);
        }
        Object obj3 = this.LIZ.get(key);
        if (!(obj3 instanceof Number)) {
            return null;
        }
        return (Number) obj3;
    }
}
