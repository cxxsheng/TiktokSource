package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20803116Ly {
    public static final ArrayDeque<String> LIZ = new ArrayDeque<>();
    public static final HashMap<String, ConcurrentHashMap<String, Object>> LIZIZ = new HashMap<>();
    public static final HashMap<String, ConcurrentHashMap<String, Object>> LIZJ = new HashMap<>();
    public static final HashMap<String, ConcurrentHashMap<String, Object>> LIZLLL = new HashMap<>();

    @JvmStatic
    public static final synchronized ConcurrentHashMap<String, Object> LIZIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!C967140bAL.LIZ()) {
            return null;
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("***  getOriginQueriesInfoById: ");
        HashMap<String, ConcurrentHashMap<String, Object>> map = LIZJ;
        sb.append(map.get(sessionId));
        interfaceC1912620zlJLJIIIIZZ.d("GoodsDetailMonitorInfoManager", StringBuilderCache.release(sb));
        return map.get(sessionId);
    }

    @JvmStatic
    public static final synchronized void LIZJ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!C967140bAL.LIZ()) {
            return;
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("***  pushSessionId: ");
        sb.append(sessionId);
        interfaceC1912620zlJLJIIIIZZ.d("GoodsDetailMonitorInfoManager", StringBuilderCache.release(sb));
        LIZ.addLast(sessionId);
    }

    @JvmStatic
    public static final synchronized ConcurrentHashMap<String, Object> LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!C967140bAL.LIZ()) {
            return null;
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("***  getExtraInfoById: sessionId ");
        sb.append(sessionId);
        sb.append(" , extraInfo: ");
        HashMap<String, ConcurrentHashMap<String, Object>> map = LIZLLL;
        sb.append(map.get(sessionId));
        interfaceC1912620zlJLJIIIIZZ.d("GoodsDetailMonitorInfoManager", StringBuilderCache.release(sb));
        return map.get(sessionId);
    }

    @JvmStatic
    public static final synchronized void LIZLLL(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!C967140bAL.LIZ()) {
            return;
        }
        ArrayDeque<String> arrayDeque = LIZ;
        if (!arrayDeque.isEmpty()) {
            arrayDeque.removeLast();
        }
        LIZIZ.remove(sessionId);
        LIZJ.remove(sessionId);
        LIZLLL.remove(sessionId);
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("*** recycleParamsById : ");
        sb.append(sessionId);
        interfaceC1912620zlJLJIIIIZZ.d("GoodsDetailMonitorInfoManager", StringBuilderCache.release(sb));
    }

    public static ConcurrentHashMap LJ(HashMap map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Set<Map.Entry> setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "this.entries");
        for (Map.Entry entry : setEntrySet) {
            if (entry.getKey() == null || entry.getValue() == null) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cast error ");
                sb.append((String) entry.getKey());
                sb.append(' ');
                sb.append(entry.getValue());
                interfaceC1912620zlJLJIIIIZZ.e("GoodsDetailMonitorInfoManager", StringBuilderCache.release(sb));
            }
            if (entry.getKey() != null) {
                if (entry.getValue() == null) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                    concurrentHashMap.put(key, "");
                } else {
                    Object key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "entry.key");
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                    concurrentHashMap.put(key2, value);
                }
            }
        }
        return concurrentHashMap;
    }

    @JvmStatic
    public static final synchronized void LJI(String sessionId, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!C967140bAL.LIZ()) {
            return;
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("***  setOriginQueriesWithId: sessionID: ");
        sb.append(sessionId);
        sb.append(" , info: ");
        sb.append(map);
        interfaceC1912620zlJLJIIIIZZ.d("GoodsDetailMonitorInfoManager", StringBuilderCache.release(sb));
        LIZJ.put(sessionId, LJ(map));
    }

    @JvmStatic
    public static final synchronized void LJII(String sessionId, HashMap<String, Object> map) {
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!C967140bAL.LIZ()) {
            return;
        }
        HashMap<String, ConcurrentHashMap<String, Object>> map2 = LIZLLL;
        if (map2.get(sessionId) == null) {
            map2.put(sessionId, new ConcurrentHashMap<>());
        }
        if (map != null && (concurrentHashMap = map2.get(sessionId)) != null) {
            LJFF(map, concurrentHashMap);
        }
    }

    public static void LJFF(Map map, ConcurrentHashMap concurrentHashMap) {
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() == null || entry.getValue() == null) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("put all error ");
                sb.append((String) entry.getKey());
                sb.append(' ');
                sb.append(entry.getValue());
                interfaceC1912620zlJLJIIIIZZ.e("GoodsDetailMonitorInfoManager", StringBuilderCache.release(sb));
            }
            if (entry.getKey() != null) {
                if (entry.getValue() == null) {
                    concurrentHashMap.put(entry.getKey(), "");
                } else {
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
