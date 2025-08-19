package X;

import com.bytedance.android.livesdk.message.model.AnchorBoostMessage_AnchorBoostData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2451209cJ {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorBoostMessage_AnchorBoostData__ProtoDecoder.META;
    }

    public static C2451309cK LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2451309cK c2451309cK = new C2451309cK();
        AnchorBoostMessage_AnchorBoostData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorBoostMessage_AnchorBoostData__ProtoDecoder.meta_event_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2451309cK.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorBoostMessage_AnchorBoostData__ProtoDecoder.meta_anchor_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2451309cK.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorBoostMessage_AnchorBoostData__ProtoDecoder.meta_live_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2451309cK.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AnchorBoostMessage_AnchorBoostData__ProtoDecoder.meta_event_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2451309cK.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AnchorBoostMessage_AnchorBoostData__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2451309cK.LJ = (String) dataNode.get(interfaceC21252217zR5);
        }
        return c2451309cK;
    }
}
