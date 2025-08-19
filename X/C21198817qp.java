package X;

import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.PropListResult__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21198817qp {
    public static C1649740svJ LIZ(FlexDataNode dataNode) {
        List<IProp> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1649740svJ c1649740svJ = new C1649740svJ();
        PropListResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PropListResult__ProtoDecoder.meta_prop_lists;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c1649740svJ.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c1649740svJ;
        }
        c1649740svJ.LIZ = arrayList;
        return c1649740svJ;
    }
}
