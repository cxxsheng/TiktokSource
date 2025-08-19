package X;

import com.bytedance.android.livesdk.message.model.GameInviteMessage_InvitationSwitch__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2478909gm {
    public static InterfaceC21248117ym LIZIZ() {
        return GameInviteMessage_InvitationSwitch__ProtoDecoder.META;
    }

    public static C2479009gn LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2479009gn c2479009gn = new C2479009gn();
        GameInviteMessage_InvitationSwitch__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2479009gn.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_game_kind;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2479009gn.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_game_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2479009gn.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_play_kind;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2479009gn.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2479009gn.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_message;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2479009gn.LJFF = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_extra_base;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2479009gn.LJI = (C2425109Vm) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_extra_for_open;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2479009gn.LJII = (C2425309Vo) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = GameInviteMessage_InvitationSwitch__ProtoDecoder.meta_id_str;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2479009gn.LJIIIIZZ = (String) dataNode.get(interfaceC21252217zR9);
        }
        return c2479009gn;
    }
}
