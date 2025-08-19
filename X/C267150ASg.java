package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.relay.model.FreeCellData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267150ASg {
    public static C267160ASh LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C267160ASh c267160ASh = new C267160ASh();
        FreeCellData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FreeCellData__ProtoDecoder.meta_time_end_ms;
        if (dataNode.contains(interfaceC21252217zR)) {
            c267160ASh.LJFF = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FreeCellData__ProtoDecoder.meta_contribute_most_coins;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c267160ASh.LJIIJ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FreeCellData__ProtoDecoder.meta_time_freeze_end_ms;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c267160ASh.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FreeCellData__ProtoDecoder.meta_contribute_most_user;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c267160ASh.LJIIIZ = (User) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FreeCellData__ProtoDecoder.meta_index_in_day_ranklist;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c267160ASh.LJIIL = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FreeCellData__ProtoDecoder.meta_time_start_ms;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c267160ASh.LIZJ = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FreeCellData__ProtoDecoder.meta_time_double_end_ms;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c267160ASh.LJ = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = FreeCellData__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c267160ASh.LIZ = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = FreeCellData__ProtoDecoder.meta_time_now_ms;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c267160ASh.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = FreeCellData__ProtoDecoder.meta_free_cell_length;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c267160ASh.LJI = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = FreeCellData__ProtoDecoder.meta_distance_from_previous_one;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c267160ASh.LJIIJJI = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = FreeCellData__ProtoDecoder.meta_is_double;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c267160ASh.LJIIIIZZ = ((Boolean) dataNode.get(interfaceC21252217zR12)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = FreeCellData__ProtoDecoder.meta_is_freeze;
        if (dataNode.contains(interfaceC21252217zR13)) {
            c267160ASh.LJII = ((Boolean) dataNode.get(interfaceC21252217zR13)).booleanValue();
        }
        return c267160ASh;
    }
}
