package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APB {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleRivalTag__ProtoDecoder.META;
    }

    public static C0APC LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0APC c0apc = new C0APC();
        BattleRivalTag__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleRivalTag__ProtoDecoder.meta_bg_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0apc.LIZ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleRivalTag__ProtoDecoder.meta_icon_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0apc.LIZIZ = (ImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleRivalTag__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0apc.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattleRivalTag__ProtoDecoder.meta_font_color;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0apc.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c0apc;
    }
}
