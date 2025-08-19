package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09XC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09XC {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent linkMicAdventurePairInfoChangeContent = new LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent();
        ((ReflectiveFlexDataNode) linkMicAdventurePairInfoChangeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder.meta_pair_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventurePairInfoChangeContent.pairInfo = (AdventurePairInfo) dataNode.get(interfaceC21252217zR);
        }
        return linkMicAdventurePairInfoChangeContent;
    }
}
