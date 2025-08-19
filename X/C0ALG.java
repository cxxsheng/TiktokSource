package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleStarActivityGradeMedal__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALG {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleStarActivityGradeMedal__ProtoDecoder.META;
    }

    public static C0ALH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ALH c0alh = new C0ALH();
        BattleStarActivityGradeMedal__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleStarActivityGradeMedal__ProtoDecoder.meta_grade_medal;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0alh.LIZ = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleStarActivityGradeMedal__ProtoDecoder.meta_level_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0alh.LIZIZ = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        return c0alh;
    }
}
