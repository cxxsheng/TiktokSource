package X;

import com.bytedance.android.live.base.model.ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOV {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.META;
    }

    public static C0AOW LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AOW c0aow = new C0AOW();
        ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0aow.LJ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.meta_radius;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0aow.LJFF = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0aow.LIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.meta_y;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0aow.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.meta_x;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0aow.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ShortTouchInfo_ShortTouchImageLayers_Layer__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0aow.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        return c0aow;
    }
}
