package X;

import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2422709Uo {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage linkMicAdventureMessage = new LinkMicAdventureMessage();
        ((ReflectiveFlexDataNode) linkMicAdventureMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage__ProtoDecoder.meta_msg_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureMessage.msgType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage__ProtoDecoder.meta_start_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureMessage.startContent = (LinkMicAdventureMessage.LinkMicAdventureStartContent) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage__ProtoDecoder.meta_finish_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicAdventureMessage.finishContent = (LinkMicAdventureMessage.LinkMicAdventureFinishContent) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicAdventureMessage__ProtoDecoder.meta_play_mode_info_change;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicAdventureMessage.playModeInfoChange = (LinkMicAdventureMessage.LinkMicAdventurePlayModeInfoChangeContent) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicAdventureMessage__ProtoDecoder.meta_invite_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicAdventureMessage.inviteContent = (LinkMicAdventureMessage.LinkMicAdventureInviteContent) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicAdventureMessage__ProtoDecoder.meta_reply_content;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicAdventureMessage.replyContent = (LinkMicAdventureMessage.LinkMicAdventureReplyContent) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicAdventureMessage__ProtoDecoder.meta_card_content;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicAdventureMessage.cardContent = (LinkMicAdventureMessage.LinkMicAdventureCardContent) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkMicAdventureMessage__ProtoDecoder.meta_call_invite_content;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkMicAdventureMessage.callInviteContent = (LinkMicAdventureMessage.LinkMicAdventureCallInviteContent) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = LinkMicAdventureMessage__ProtoDecoder.meta_call_reply_content;
        if (dataNode.contains(interfaceC21252217zR9)) {
            linkMicAdventureMessage.callReplyContent = (LinkMicAdventureMessage.LinkMicAdventureCallReplyContent) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = LinkMicAdventureMessage__ProtoDecoder.meta_pair_info_change;
        if (dataNode.contains(interfaceC21252217zR10)) {
            linkMicAdventureMessage.pairInfoChange = (LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = LinkMicAdventureMessage__ProtoDecoder.meta_pair_finish_content;
        if (dataNode.contains(interfaceC21252217zR11)) {
            linkMicAdventureMessage.pairFinishContent = (LinkMicAdventureMessage.LinkMicAdventurePairFinishContent) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = LinkMicAdventureMessage__ProtoDecoder.meta_call_cancel_content;
        if (dataNode.contains(interfaceC21252217zR12)) {
            linkMicAdventureMessage.callCancelContent = (LinkMicAdventureMessage.LinkMicAdventureCallCancelContent) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = LinkMicAdventureMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR13)) {
            linkMicAdventureMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR13);
        }
        return linkMicAdventureMessage;
    }
}
