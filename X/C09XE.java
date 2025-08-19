package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XE {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent linkMicAdventurePlayModeInfoChangeContent = new LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent();
        ((ReflectiveFlexDataNode) linkMicAdventurePlayModeInfoChangeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventurePlayModeInfoChangeContent__ProtoDecoder.meta_play_mode_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventurePlayModeInfoChangeContent.adventurePlayModeInfo = (AdventurePlayModeInfo) dataNode.get(interfaceC21252217zR);
        }
        return linkMicAdventurePlayModeInfoChangeContent;
    }
}
