package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchEarphoneMonitorContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594009zL {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchEarphoneMonitorContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchEarphoneMonitorContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchEarphoneMonitorContent switchEarphoneMonitorContent = new LinkMicBigEventMessage.SwitchEarphoneMonitorContent();
        ((ReflectiveFlexDataNode) switchEarphoneMonitorContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchEarphoneMonitorContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchEarphoneMonitorContent__ProtoDecoder.meta_to_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchEarphoneMonitorContent.to_status = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return switchEarphoneMonitorContent;
    }
}
