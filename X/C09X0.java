package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattlePrecisionMatchMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattlePrecisionMatchMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X0, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X0 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattlePrecisionMatchMessage__ProtoDecoder.META;
    }

    public static LinkMicBattlePrecisionMatchMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattlePrecisionMatchMessage linkMicBattlePrecisionMatchMessage = new LinkMicBattlePrecisionMatchMessage();
        ((ReflectiveFlexDataNode) linkMicBattlePrecisionMatchMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattlePrecisionMatchMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattlePrecisionMatchMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattlePrecisionMatchMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return linkMicBattlePrecisionMatchMessage;
    }
}
