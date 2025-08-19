package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleMode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANO {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleMode__ProtoDecoder.META;
    }

    public static C0ANP LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ANP c0anp = new C0ANP();
        BattleMode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleMode__ProtoDecoder.meta_mode;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0anp.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleMode__ProtoDecoder.meta_steal_tower_data;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0anp.LIZIZ = (C0ANR) dataNode.get(interfaceC21252217zR2);
        }
        return c0anp;
    }
}
