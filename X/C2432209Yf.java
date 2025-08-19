package X;

import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2432209Yf {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureCallInviteContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureCallInviteContent linkMicAdventureCallInviteContent = new LinkMicAdventureMessage.LinkMicAdventureCallInviteContent();
        ((ReflectiveFlexDataNode) linkMicAdventureCallInviteContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureCallInviteContent.toUserId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder.meta_invite_timeout_duration_s;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureCallInviteContent.inviteTimeoutDurationInSecond = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder.meta_inviter_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicAdventureCallInviteContent.inviterId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicAdventureCallInviteContent.toOpenId = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder.meta_inviter_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicAdventureCallInviteContent.inviterOpenId = (String) dataNode.get(interfaceC21252217zR5);
        }
        return linkMicAdventureCallInviteContent;
    }
}
