package X;

import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.message.model.GuestBattleMessage;
import com.bytedance.android.livesdk.message.model.GuestBattleMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ZP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZP {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleMessage__ProtoDecoder.META;
    }

    public static GuestBattleMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleMessage guestBattleMessage = new GuestBattleMessage();
        ((ReflectiveFlexDataNode) guestBattleMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleMessage__ProtoDecoder.meta_msg_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleMessage.msgType = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleMessage__ProtoDecoder.meta_finish_toast;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guestBattleMessage.finishToast = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuestBattleMessage__ProtoDecoder.meta_battle_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            guestBattleMessage.battleInfo = (GuestBattleInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GuestBattleMessage__ProtoDecoder.meta_update_content;
        if (dataNode.contains(interfaceC21252217zR4)) {
            guestBattleMessage.updateContent = (GuestBattleMessage.GuestBattleUpdateContent) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GuestBattleMessage__ProtoDecoder.meta_finish_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            guestBattleMessage.finishContent = (GuestBattleMessage.GuestBattleFinishContent) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GuestBattleMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            guestBattleMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return guestBattleMessage;
    }
}
