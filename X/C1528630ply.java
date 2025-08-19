package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0ply, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528630ply<K, T> {
    public final Map<String, ConcurrentHashMap<K, T>> LIZ = new LinkedHashMap();

    public final ConcurrentHashMap<K, T> LIZ(String str) {
        ConcurrentHashMap<K, T> concurrentHashMap;
        synchronized (this) {
            concurrentHashMap = (ConcurrentHashMap) TypeIntrinsics.asMutableMap(this.LIZ).remove(str);
        }
        return concurrentHashMap;
    }

    public final void LIZJ(Object obj, Object obj2, String str) {
        Map mapLIZIZ = LIZIZ(str, this.LIZ, true);
        if (mapLIZIZ != null) {
            mapLIZIZ.put(obj, obj2);
        }
    }

    public static Map LIZIZ(String str, Map map, boolean z) {
        ConcurrentHashMap concurrentHashMap;
        if (str != null) {
            synchronized (map) {
                concurrentHashMap = (ConcurrentHashMap) ((LinkedHashMap) map).get(str);
                if (z && concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                    map.put(str, concurrentHashMap);
                }
            }
            return concurrentHashMap;
        }
        return null;
    }
}
