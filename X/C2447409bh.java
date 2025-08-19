package X;

import com.bytedance.android.livesdk.message.model.LinkMicOfficialChannelNotifyMessage;
import com.bytedance.android.livesdk.message.model.LinkMicOfficialChannelNotifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2447409bh {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicOfficialChannelNotifyMessage__ProtoDecoder.META;
    }

    public static LinkMicOfficialChannelNotifyMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicOfficialChannelNotifyMessage linkMicOfficialChannelNotifyMessage = new LinkMicOfficialChannelNotifyMessage();
        ((ReflectiveFlexDataNode) linkMicOfficialChannelNotifyMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicOfficialChannelNotifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicOfficialChannelNotifyMessage__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicOfficialChannelNotifyMessage.mType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicOfficialChannelNotifyMessage__ProtoDecoder.meta_toast_msg;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicOfficialChannelNotifyMessage.mToastMsg = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicOfficialChannelNotifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicOfficialChannelNotifyMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return linkMicOfficialChannelNotifyMessage;
    }
}
