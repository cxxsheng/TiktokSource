package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不推荐使用，使用MobTrackerChain")
/* renamed from: X.03O8, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03O8 {
    public final List<C03O2> LIZ = new ArrayList();

    public final Map<String, String> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            Map<String, String> mapLIZ = ((C03O2) it.next()).LIZ();
            Set setSubtract = CollectionsKt___CollectionsKt.subtract(mapLIZ.keySet(), linkedHashSet);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                if (setSubtract.contains(entry.getKey())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.putAll(linkedHashMap2);
            linkedHashSet.addAll(setSubtract);
        }
        return linkedHashMap;
    }

    public final void LIZ(C03O2 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        ((ArrayList) this.LIZ).add(node);
    }
}
