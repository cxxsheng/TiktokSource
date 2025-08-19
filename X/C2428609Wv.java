package X;

import com.bytedance.android.livesdk.message.model.LinkMicArmiesMessage;
import com.bytedance.android.livesdk.message.model.LinkMicArmiesMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428609Wv {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicArmiesMessage__ProtoDecoder.META;
    }

    public static LinkMicArmiesMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicArmiesMessage linkMicArmiesMessage = new LinkMicArmiesMessage();
        ((ReflectiveFlexDataNode) linkMicArmiesMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicArmiesMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicArmiesMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicArmiesMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicArmiesMessage;
    }
}
