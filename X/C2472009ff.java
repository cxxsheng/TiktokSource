package X;

import com.bytedance.android.livesdk.message.model.LinkMicOChannelKictOutMessage;
import com.bytedance.android.livesdk.message.model.LinkMicOChannelKictOutMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472009ff {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicOChannelKictOutMessage__ProtoDecoder.META;
    }

    public static LinkMicOChannelKictOutMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicOChannelKictOutMessage linkMicOChannelKictOutMessage = new LinkMicOChannelKictOutMessage();
        ((ReflectiveFlexDataNode) linkMicOChannelKictOutMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicOChannelKictOutMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicOChannelKictOutMessage__ProtoDecoder.meta_kick_out_uid;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicOChannelKictOutMessage.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicOChannelKictOutMessage__ProtoDecoder.meta_kick_out_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicOChannelKictOutMessage.userOpenId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicOChannelKictOutMessage__ProtoDecoder.meta_toast_msg;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicOChannelKictOutMessage.mToastMsg = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicOChannelKictOutMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicOChannelKictOutMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return linkMicOChannelKictOutMessage;
    }
}
