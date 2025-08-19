package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGrade__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266300AOz {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleStarActivityGrade__ProtoDecoder.META;
    }

    public static C0AP0 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AP0 c0ap0 = new C0AP0();
        BattleStarActivityGrade__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleStarActivityGrade__ProtoDecoder.meta_grade;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ap0.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleStarActivityGrade__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ap0.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleStarActivityGrade__ProtoDecoder.meta_star_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ap0.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattleStarActivityGrade__ProtoDecoder.meta_target_star_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ap0.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BattleStarActivityGrade__ProtoDecoder.meta_star_activity_grade_medal;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0ap0.LJ = (C0AP2) dataNode.get(interfaceC21252217zR5);
        }
        return c0ap0;
    }
}
