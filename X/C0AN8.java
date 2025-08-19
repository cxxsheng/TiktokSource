package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BattleTitleConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AN8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AN8 {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleTitleConfig__ProtoDecoder.META;
    }

    public static C0AN9 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AN9 c0an9 = new C0AN9();
        BattleTitleConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleTitleConfig__ProtoDecoder.meta_new_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0an9.LIZ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BattleTitleConfig__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0an9.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BattleTitleConfig__ProtoDecoder.meta_scheme;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0an9.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BattleTitleConfig__ProtoDecoder.meta_hotsoon_scheme;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0an9.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c0an9;
    }
}
