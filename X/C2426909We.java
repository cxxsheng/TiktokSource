package X;

import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightScoreMessage;
import com.bytedance.android.livesdk.message.model.LinkMicTeamFightScoreMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2426909We {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicTeamFightScoreMessage__ProtoDecoder.META;
    }

    public static LinkMicTeamFightScoreMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicTeamFightScoreMessage linkMicTeamFightScoreMessage = new LinkMicTeamFightScoreMessage();
        ((ReflectiveFlexDataNode) linkMicTeamFightScoreMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicTeamFightScoreMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicTeamFightScoreMessage__ProtoDecoder.meta_teamfight_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicTeamFightScoreMessage.teamFightInfo = (LinkMicTeamFightInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicTeamFightScoreMessage__ProtoDecoder.meta_quick_interact;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicTeamFightScoreMessage.quickInteract = (LinkMicQuickInteract) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicTeamFightScoreMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicTeamFightScoreMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return linkMicTeamFightScoreMessage;
    }
}
