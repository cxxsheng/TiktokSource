package X;

import com.bytedance.android.livesdk.message.model.LinkMicPKIconBubbleMessage;
import com.bytedance.android.livesdk.message.model.LinkMicPKIconBubbleMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X2 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicPKIconBubbleMessage__ProtoDecoder.META;
    }

    public static LinkMicPKIconBubbleMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicPKIconBubbleMessage linkMicPKIconBubbleMessage = new LinkMicPKIconBubbleMessage();
        ((ReflectiveFlexDataNode) linkMicPKIconBubbleMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicPKIconBubbleMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicPKIconBubbleMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicPKIconBubbleMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicPKIconBubbleMessage;
    }
}
