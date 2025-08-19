package X;

import com.bytedance.ies.xbridge.model.idl.IDLXDynamic;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C600602Ft {
    public static final JSONObject LIZIZ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof IDLXDynamic) {
                value = C600902Fw.LIZ((IDLXDynamic) value);
            }
            linkedHashMap.put(key, value);
        }
        return new JSONObject(linkedHashMap);
    }

    public static final Object LIZ(Map<String, ? extends Object> map, String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof IDLXDynamic) {
            return C600902Fw.LIZ((IDLXDynamic) obj);
        }
        return obj;
    }
}
