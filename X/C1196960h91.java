package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196960h91 {
    public static final Map<String, HashMap<String, C1197160h9L>> LIZ = new LinkedHashMap();

    public static C1197160h9L LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popStreamCore: search_ai, ");
        sb.append(key);
        C1200500hEj.LJII("SearchStreamSseDataManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object map = linkedHashMap.get("search_ai");
        if (map == null) {
            map = new HashMap();
            linkedHashMap.put("search_ai", map);
        }
        return (C1197160h9L) ((HashMap) map).remove(key);
    }
}
