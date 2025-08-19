package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ArrayNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619640s8l {
    public static C1619380s8L LIZ(FlexDataNode dataNode) {
        List<C1619360s8J> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619380s8L c1619380s8L = new C1619380s8L();
        ArrayNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ArrayNode__ProtoDecoder.meta_nodes;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c1619380s8L.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c1619380s8L;
        }
        c1619380s8L.LIZ = arrayList;
        return c1619380s8L;
    }
}
