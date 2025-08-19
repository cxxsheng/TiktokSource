package X;

import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0bL5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973800bL5 {
    public InterfaceC973830bL8 LIZ;

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C973750bL0 r8, X.InterfaceC973830bL8 r9) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C973800bL5.LIZIZ(X.0bL0, X.0bL8):void");
    }

    public static void LIZ(GrouponNode grouponNode, List list, Map map) {
        if (grouponNode != null && list != null && !list.isEmpty()) {
            grouponNode.LJIIJ(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (map != null) {
                    GrouponNode grouponNode2 = (GrouponNode) map.get(str);
                    if (grouponNode2 != null) {
                        grouponNode2.LJIIIZ = str;
                    }
                    GrouponNode grouponNode3 = (GrouponNode) map.get(str);
                    if (grouponNode3 != null) {
                        ((C973760bL1) grouponNode3.LJIIJ.getValue()).LIZ = grouponNode.LJIIIZ;
                    }
                }
            }
        }
    }
}
