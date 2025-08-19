package X;

import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.live.base.model.ShortTouchArea__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266350APe {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTouchArea__ProtoDecoder.META;
    }

    public static ShortTouchArea LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShortTouchArea shortTouchArea = new ShortTouchArea();
        ShortTouchArea__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTouchArea__ProtoDecoder.meta_enhanced_touch;
        if (dataNode.contains(interfaceC21252217zR)) {
            shortTouchArea.LJIIJJI = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTouchArea__ProtoDecoder.meta_short_touch_big_card;
        if (dataNode.contains(interfaceC21252217zR2)) {
            shortTouchArea.LJI = (C266340APd) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShortTouchArea__ProtoDecoder.meta_min_webcast_sdk_version;
        if (dataNode.contains(interfaceC21252217zR3)) {
            shortTouchArea.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShortTouchArea__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            shortTouchArea.LJIIJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ShortTouchArea__ProtoDecoder.meta_bubble_params;
        if (dataNode.contains(interfaceC21252217zR5)) {
            shortTouchArea.LJIIIZ = (C0ALD) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ShortTouchArea__ProtoDecoder.meta_dynamic_priority;
        if (dataNode.contains(interfaceC21252217zR6)) {
            shortTouchArea.LJIIL = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ShortTouchArea__ProtoDecoder.meta_short_touch_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            shortTouchArea.LJFF = (C266370APg) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ShortTouchArea__ProtoDecoder.meta_container_payload;
        if (dataNode.contains(interfaceC21252217zR8)) {
            shortTouchArea.LJII = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ShortTouchArea__ProtoDecoder.meta_hide_mode;
        if (dataNode.contains(interfaceC21252217zR9)) {
            shortTouchArea.hideMode = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ShortTouchArea__ProtoDecoder.meta_priority;
        if (dataNode.contains(interfaceC21252217zR10)) {
            shortTouchArea.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = ShortTouchArea__ProtoDecoder.meta_load_type;
        if (dataNode.contains(interfaceC21252217zR11)) {
            shortTouchArea.LJIIIIZZ = ((Integer) dataNode.get(interfaceC21252217zR11)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = ShortTouchArea__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR12)) {
            shortTouchArea.LIZ = ((Integer) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = ShortTouchArea__ProtoDecoder.meta_short_touch_type;
        if (dataNode.contains(interfaceC21252217zR13)) {
            shortTouchArea.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR13)).intValue();
        }
        return shortTouchArea;
    }
}
