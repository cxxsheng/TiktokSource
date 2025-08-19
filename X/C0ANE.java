package X;

import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskReward__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANE {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamTaskReward__ProtoDecoder.META;
    }

    public static C0ANF LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANF c0anf = new C0ANF();
        TeamTaskReward__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TeamTaskReward__ProtoDecoder.meta_begin_second_relative_battle_finish;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0anf.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TeamTaskReward__ProtoDecoder.meta_end_second_relative_battle_finish;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0anf.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TeamTaskReward__ProtoDecoder.meta_reward_score;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0anf.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return c0anf;
    }
}
