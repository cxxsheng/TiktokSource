package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchKtvModeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2592809z9 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchKtvModeContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchKtvModeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchKtvModeContent switchKtvModeContent = new LinkMicBigEventMessage.SwitchKtvModeContent();
        ((ReflectiveFlexDataNode) switchKtvModeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchKtvModeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchKtvModeContent__ProtoDecoder.meta_ktv_mode;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchKtvModeContent.ktv_mode = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return switchKtvModeContent;
    }
}
