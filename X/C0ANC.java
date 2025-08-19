package X;

import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANC {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamTaskInfo__ProtoDecoder.META;
    }

    public static C0AND LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AND c0and = new C0AND();
        TeamTaskInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TeamTaskInfo__ProtoDecoder.meta_target_user_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0and.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TeamTaskInfo__ProtoDecoder.meta_finish_user_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0and.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TeamTaskInfo__ProtoDecoder.meta_result;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0and.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TeamTaskInfo__ProtoDecoder.meta_reward;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0and.LIZLLL = (C0ANF) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TeamTaskInfo__ProtoDecoder.meta_ratio;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0and.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TeamTaskInfo__ProtoDecoder.meta_role;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0and.LJFF = ((Integer) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        return c0and;
    }
}
