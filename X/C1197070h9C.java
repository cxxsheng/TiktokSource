package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.performance.prefetch.SearchAiFeedPrefetchCore;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197070h9C {
    public static final Map<String, HashMap<String, InterfaceC1197080h9D<?>>> LIZ = new LinkedHashMap();

    public static InterfaceC1197080h9D LIZ(String scene, String gid) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(gid, "gid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStreamCore: ");
        sb.append(scene);
        sb.append(", ");
        sb.append(gid);
        C1200500hEj.LJII("SearchStreamManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object map = linkedHashMap.get(scene);
        if (map == null) {
            map = new HashMap();
            linkedHashMap.put(scene, map);
        }
        return (InterfaceC1197080h9D) ((HashMap) map).get(gid);
    }

    public static InterfaceC1197080h9D LIZIZ(String scene, String gid) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(gid, "gid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popStreamCore: ");
        sb.append(scene);
        sb.append(", ");
        sb.append(gid);
        C1200500hEj.LJII("SearchFeedAiStreamManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object map = linkedHashMap.get(scene);
        if (map == null) {
            map = new HashMap();
            linkedHashMap.put(scene, map);
        }
        return (InterfaceC1197080h9D) ((HashMap) map).remove(gid);
    }

    public static void LIZJ(String scene, String gid, SearchAiFeedPrefetchCore core) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(gid, "gid");
        Intrinsics.checkNotNullParameter(core, "core");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveStreamCore: ");
        sb.append(scene);
        sb.append(", ");
        sb.append(gid);
        C1200500hEj.LJII("SearchFeedAiStreamManager", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object map = linkedHashMap.get(scene);
        if (map == null) {
            map = new HashMap();
            linkedHashMap.put(scene, map);
        }
        HashMap map2 = (HashMap) map;
        C535230KsA c535230KsA = core.LIZLLL;
        if (c535230KsA != null) {
            c535230KsA.LIZJ = "feed_ai_search_prefetch";
        }
        core.LIZ();
        map2.put(gid, core);
    }
}
