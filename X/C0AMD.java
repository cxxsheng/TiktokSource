package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMD {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleOperationalPlay__ProtoDecoder.META;
    }

    public static C0AME LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AME c0ame = new C0AME();
        BattleOperationalPlay__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleOperationalPlay__ProtoDecoder.meta_operational_play_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ame.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleOperationalPlay__ProtoDecoder.meta_multiple_matches_3;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ame.LIZIZ = (C0AMC) dataNode.get(interfaceC21252217zR2);
        }
        return c0ame;
    }
}
