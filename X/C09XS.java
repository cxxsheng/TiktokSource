package X;

import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage;
import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XS {
    public static InterfaceC21248117ym LIZIZ() {
        return TempStateAreaReachMessage__ProtoDecoder.META;
    }

    public static TempStateAreaReachMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TempStateAreaReachMessage tempStateAreaReachMessage = new TempStateAreaReachMessage();
        TempStateAreaReachMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TempStateAreaReachMessage__ProtoDecoder.meta_elem_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            tempStateAreaReachMessage.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TempStateAreaReachMessage__ProtoDecoder.meta_elem_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            tempStateAreaReachMessage.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TempStateAreaReachMessage__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            tempStateAreaReachMessage.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TempStateAreaReachMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR4)) {
            tempStateAreaReachMessage.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TempStateAreaReachMessage__ProtoDecoder.meta_resource;
        if (dataNode.contains(interfaceC21252217zR5)) {
            tempStateAreaReachMessage.e = (C07A7) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TempStateAreaReachMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            tempStateAreaReachMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return tempStateAreaReachMessage;
    }
}
