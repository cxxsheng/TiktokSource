package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910340zhd {
    public static Map LIZ(C1910320zhb parentNode, Map resultLayoutMap, Map resultNodesMap, Map map) {
        String type;
        DitoNode ditoNode;
        String subType;
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        Intrinsics.checkNotNullParameter(resultLayoutMap, "resultLayoutMap");
        Intrinsics.checkNotNullParameter(resultNodesMap, "resultNodesMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DitoNode ditoNode2 = parentNode.LIZ;
        linkedHashMap.put(parentNode.LIZIZ, parentNode);
        if (ditoNode2 != null) {
            type = ditoNode2.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "container") && (subType = ditoNode2.getSubType()) != null && map != null) {
            map.put(subType, parentNode);
        }
        List<String> arrayList = (List) resultLayoutMap.get(parentNode.LIZIZ);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (String str : arrayList) {
            DitoNode ditoNode3 = (DitoNode) resultNodesMap.get(str);
            C1910320zhb c1910320zhb = new C1910320zhb(ditoNode3, str, parentNode, 8);
            if (ditoNode3 != null && ditoNode3.isComponentNode() && (ditoNode = parentNode.LIZ) != null && ditoNode.getMultiColumn()) {
                ditoNode3.setMultiColumn(true);
            }
            linkedHashMap.putAll(LIZ(c1910320zhb, resultLayoutMap, resultNodesMap, map));
            parentNode.LIZLLL.add(c1910320zhb);
        }
        return linkedHashMap;
    }
}
