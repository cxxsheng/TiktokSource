package X;

import com.bytedance.android.livesdk.message.model.RtmMessage;
import com.bytedance.android.livesdk.message.model.RtmMessage_Header__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2445709bQ {
    public static InterfaceC21248117ym LIZIZ() {
        return RtmMessage_Header__ProtoDecoder.META;
    }

    public static RtmMessage.Header LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RtmMessage.Header header = new RtmMessage.Header();
        ((ReflectiveFlexDataNode) header.getDataNode()).setupFieldValueMapFrom(dataNode);
        RtmMessage_Header__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RtmMessage_Header__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            header.mMsgId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RtmMessage_Header__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            header.mRoomId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RtmMessage_Header__ProtoDecoder.meta_create_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            header.mCreateTime = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RtmMessage_Header__ProtoDecoder.meta_method;
        if (dataNode.contains(interfaceC21252217zR4)) {
            header.mMethod = (String) dataNode.get(interfaceC21252217zR4);
        }
        return header;
    }
}
