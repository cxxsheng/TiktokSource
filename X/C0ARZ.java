package X;

import com.bytedance.android.livesdk.chatroom.model.TempStateAreaResponse_Elem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARZ {
    public static C1871007Ej LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1871007Ej c1871007Ej = new C1871007Ej();
        TempStateAreaResponse_Elem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TempStateAreaResponse_Elem__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1871007Ej.LIZJ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TempStateAreaResponse_Elem__ProtoDecoder.meta_elem_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1871007Ej.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TempStateAreaResponse_Elem__ProtoDecoder.meta_elem_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1871007Ej.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TempStateAreaResponse_Elem__ProtoDecoder.meta_resource;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1871007Ej.LIZLLL = (C07A8) dataNode.get(interfaceC21252217zR4);
        }
        return c1871007Ej;
    }
}
