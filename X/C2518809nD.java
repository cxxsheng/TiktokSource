package X;

import com.bytedance.android.livesdk.message.model.GameInviteMessage_GameInvite__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2518809nD {
    public static InterfaceC21248117ym LIZIZ() {
        return GameInviteMessage_GameInvite__ProtoDecoder.META;
    }

    public static C2518909nE LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2518909nE c2518909nE = new C2518909nE();
        GameInviteMessage_GameInvite__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameInviteMessage_GameInvite__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2518909nE.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameInviteMessage_GameInvite__ProtoDecoder.meta_id_str;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2518909nE.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameInviteMessage_GameInvite__ProtoDecoder.meta_kind;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2518909nE.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GameInviteMessage_GameInvite__ProtoDecoder.meta_create_time;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2518909nE.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GameInviteMessage_GameInvite__ProtoDecoder.meta_now_time;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2518909nE.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GameInviteMessage_GameInvite__ProtoDecoder.meta_expire_time;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2518909nE.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = GameInviteMessage_GameInvite__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2518909nE.LJI = ((Long) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = GameInviteMessage_GameInvite__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2518909nE.LJII = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        return c2518909nE;
    }
}
