package X;

import com.bytedance.android.livesdk.message.model.CornerReachMessage;
import com.bytedance.android.livesdk.message.model.CornerReachMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2427309Wi {
    public static InterfaceC21248117ym LIZIZ() {
        return CornerReachMessage__ProtoDecoder.META;
    }

    public static CornerReachMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CornerReachMessage cornerReachMessage = new CornerReachMessage();
        CornerReachMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CornerReachMessage__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR)) {
            cornerReachMessage.duration = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CornerReachMessage__ProtoDecoder.meta_elem_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            cornerReachMessage.elemType = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CornerReachMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            cornerReachMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return cornerReachMessage;
    }
}
