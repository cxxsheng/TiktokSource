package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeMedal__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AP1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AP1 {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleStarActivityGradeMedal__ProtoDecoder.META;
    }

    public static C0AP2 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AP2 c0ap2 = new C0AP2();
        BattleStarActivityGradeMedal__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleStarActivityGradeMedal__ProtoDecoder.meta_grade_medal;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ap2.LIZ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleStarActivityGradeMedal__ProtoDecoder.meta_level_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ap2.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c0ap2;
    }
}
