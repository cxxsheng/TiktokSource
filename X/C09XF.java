package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XF {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureStartContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureStartContent linkMicAdventureStartContent = new LinkMicAdventureMessage.LinkMicAdventureStartContent();
        ((ReflectiveFlexDataNode) linkMicAdventureStartContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureStartContent__ProtoDecoder.meta_play_mode_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureStartContent.adventurePlayModeInfo = (AdventurePlayModeInfo) dataNode.get(interfaceC21252217zR);
        }
        return linkMicAdventureStartContent;
    }
}
