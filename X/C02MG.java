package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02MG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02MG {
    public static final List<Object> LJI(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
        try {
            Object objFromJson = gsonLIZJ.fromJson(GsonProtectorUtils.toJson(gsonLIZJ, obj), new TypeToken<List<Object>>() { // from class: X.02MH
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n        gson.fromJson(…nString, typeToken)\n    }");
            return (List) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.map10", "tli", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static final Map<String, Object> LJII(Object obj) {
        String json;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
        Type type = new TypeToken<Map<String, Object>>() { // from class: X.01m1
        }.getType();
        if (obj instanceof String) {
            json = (String) obj;
        } else {
            json = GsonProtectorUtils.toJson(gsonLIZJ, obj);
        }
        try {
            Object objFromJson = gsonLIZJ.fromJson(json, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n        gson.fromJson(…nString, typeToken)\n    }");
            return (Map) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.map10", "tma", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    public static final Map<String, Object> LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object value = jSONObject.get(key);
            if (value instanceof JSONArray) {
                value = LJI(value);
            } else if (value instanceof JSONObject) {
                value = LJIIIIZZ((JSONObject) value);
            }
            Intrinsics.checkNotNullExpressionValue(key, "key");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            map.put(key, value);
        }
        return map;
    }

    public static final Map<String, Object> LIZLLL(Map<String, ? extends Object> map, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        return (Map) obj;
    }

    public static final Map LJ(String key, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (!TypeIntrinsics.isMutableMap(obj)) {
            return null;
        }
        return (Map) obj;
    }

    public static final String LJFF(Map<String, ? extends Object> map, String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public static final Float LIZ(String key, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            return Float.valueOf((float) ((Number) obj).doubleValue());
        }
        if (obj instanceof Integer) {
            return Float.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return Float.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof Float)) {
            return null;
        }
        return (Float) obj;
    }

    public static final Integer LIZIZ(String key, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return Integer.valueOf((int) ((Number) obj).floatValue());
        }
        if (obj instanceof Long) {
            return Integer.valueOf((int) ((Number) obj).longValue());
        }
        if (!(obj instanceof Integer)) {
            return null;
        }
        return (Integer) obj;
    }

    public static final Long LIZJ(String key, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        if (map != null) {
            obj = map.get(key);
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            return Long.valueOf((long) ((Number) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return Long.valueOf((long) ((Number) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof Long)) {
            return null;
        }
        return (Long) obj;
    }
}
