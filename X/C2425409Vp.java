package X;

import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage_Resource__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2425409Vp {
    public static InterfaceC21248117ym LIZIZ() {
        return TempStateAreaReachMessage_Resource__ProtoDecoder.META;
    }

    public static C07A7 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C07A7 c07a7 = new C07A7();
        TempStateAreaReachMessage_Resource__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TempStateAreaReachMessage_Resource__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c07a7.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TempStateAreaReachMessage_Resource__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c07a7.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TempStateAreaReachMessage_Resource__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c07a7.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TempStateAreaReachMessage_Resource__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c07a7.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c07a7;
    }
}
