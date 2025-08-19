package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2432309Yg {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureCallReplyContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureCallReplyContent linkMicAdventureCallReplyContent = new LinkMicAdventureMessage.LinkMicAdventureCallReplyContent();
        ((ReflectiveFlexDataNode) linkMicAdventureCallReplyContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureCallReplyContent.toUserId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureCallReplyContent.callReplayStatus = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.meta_pair_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicAdventureCallReplyContent.pairInfo = (AdventurePairInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.meta_next_call_time;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicAdventureCallReplyContent.nextCallTime = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.meta_inviter_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicAdventureCallReplyContent.inviterRtcExtInfo = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.meta_inviter_live_core_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicAdventureCallReplyContent.inviterLiveCoreInfo = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicAdventureCallReplyContent.toOpenId = (String) dataNode.get(interfaceC21252217zR7);
        }
        return linkMicAdventureCallReplyContent;
    }
}
