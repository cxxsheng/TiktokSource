package X;

import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.message.model.ControlMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2497909jq {
    public static InterfaceC21248117ym LIZIZ() {
        return ControlMessage__ProtoDecoder.META;
    }

    public static ControlMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ControlMessage controlMessage = new ControlMessage();
        ((ReflectiveFlexDataNode) controlMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        ControlMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ControlMessage__ProtoDecoder.meta_action;
        if (dataNode.contains(interfaceC21252217zR)) {
            controlMessage.action = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ControlMessage__ProtoDecoder.meta_tips;
        if (dataNode.contains(interfaceC21252217zR2)) {
            controlMessage.tips = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ControlMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            controlMessage.extraInfo = (ControlMessage.Extra) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ControlMessage__ProtoDecoder.meta_public_area_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            controlMessage.publicAreaCommon = (PublicAreaCommon) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ControlMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            controlMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return controlMessage;
    }
}
