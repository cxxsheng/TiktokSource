package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchConcertVolumeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2592009z1 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchConcertVolumeContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchConcertVolumeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchConcertVolumeContent switchConcertVolumeContent = new LinkMicBigEventMessage.SwitchConcertVolumeContent();
        ((ReflectiveFlexDataNode) switchConcertVolumeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchConcertVolumeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchConcertVolumeContent__ProtoDecoder.meta_volume;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchConcertVolumeContent.volume = ((Double) dataNode.get(interfaceC21252217zR)).doubleValue();
        }
        return switchConcertVolumeContent;
    }
}
