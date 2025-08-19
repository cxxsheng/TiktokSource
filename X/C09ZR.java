package X;

import com.bytedance.android.livesdk.message.model.LinkMicTeamFightFinishContent;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightFinishContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ZR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZR {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicTeamFightFinishContent__ProtoDecoder.META;
    }

    public static LinkMicTeamFightFinishContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicTeamFightFinishContent linkMicTeamFightFinishContent = new LinkMicTeamFightFinishContent();
        ((ReflectiveFlexDataNode) linkMicTeamFightFinishContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicTeamFightFinishContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicTeamFightFinishContent__ProtoDecoder.meta_finish_toast;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicTeamFightFinishContent.finishToast = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicTeamFightFinishContent__ProtoDecoder.meta_guest_finish_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicTeamFightFinishContent.guestFinishToast = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicTeamFightFinishContent__ProtoDecoder.meta_reason;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicTeamFightFinishContent.finishReason = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicTeamFightFinishContent__ProtoDecoder.meta_finish_room_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicTeamFightFinishContent.finishRoomId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicTeamFightFinishContent__ProtoDecoder.meta_finish_user_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicTeamFightFinishContent.finishUserId = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicTeamFightFinishContent__ProtoDecoder.meta_finish_open_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicTeamFightFinishContent.finishOpenId = (String) dataNode.get(interfaceC21252217zR6);
        }
        return linkMicTeamFightFinishContent;
    }
}
