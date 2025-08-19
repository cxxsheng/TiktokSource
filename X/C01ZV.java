package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01ZV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZV {
    public static final Map<String, Map<String, String>> LIZ = new LinkedHashMap();

    public static void LIZ(String str, Map map, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNull(itKeys);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (!(objOpt instanceof JSONObject) && !(objOpt instanceof JSONArray) && objOpt != null) {
                Intrinsics.checkNotNull(next);
                Map linkedHashMap = (Map) ((LinkedHashMap) LIZ).get(str);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                Object objRelease = linkedHashMap.get(next);
                if (objRelease == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next);
                    sb.append(str);
                    objRelease = StringBuilderCache.release(sb);
                    linkedHashMap.put(next, objRelease);
                }
                map.put(objRelease, objOpt.toString());
            }
        }
    }
}
