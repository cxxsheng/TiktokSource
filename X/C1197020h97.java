package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197020h97 {
    public static final Map<String, HashMap<String, InterfaceC1197080h9D<?>>> LIZ = new LinkedHashMap();

    public static boolean LIZ(InterfaceC1197080h9D interfaceC1197080h9D) {
        HashMap map;
        if (interfaceC1197080h9D == null || (map = (HashMap) ((LinkedHashMap) LIZ).get("ai")) == null || !map.containsValue(interfaceC1197080h9D)) {
            return false;
        }
        return true;
    }

    public static InterfaceC1197080h9D LIZIZ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStreamCore: ");
        sb.append("ai");
        sb.append(", ");
        sb.append(token);
        C1200500hEj.LJII("SearchStreamManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object map = linkedHashMap.get("ai");
        if (map == null) {
            map = new HashMap();
            linkedHashMap.put("ai", map);
        }
        return (InterfaceC1197080h9D) ((HashMap) map).get(token);
    }

    public static InterfaceC1197080h9D LIZJ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popStreamCore: ");
        sb.append("ai");
        sb.append(", ");
        sb.append(token);
        C1200500hEj.LJII("SearchStreamManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object map = linkedHashMap.get("ai");
        if (map == null) {
            map = new HashMap();
            linkedHashMap.put("ai", map);
        }
        return (InterfaceC1197080h9D) ((HashMap) map).remove(token);
    }

    public static void LIZLLL(String key, InterfaceC1197080h9D core, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(core, "core");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveStreamCore: ");
        sb.append("ai");
        sb.append(", ");
        sb.append(key);
        sb.append(' ');
        sb.append(core);
        C1200500hEj.LJII("SearchStreamManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object map = linkedHashMap.get("ai");
        if (map == null) {
            map = new HashMap();
            linkedHashMap.put("ai", map);
        }
        HashMap map2 = (HashMap) map;
        if (map2.containsKey(key)) {
            Lazy lazy = SearchTool.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveStreamCore duplicate: ");
            sb2.append("ai");
            sb2.append(", ");
            sb2.append(key);
            SearchTool.LIZJ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("saveStreamCore duplicate: ");
            sb3.append("ai");
            sb3.append(", ");
            sb3.append(key);
            SearchTool.LJIIL("SearchCommonCustomCrash", new Exception(StringBuilderCache.release(sb3)));
        }
        C535230KsA c535230KsALIZIZ = core.LIZIZ();
        if (c535230KsALIZIZ != null) {
            c535230KsALIZIZ.LIZJ = str;
        }
        core.LIZ();
        map2.put(key, core);
    }
}
