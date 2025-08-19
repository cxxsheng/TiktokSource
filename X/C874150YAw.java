package X;

import com.ss.android.ugc.aweme.search.dynamic.experiment.SearchDynamicMonitorSampleDrop;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0YAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874150YAw {
    public static final ConcurrentHashMap<Integer, C873970YAe> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(int i) {
        Iterator it = LIZIZ(i).iterator();
        while (it.hasNext()) {
            LIZ.remove(Integer.valueOf(((Number) ((Map.Entry) it.next()).getKey()).intValue()));
        }
    }

    public static Set LIZIZ(int i) {
        ConcurrentHashMap<Integer, C873970YAe> concurrentHashMap = LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, C873970YAe> entry : concurrentHashMap.entrySet()) {
            Integer num = entry.getValue().LIZJ;
            if (num != null && num.intValue() == i) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.entrySet();
    }

    public static C873970YAe LIZJ(int i) {
        if (SearchDynamicMonitorSampleDrop.LIZ("search_element_performance")) {
            return null;
        }
        ConcurrentHashMap<Integer, C873970YAe> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(Integer.valueOf(i))) {
            return concurrentHashMap.get(Integer.valueOf(i));
        }
        C873970YAe c873970YAe = new C873970YAe();
        concurrentHashMap.put(Integer.valueOf(i), c873970YAe);
        return c873970YAe;
    }
}
