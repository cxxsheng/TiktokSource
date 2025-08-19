package X;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C446201hh {
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final Map<String, List<String>> LIZIZ = new HashMap();
    public static final Map<String, List<String>> LIZJ = new HashMap();
    public static final Map<String, List<Pair<String, List<String>>>> LIZLLL = new HashMap();
    public static final Map<String, List<String>> LJ = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    static {
        HashMap map = new HashMap();
        for (Map.Entry entry : ((HashMap) C2320391FlS.LIZ()).entrySet()) {
            Object key = entry.getKey();
            Map map2 = (Map) entry.getValue();
            ((HashMap) LIZJ).put(key, CollectionsKt___CollectionsKt.toList(map2.keySet()));
            for (Map.Entry entry2 : map2.entrySet()) {
                Object key2 = entry2.getKey();
                Object value = entry2.getValue();
                LIZ.put(key2, key);
                map.put(key2, value);
            }
        }
        for (Map.Entry entry3 : ((HashMap) LIZJ).entrySet()) {
            Object key3 = entry3.getKey();
            List<String> list = (List) entry3.getValue();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String str : list) {
                List list2 = (List) map.get(str);
                if (list2 != null) {
                    linkedHashSet.addAll(list2);
                }
                LIZ(str, map);
                Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(key3);
                List list3 = (List) ((HashMap) LJ).get(str);
                if (list3 != null) {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        String str2 = LIZ.get(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                        if (str2 != null) {
                            setMutableSetOf.add(str2);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("找不到Owner");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    }
                }
                ((HashMap) LIZIZ).put(str, CollectionsKt___CollectionsKt.toList(setMutableSetOf));
            }
            Map<String, List<Pair<String, List<String>>>> map3 = LIZLLL;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str3 = LIZ.get(next);
                if (str3 != null) {
                    Object arrayList = linkedHashMap.get(str3);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(str3, arrayList);
                    }
                    ((List) arrayList).add(next);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("An operation is not implemented: ");
                    sb2.append("找不到Owner");
                    throw new NotImplementedError(StringBuilderCache.release(sb2));
                }
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                arrayList2.add(new Pair(entry4.getKey(), entry4.getValue()));
            }
            ((HashMap) map3).put(key3, arrayList2);
        }
    }

    public static void LIZ(String str, Map map) {
        if (((HashMap) LJ).get(str) == null) {
            HashMap map2 = (HashMap) map;
            Collection collection = (Collection) map2.get(str);
            if (collection != null && !collection.isEmpty()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                List<String> list = (List) map2.get(str);
                if (list != null) {
                    for (String str2 : list) {
                        linkedHashSet.add(str2);
                        LIZ(str2, map);
                        List list2 = (List) ((HashMap) LJ).get(str2);
                        if (list2 != null) {
                            linkedHashSet.addAll(list2);
                        }
                    }
                }
                ((HashMap) LJ).put(str, CollectionsKt___CollectionsKt.toList(linkedHashSet));
            }
        }
    }
}
