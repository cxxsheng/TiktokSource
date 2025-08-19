package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleConsecutiveRecordInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AP5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AP5 {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleConsecutiveRecordInfo__ProtoDecoder.META;
    }

    public static C0AP6 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AP6 c0ap6 = new C0AP6();
        BattleConsecutiveRecordInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleConsecutiveRecordInfo__ProtoDecoder.meta_battle_result_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ap6.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleConsecutiveRecordInfo__ProtoDecoder.meta_consecutive_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ap6.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c0ap6;
    }
}
