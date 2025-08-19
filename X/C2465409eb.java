package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattleRejectMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBattleRejectMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465409eb {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattleRejectMessage__ProtoDecoder.META;
    }

    public static LinkMicBattleRejectMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBattleRejectMessage linkMicBattleRejectMessage = new LinkMicBattleRejectMessage();
        ((ReflectiveFlexDataNode) linkMicBattleRejectMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBattleRejectMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBattleRejectMessage__ProtoDecoder.meta_channel_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkMicBattleRejectMessage.channelId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkMicBattleRejectMessage__ProtoDecoder.meta_battle_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkMicBattleRejectMessage.battleId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkMicBattleRejectMessage__ProtoDecoder.meta_reject_uid;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkMicBattleRejectMessage.rejectUid = ((Long) dataNode.get(interfaceC21252217zR3)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkMicBattleRejectMessage__ProtoDecoder.meta_multiple_again_prompts;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkMicBattleRejectMessage.prompt = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkMicBattleRejectMessage__ProtoDecoder.meta_invite_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkMicBattleRejectMessage.inviteType = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkMicBattleRejectMessage__ProtoDecoder.meta_reject_open_uid;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkMicBattleRejectMessage.rejectOpenUid = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LinkMicBattleRejectMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            linkMicBattleRejectMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return linkMicBattleRejectMessage;
    }
}
