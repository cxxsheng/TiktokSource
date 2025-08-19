package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.BorderInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXY {
    public static InterfaceC21248117ym LIZIZ() {
        return BorderInfo__ProtoDecoder.META;
    }

    public static C0AXZ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AXZ c0axz = new C0AXZ();
        BorderInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BorderInfo__ProtoDecoder.meta_thumb_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0axz.LIZJ = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BorderInfo__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0axz.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BorderInfo__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0axz.LIZ = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BorderInfo__ProtoDecoder.meta_dress_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0axz.LIZLLL = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c0axz;
    }
}
