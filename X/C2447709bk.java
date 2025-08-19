package X;

import com.bytedance.android.livesdk.message.model.LinkIntercomReplyMessage;
import com.bytedance.android.livesdk.message.model.LinkIntercomReplyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2447709bk {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkIntercomReplyMessage__ProtoDecoder.META;
    }

    public static LinkIntercomReplyMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkIntercomReplyMessage linkIntercomReplyMessage = new LinkIntercomReplyMessage();
        ((ReflectiveFlexDataNode) linkIntercomReplyMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkIntercomReplyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkIntercomReplyMessage__ProtoDecoder.meta_reply_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkIntercomReplyMessage.mReplyStatus = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkIntercomReplyMessage__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkIntercomReplyMessage.mToast = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkIntercomReplyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkIntercomReplyMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return linkIntercomReplyMessage;
    }
}
