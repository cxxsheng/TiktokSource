package X;

import com.bytedance.android.livesdk.message.model.LinkMicSignalMessage;
import com.bytedance.android.livesdk.message.model.LinkMicSignalMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09dA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2456509dA {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicSignalMessage__ProtoDecoder.META;
    }

    public static LinkMicSignalMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicSignalMessage linkMicSignalMessage = new LinkMicSignalMessage();
        ((ReflectiveFlexDataNode) linkMicSignalMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicSignalMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicSignalMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicSignalMessage.mSignal = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicSignalMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicSignalMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return linkMicSignalMessage;
    }
}
