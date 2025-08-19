package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2594309zO {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.SwitchAvatarActionContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.SwitchAvatarActionContent switchAvatarActionContent = new LinkMicBigEventMessage.SwitchAvatarActionContent();
        ((ReflectiveFlexDataNode) switchAvatarActionContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder.meta_avatar_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            switchAvatarActionContent.avatarId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            switchAvatarActionContent.avatarActionType = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder.meta_single_action_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            switchAvatarActionContent.singleActionId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicBigEventMessage_SwitchAvatarActionContent__ProtoDecoder.meta_loop_action_index;
        if (dataNode.contains(interfaceC21252217zR4)) {
            switchAvatarActionContent.loopActionIndex = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        return switchAvatarActionContent;
    }
}
