package X;

import com.bytedance.android.livesdk.message.model.LinkMicPositionListChangeContent;
import com.bytedance.android.livesdk.message.model.LinkMicPositionMessage;
import com.bytedance.android.livesdk.message.model.LinkMicPositionMessage__ProtoDecoder;
import com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2424609Vh {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicPositionMessage__ProtoDecoder.META;
    }

    public static LinkMicPositionMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicPositionMessage linkMicPositionMessage = new LinkMicPositionMessage();
        ((ReflectiveFlexDataNode) linkMicPositionMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicPositionMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicPositionMessage__ProtoDecoder.meta_message_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicPositionMessage.messageType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicPositionMessage__ProtoDecoder.meta_list_change_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicPositionMessage.listChangeContent = (LinkMicPositionListChangeContent) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicPositionMessage__ProtoDecoder.meta_verify_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicPositionMessage.verifyContent = (LinkMicPositionVerifyContent) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicPositionMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicPositionMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return linkMicPositionMessage;
    }
}
