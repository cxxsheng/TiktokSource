package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonProvider;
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

/* renamed from: X.01sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C513001sT {
    public static final List<Object> LJI(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Gson gson = GsonProvider.CC.get().getGson();
        try {
            Object objFromJson = gson.fromJson(GsonProtectorUtils.toJson(gson, obj), new TypeToken<List<Object>>() { // from class: X.01sU
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            return (List) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.map10", "tli", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    public static final Map<String, Object> LJII(Object obj) {
        String json;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Gson gson = GsonProvider.CC.get().getGson();
        Type type = new TypeToken<Map<String, Object>>() { // from class: X.01o6
        }.getType();
        if (obj instanceof String) {
            json = (String) obj;
        } else {
            json = GsonProtectorUtils.toJson(gson, obj);
        }
        try {
            Object objFromJson = gson.fromJson(json, type);
            Intrinsics.checkNotNull(objFromJson);
            return (Map) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.map10", "tma", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    public static final Map<String, Object> LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLJIIIIZZ = jSONObject.get(next);
            if (objLJIIIIZZ instanceof JSONArray) {
                objLJIIIIZZ = LJI(objLJIIIIZZ);
            } else if (objLJIIIIZZ instanceof JSONObject) {
                objLJIIIIZZ = LJIIIIZZ((JSONObject) objLJIIIIZZ);
            }
            map.put(next, objLJIIIIZZ);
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
