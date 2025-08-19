package X;

import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskPeriodConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMW {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamTaskPeriodConfig__ProtoDecoder.META;
    }

    public static C0AMX LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AMX c0amx = new C0AMX();
        TeamTaskPeriodConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TeamTaskPeriodConfig__ProtoDecoder.meta_begin_second_relative_battle_finish;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0amx.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TeamTaskPeriodConfig__ProtoDecoder.meta_end_second_relative_battle_finish;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0amx.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c0amx;
    }
}
