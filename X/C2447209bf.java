package X;

import com.bytedance.android.livesdk.message.model.RedPacket__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2447209bf {
    public static InterfaceC21248117ym LIZIZ() {
        return RedPacket__ProtoDecoder.META;
    }

    public static C2447309bg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2447309bg c2447309bg = new C2447309bg();
        RedPacket__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RedPacket__ProtoDecoder.meta_red_packet_group_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2447309bg.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RedPacket__ProtoDecoder.meta_bonus_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2447309bg.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RedPacket__ProtoDecoder.meta_combo_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2447309bg.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RedPacket__ProtoDecoder.meta_bonus_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2447309bg.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RedPacket__ProtoDecoder.meta_count_down;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2447309bg.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RedPacket__ProtoDecoder.meta_rush_time;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2447309bg.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RedPacket__ProtoDecoder.meta_icon_url;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2447309bg.LJI = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RedPacket__ProtoDecoder.meta_disappear_time;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2447309bg.LJII = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RedPacket__ProtoDecoder.meta_owner;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c2447309bg.LJIIIIZZ = (C2452209cT) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = RedPacket__ProtoDecoder.meta_total_count_down;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c2447309bg.LJIIIZ = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = RedPacket__ProtoDecoder.meta_red_packet_source;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c2447309bg.LJIIJ = (String) dataNode.get(interfaceC21252217zR11);
        }
        return c2447309bg;
    }
}
