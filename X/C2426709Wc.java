package X;

import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightFinishContent;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightMessage;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2426709Wc {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicTeamFightMessage__ProtoDecoder.META;
    }

    public static LinkMicTeamFightMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicTeamFightMessage linkMicTeamFightMessage = new LinkMicTeamFightMessage();
        ((ReflectiveFlexDataNode) linkMicTeamFightMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicTeamFightMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicTeamFightMessage__ProtoDecoder.meta_msg_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicTeamFightMessage.msgType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicTeamFightMessage__ProtoDecoder.meta_teamfight_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicTeamFightMessage.teamFightInfo = (LinkMicTeamFightInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicTeamFightMessage__ProtoDecoder.meta_finish_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicTeamFightMessage.finishContent = (LinkMicTeamFightFinishContent) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicTeamFightMessage__ProtoDecoder.meta_create_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicTeamFightMessage.createContent = (LinkMicTeamFightMessage.LinkMicTeamFightCreateContent) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicTeamFightMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicTeamFightMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return linkMicTeamFightMessage;
    }
}
