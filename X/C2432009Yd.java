package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2432009Yd {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureReplyContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureReplyContent linkMicAdventureReplyContent = new LinkMicAdventureMessage.LinkMicAdventureReplyContent();
        ((ReflectiveFlexDataNode) linkMicAdventureReplyContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureReplyContent.toUserId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureReplyContent.replayStatus = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder.meta_pair_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicAdventureReplyContent.pairInfo = (AdventurePairInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder.meta_invite_source;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicAdventureReplyContent.inviteSource = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicAdventureReplyContent.toOpenId = (String) dataNode.get(interfaceC21252217zR5);
        }
        return linkMicAdventureReplyContent;
    }
}
