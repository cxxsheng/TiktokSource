package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377390lq2 {
    public static final C1377390lq2 LIZ = new C1377390lq2();
    public static String LIZIZ = "";
    public static final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<String>> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<String>> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, JsonObject> LJFF = new ConcurrentHashMap<>();

    public final synchronized void LIZJ(String str) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTCInfoDataManager.#updateMainSpaceId: ");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        LIZIZ = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(C1377110lpa model) {
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTCInfoDataManager.#update start: ");
        sb.append(model);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        LIZJ("");
        List<String> list = model.LIZIZ;
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BTCInfoDataManager.#updateSpaceList: ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        CopyOnWriteArrayList<String> copyOnWriteArrayList = LIZJ;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(list);
        Map<String, List<String>> map = model.LIZJ;
        Iterator it = ((ArrayList) LIZ(LIZLLL, map)).iterator();
        while (it.hasNext()) {
            LIZLLL.remove(it.next());
        }
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap = LIZLLL;
            concurrentHashMap.putIfAbsent(entry.getKey(), new CopyOnWriteArrayList());
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) concurrentHashMap.get(entry.getKey());
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.clear();
                copyOnWriteArrayList2.addAll((Collection) entry.getValue());
            }
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BTCInfoDataManager.#updateSpaceStaticStrategies: ");
        sb3.append(map);
        interfaceC699930RQuLJFF3.i(StringBuilderCache.release(sb3));
        Map<String, List<String>> map2 = model.LIZLLL;
        Iterator it3 = ((ArrayList) LIZ(LJ, map2)).iterator();
        while (it3.hasNext()) {
            LJ.remove(it3.next());
        }
        Iterator<T> it4 = map2.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it4.next();
            ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap2 = LJ;
            concurrentHashMap2.putIfAbsent(entry2.getKey(), new CopyOnWriteArrayList());
            CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) concurrentHashMap2.get(entry2.getKey());
            if (copyOnWriteArrayList3 != null) {
                copyOnWriteArrayList3.clear();
                copyOnWriteArrayList3.addAll((Collection) entry2.getValue());
            }
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("BTCInfoDataManager.#updateSpaceDynamicStrategies: ");
        sb4.append(map2);
        interfaceC699930RQuLJFF4.i(StringBuilderCache.release(sb4));
        Map<String, JsonObject> map3 = model.LJ;
        Iterator it5 = ((ArrayList) LIZ(LJFF, map3)).iterator();
        while (it5.hasNext()) {
            LJFF.remove(it5.next());
        }
        Iterator<T> it6 = map3.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it6.next();
            ConcurrentHashMap<String, JsonObject> concurrentHashMap3 = LJFF;
            if (concurrentHashMap3.containsKey(entry3.getKey())) {
                concurrentHashMap3.put(entry3.getKey(), ((JsonObject) entry3.getValue()).deepCopy());
            } else {
                concurrentHashMap3.putIfAbsent(entry3.getKey(), ((JsonObject) entry3.getValue()).deepCopy());
            }
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("BTCInfoDataManager.#updateStaticContentMap: ");
        sb5.append(map3);
        interfaceC699930RQuLJFF5.i(StringBuilderCache.release(sb5));
        LIZJ(model.LIZ);
        InterfaceC699930RQu interfaceC699930RQuLJFF6 = CukaieManifest.LJFF();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("BTCInfoDataManager.#update end: mainSpaceId： ");
        sb6.append(LIZIZ);
        interfaceC699930RQuLJFF6.i(StringBuilderCache.release(sb6));
    }

    public static List LIZ(Map map, Map map2) {
        Set setKeySet = ((ConcurrentHashMap) map).keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!map2.containsKey(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
