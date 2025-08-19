package X;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nlemediajava.constant.NodeChangeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096030eWE {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List newNodes, List oriNodes) throws Exception {
        Object next;
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        Intrinsics.checkNotNullParameter(oriNodes, "oriNodes");
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = oriNodes.iterator();
        while (it.hasNext()) {
            NLENode nLENode = (NLENode) it.next();
            String uuid = nLENode.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "it.uuid");
            String stringId = nLENode.getStringId();
            Intrinsics.checkNotNullExpressionValue(stringId, "it.stringId");
            map.put(uuid, stringId);
        }
        Iterator it2 = newNodes.iterator();
        while (true) {
            Object obj = null;
            if (it2.hasNext()) {
                NLENode nLENode2 = (NLENode) it2.next();
                String str = (String) map.get(nLENode2.getUUID());
                if (str != null && str.length() != 0 && map.containsValue(str)) {
                    if (!Intrinsics.areEqual(str, nLENode2.getStringId())) {
                        Iterator it3 = oriNodes.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next2 = it3.next();
                            if (Intrinsics.areEqual(((NLENode) next2).getStringId(), str)) {
                                obj = next2;
                                break;
                            }
                        }
                        NLENode nLENode3 = (NLENode) obj;
                        if (nLENode3 != null) {
                            arrayList.add(new C1096040eWF(NodeChangeType.CHANGE_TYPE_UPDATE, nLENode3, nLENode2));
                        } else {
                            throw new Exception("ori node not found");
                        }
                    }
                    map.remove(nLENode2.getUUID());
                } else {
                    arrayList.add(new C1096040eWF(NodeChangeType.CHANGE_TYPE_ADD, nLENode2, nLENode2));
                }
            } else {
                for (Map.Entry entry : map.entrySet()) {
                    Iterator it4 = oriNodes.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (Intrinsics.areEqual(((NLENode) next).getStringId(), entry.getValue())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLENode nLENode4 = (NLENode) next;
                    if (nLENode4 != null) {
                        arrayList.add(new C1096040eWF(NodeChangeType.CHANGE_TYPE_DELETE, nLENode4, nLENode4));
                    } else {
                        throw new Exception("ori node not found");
                    }
                }
                return arrayList;
            }
        }
    }
}
