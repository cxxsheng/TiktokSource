package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattleInviteMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465509ec {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleInviteMessage__ProtoDecoder.META;
    }

    public static LinkMicBattleInviteMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleInviteMessage linkMicBattleInviteMessage = new LinkMicBattleInviteMessage();
        ((ReflectiveFlexDataNode) linkMicBattleInviteMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleInviteMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleInviteMessage__ProtoDecoder.meta_invite_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleInviteMessage.inviteType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleInviteMessage__ProtoDecoder.meta_channel_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicBattleInviteMessage.channelId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicBattleInviteMessage__ProtoDecoder.meta_invite_uid;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicBattleInviteMessage.inviteUid = ((Long) dataNode.get(interfaceC21252217zR3)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicBattleInviteMessage__ProtoDecoder.meta_invite_open_uid;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicBattleInviteMessage.inviteOpenUid = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicBattleInviteMessage__ProtoDecoder.meta_battle_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicBattleInviteMessage.battleId = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicBattleInviteMessage__ProtoDecoder.meta_multiple_again_prompts;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicBattleInviteMessage.prompts = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicBattleInviteMessage__ProtoDecoder.meta_sign_extra;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicBattleInviteMessage.signExtra = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = LinkMicBattleInviteMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            linkMicBattleInviteMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR8);
        }
        return linkMicBattleInviteMessage;
    }
}
