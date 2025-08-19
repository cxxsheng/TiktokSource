package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchLyricStatusContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593309zE {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchLyricStatusContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchLyricStatusContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchLyricStatusContent switchLyricStatusContent = new LinkMicBigEventMessage.SwitchLyricStatusContent();
        ((ReflectiveFlexDataNode) switchLyricStatusContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchLyricStatusContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchLyricStatusContent__ProtoDecoder.meta_to_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchLyricStatusContent.to_status = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return switchLyricStatusContent;
    }
}
