package X;

import com.bytedance.android.livesdk.message.model.LinkIntercomInviteMessage;
import com.bytedance.android.livesdk.message.model.LinkIntercomInviteMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X6 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkIntercomInviteMessage__ProtoDecoder.META;
    }

    public static LinkIntercomInviteMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkIntercomInviteMessage linkIntercomInviteMessage = new LinkIntercomInviteMessage();
        ((ReflectiveFlexDataNode) linkIntercomInviteMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkIntercomInviteMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkIntercomInviteMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkIntercomInviteMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkIntercomInviteMessage;
    }
}
