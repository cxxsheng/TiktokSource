package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleMode_StealTowerData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANQ {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleMode_StealTowerData__ProtoDecoder.META;
    }

    public static C0ANR LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANR c0anr = new C0ANR();
        BattleMode_StealTowerData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleMode_StealTowerData__ProtoDecoder.meta_start_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0anr.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleMode_StealTowerData__ProtoDecoder.meta_finish_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0anr.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleMode_StealTowerData__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0anr.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattleMode_StealTowerData__ProtoDecoder.meta_open_score;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0anr.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BattleMode_StealTowerData__ProtoDecoder.meta_target_score;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0anr.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BattleMode_StealTowerData__ProtoDecoder.meta_attacker_id;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0anr.LJFF = ((Long) dataNode.get(interfaceC21252217zR6)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = BattleMode_StealTowerData__ProtoDecoder.meta_finish;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0anr.LJI = ((Boolean) dataNode.get(interfaceC21252217zR7)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = BattleMode_StealTowerData__ProtoDecoder.meta_win;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0anr.LJII = ((Long) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = BattleMode_StealTowerData__ProtoDecoder.meta_trigger_time;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0anr.LJIIIIZZ = ((Long) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = BattleMode_StealTowerData__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c0anr.LJIIIZ = ((Long) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        return c0anr;
    }
}
