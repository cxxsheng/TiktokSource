package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleRecord__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AP7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AP7 {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleRecord__ProtoDecoder.META;
    }

    public static C0AP8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AP8 c0ap8 = new C0AP8();
        BattleRecord__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleRecord__ProtoDecoder.meta_user_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ap8.LIZ = (C0AP4) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleRecord__ProtoDecoder.meta_battle_start_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ap8.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleRecord__ProtoDecoder.meta_rival_living_room_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ap8.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattleRecord__ProtoDecoder.meta_battle_result_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ap8.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BattleRecord__ProtoDecoder.meta_own_historic_room_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0ap8.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BattleRecord__ProtoDecoder.meta_channel_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0ap8.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = BattleRecord__ProtoDecoder.meta_match_type;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0ap8.LJI = ((Long) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = BattleRecord__ProtoDecoder.meta_rival_open_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0ap8.LJII = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = BattleRecord__ProtoDecoder.meta_rival_living_room;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0ap8.LJIIIIZZ = (Room) dataNode.get(interfaceC21252217zR9);
        }
        return c0ap8;
    }
}
