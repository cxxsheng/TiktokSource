package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.03B7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03B7 {
    public final Map<String, Map<String, Object>> LIZ = new LinkedHashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{params=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ(obj, key, false, "default");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(C03B7 c03b7, Map extra) {
        c03b7.getClass();
        Intrinsics.checkNotNullParameter(extra, "extra");
        Map linkedHashMap = (Map) ((LinkedHashMap) c03b7.LIZ).get("default");
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            c03b7.LIZ.put("default", linkedHashMap);
        }
        for (Map.Entry entry : extra.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
    }

    public static Object LIZ(C03B7 c03b7, String key, Object obj, int i) {
        Object obj2;
        String group = null;
        if ((i & 2) != 0) {
            obj = null;
        }
        if ((i & 4) != 0) {
            group = "default";
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(group, "group");
        Map map = (Map) ((LinkedHashMap) c03b7.LIZ).get(group);
        if (map != null && (obj2 = map.get(key)) != null) {
            return obj2;
        }
        return obj;
    }

    public final boolean LIZJ(Object obj, String key, boolean z, String group) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(group, "group");
        Map<String, Object> linkedHashMap = (Map) ((LinkedHashMap) this.LIZ).get(group);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            this.LIZ.put(group, linkedHashMap);
        }
        if (linkedHashMap.get(key) != null && !z) {
            return false;
        }
        if (obj != null && !(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Boolean)) {
            if (!(obj instanceof JSONObject) && !(obj instanceof JSONArray)) {
                linkedHashMap.put(key, obj.toString());
                return true;
            }
            linkedHashMap.put(key, obj.toString());
            return true;
        }
        linkedHashMap.put(key, obj);
        return true;
    }
}
