package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2451609cN {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.META;
    }

    public static LinkMicAdventureMessage.LinkMicAdventureFinishContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicAdventureMessage.LinkMicAdventureFinishContent linkMicAdventureFinishContent = new LinkMicAdventureMessage.LinkMicAdventureFinishContent();
        ((ReflectiveFlexDataNode) linkMicAdventureFinishContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.meta_play_mode_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicAdventureFinishContent.adventurePlayModeInfo = (AdventurePlayModeInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicAdventureFinishContent.duration = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.meta_pair_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicAdventureFinishContent.pairCount = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.meta_audience_join;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicAdventureFinishContent.audienceJoinCount = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.meta_operator_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicAdventureFinishContent.operatorId = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicAdventureMessage_LinkMicAdventureFinishContent__ProtoDecoder.meta_operator_open_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicAdventureFinishContent.operatorOpenId = (String) dataNode.get(interfaceC21252217zR6);
        }
        return linkMicAdventureFinishContent;
    }
}
