package X;

import com.bytedance.android.livesdk.message.model.PopularCardMessage_PopularCardInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Y6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09Y6 {
    public static InterfaceC21248117ym LIZIZ() {
        return PopularCardMessage_PopularCardInfo__ProtoDecoder.META;
    }

    public static C09Y7 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C09Y7 c09y7 = new C09Y7();
        PopularCardMessage_PopularCardInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PopularCardMessage_PopularCardInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c09y7.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PopularCardMessage_PopularCardInfo__ProtoDecoder.meta_start_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c09y7.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PopularCardMessage_PopularCardInfo__ProtoDecoder.meta_end_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c09y7.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PopularCardMessage_PopularCardInfo__ProtoDecoder.meta_enter_number;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c09y7.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return c09y7;
    }
}
