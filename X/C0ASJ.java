package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorBattleUserSettings__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASJ {
    public static C0ASK LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASK c0ask = new C0ASK();
        AnchorBattleUserSettings__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorBattleUserSettings__ProtoDecoder.meta_accept_not_follower_invite;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ask.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorBattleUserSettings__ProtoDecoder.meta_accept_friend_invite;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ask.LIZJ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorBattleUserSettings__ProtoDecoder.meta_allow_gift_to_other_anchors;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ask.LJ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AnchorBattleUserSettings__ProtoDecoder.meta_is_turn_on;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ask.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AnchorBattleUserSettings__ProtoDecoder.meta_accept_hourly_rank_invite;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0ask.LIZLLL = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AnchorBattleUserSettings__ProtoDecoder.meta_accept_popularity_rank_invite;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0ask.LJFF = ((Boolean) dataNode.get(interfaceC21252217zR6)).booleanValue();
        }
        return c0ask;
    }
}
