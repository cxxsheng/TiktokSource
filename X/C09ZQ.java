package X;

import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.message.model.GuestBattleScoreMessage;
import com.bytedance.android.livesdk.message.model.GuestBattleScoreMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ZQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZQ {
    public static InterfaceC21248117ym LIZIZ() {
        return GuestBattleScoreMessage__ProtoDecoder.META;
    }

    public static GuestBattleScoreMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GuestBattleScoreMessage guestBattleScoreMessage = new GuestBattleScoreMessage();
        ((ReflectiveFlexDataNode) guestBattleScoreMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        GuestBattleScoreMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GuestBattleScoreMessage__ProtoDecoder.meta_battle_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            guestBattleScoreMessage.battleInfo = (GuestBattleInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GuestBattleScoreMessage__ProtoDecoder.meta_crown_upgrade;
        if (dataNode.contains(interfaceC21252217zR2)) {
            guestBattleScoreMessage.crownUpgrade = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GuestBattleScoreMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            guestBattleScoreMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return guestBattleScoreMessage;
    }
}
