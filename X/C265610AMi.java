package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265610AMi {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleStarActivityGradeChange__ProtoDecoder.META;
    }

    public static C265620AMj LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265620AMj c265620AMj = new C265620AMj();
        BattleStarActivityGradeChange__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleStarActivityGradeChange__ProtoDecoder.meta_star;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265620AMj.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleStarActivityGradeChange__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265620AMj.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c265620AMj;
    }
}
