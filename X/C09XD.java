package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XD {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventurePairFinishContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventurePairFinishContent linkMicAdventurePairFinishContent = new LinkMicAdventureMessage.LinkMicAdventurePairFinishContent();
        ((ReflectiveFlexDataNode) linkMicAdventurePairFinishContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder.meta_pair_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventurePairFinishContent.pairInfo = (AdventurePairInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventurePairFinishContent.toast = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder.meta_finish_reason;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicAdventurePairFinishContent.finishReason = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return linkMicAdventurePairFinishContent;
    }
}
