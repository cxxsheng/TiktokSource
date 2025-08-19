package X;

import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2432109Ye {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureCallCancelContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureCallCancelContent linkMicAdventureCallCancelContent = new LinkMicAdventureMessage.LinkMicAdventureCallCancelContent();
        ((ReflectiveFlexDataNode) linkMicAdventureCallCancelContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder.meta_invitee_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureCallCancelContent.inviteeUserId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder.meta_pair_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureCallCancelContent.pairId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder.meta_pair_id_str;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicAdventureCallCancelContent.pairIdStr = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder.meta_invitee_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicAdventureCallCancelContent.inviteeOpenId = (String) dataNode.get(interfaceC21252217zR4);
        }
        return linkMicAdventureCallCancelContent;
    }
}
