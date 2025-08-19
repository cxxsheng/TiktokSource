package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593109zC {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchUserStatusContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchUserStatusContent switchUserStatusContent = new LinkMicBigEventMessage.SwitchUserStatusContent();
        ((ReflectiveFlexDataNode) switchUserStatusContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchUserStatusContent__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchUserStatusContent.userStatusType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return switchUserStatusContent;
    }
}
