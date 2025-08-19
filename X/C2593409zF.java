package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchFullSongStatusContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2593409zF {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchFullSongStatusContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchFullSongStatusContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchFullSongStatusContent switchFullSongStatusContent = new LinkMicBigEventMessage.SwitchFullSongStatusContent();
        ((ReflectiveFlexDataNode) switchFullSongStatusContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchFullSongStatusContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchFullSongStatusContent__ProtoDecoder.meta_to_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchFullSongStatusContent.to_status = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return switchFullSongStatusContent;
    }
}
