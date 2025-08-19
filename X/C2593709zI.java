package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SendSignalContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593709zI {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SendSignalContent__ProtoDecoder.META;
    }

    public static C2593809zJ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2593809zJ c2593809zJ = new C2593809zJ();
        LinkMicBigEventMessage_SendSignalContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SendSignalContent__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2593809zJ.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return c2593809zJ;
    }
}
