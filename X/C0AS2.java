package X;

import com.bytedance.android.livesdk.chatroom.model.TempStateAreaResponse_Resource__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AS2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AS2 {
    public static C07A8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C07A8 c07a8 = new C07A8();
        TempStateAreaResponse_Resource__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TempStateAreaResponse_Resource__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c07a8.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TempStateAreaResponse_Resource__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c07a8.LIZLLL = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TempStateAreaResponse_Resource__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c07a8.LIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TempStateAreaResponse_Resource__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c07a8.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c07a8;
    }
}
