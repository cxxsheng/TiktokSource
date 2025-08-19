package X;

import bytedance.jvm.time.format.TextStyle;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.183M, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183M {
    public final Map<TextStyle, Map<Long, String>> LIZ;
    public final Map<TextStyle, List<Map.Entry<String, Long>>> LIZIZ;

    public final Iterator<Map.Entry<String, Long>> LIZIZ(TextStyle textStyle) {
        List list = (List) ((HashMap) this.LIZIZ).get(textStyle);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }

    public C183M(Map<TextStyle, Map<Long, String>> map) {
        this.LIZ = map;
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<TextStyle, Map<Long, String>> entry : map.entrySet()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<Long, String> entry2 : entry.getValue().entrySet()) {
                String value = entry2.getValue();
                String value2 = entry2.getValue();
                Long key = entry2.getKey();
                ConcurrentMap<Map.Entry<InterfaceC2375211Hrg, Locale>, Object> concurrentMap = C2375021HrN.LIZ;
                map3.put(value, new AbstractMap.SimpleImmutableEntry(value2, key));
            }
            ArrayList arrayList2 = new ArrayList(map3.values());
            Collections.sort(arrayList2, C2375021HrN.LIZIZ);
            map2.put(entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            map2.put(null, arrayList);
        }
        Collections.sort(arrayList, C2375021HrN.LIZIZ);
        this.LIZIZ = map2;
    }

    public final String LIZ(long j, TextStyle textStyle) {
        Map<Long, String> map = this.LIZ.get(textStyle);
        if (map != null) {
            return map.get(Long.valueOf(j));
        }
        return null;
    }
}
