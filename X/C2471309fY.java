package X;

import com.bytedance.android.livesdk.message.model.AnchorGameStateMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471309fY {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorGameStateMessage__ProtoDecoder.META;
    }

    public static C2471409fZ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2471409fZ c2471409fZ = new C2471409fZ();
        AnchorGameStateMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorGameStateMessage__ProtoDecoder.meta_gameID;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2471409fZ.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorGameStateMessage__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2471409fZ.b = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorGameStateMessage__ProtoDecoder.meta_config_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2471409fZ.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AnchorGameStateMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2471409fZ.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c2471409fZ;
    }
}
