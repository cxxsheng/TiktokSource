package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.01Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364401Mx {
    public static final Map<String, Set<String>> LIZ = new LinkedHashMap();

    public static List LIZIZ(String str, List list) {
        Set set;
        Map<String, Set<String>> map = LIZ;
        synchronized (map) {
            set = (Set) ((LinkedHashMap) map).get(str);
        }
        if (set == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (set) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (set.contains(str2)) {
                    arrayList.add(str2);
                    set.remove(str2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("typeIntersection type: ");
            sb.append(str);
            sb.append(", removeIds: ");
            sb.append(arrayList);
            StringBuilderCache.release(sb);
        }
        return arrayList;
    }

    public static void LIZ(String str, List list, List list2) {
        Set<String> linkedHashSet;
        if (list2 != null && !list2.isEmpty()) {
            Map<String, Set<String>> map = LIZ;
            synchronized (map) {
                linkedHashSet = (Set) ((LinkedHashMap) map).get(str);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                    map.put(str, linkedHashSet);
                }
            }
            synchronized (linkedHashSet) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (str2.length() > 0) {
                        linkedHashSet.add(str2);
                        ((ArrayList) list).add(str2);
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("putCacheIdList type: ");
            sb.append(str);
            sb.append(", cacheIds: ");
            sb.append(list2);
            StringBuilderCache.release(sb);
        }
    }
}
