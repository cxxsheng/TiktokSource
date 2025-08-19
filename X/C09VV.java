package X;

import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VV {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureInviteContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureInviteContent linkMicAdventureInviteContent = new LinkMicAdventureMessage.LinkMicAdventureInviteContent();
        ((ReflectiveFlexDataNode) linkMicAdventureInviteContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder.meta_to_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureInviteContent.toUserId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder.meta_to_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureInviteContent.toOpenId = (String) dataNode.get(interfaceC21252217zR2);
        }
        return linkMicAdventureInviteContent;
    }
}
