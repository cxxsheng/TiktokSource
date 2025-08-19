package X;

import com.bytedance.android.livesdk.message.model.RtmMessage;
import com.bytedance.android.livesdk.message.model.RtmMessage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2432609Yj {
    public static InterfaceC21248117ym LIZIZ() {
        return RtmMessage__ProtoDecoder.META;
    }

    public static RtmMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RtmMessage rtmMessage = new RtmMessage();
        ((ReflectiveFlexDataNode) rtmMessage.getDataNode()).setupFieldValueMapFrom(dataNode);
        RtmMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RtmMessage__ProtoDecoder.meta_payload;
        if (dataNode.contains(interfaceC21252217zR)) {
            rtmMessage.mPayload = (byte[]) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RtmMessage__ProtoDecoder.meta_header;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rtmMessage.mHeader = (RtmMessage.Header) dataNode.get(interfaceC21252217zR2);
        }
        return rtmMessage;
    }
}
