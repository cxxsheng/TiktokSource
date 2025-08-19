package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchSceneContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594109zM {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchSceneContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchSceneContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchSceneContent switchSceneContent = new LinkMicBigEventMessage.SwitchSceneContent();
        ((ReflectiveFlexDataNode) switchSceneContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchSceneContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchSceneContent__ProtoDecoder.meta_target_mode;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchSceneContent.target_mode = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return switchSceneContent;
    }
}
