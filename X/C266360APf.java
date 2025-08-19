package X;

import com.bytedance.android.live.base.model.ShortTouchInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266360APf {
    public static InterfaceC21248117ym LIZIZ() {
        return ShortTouchInfo__ProtoDecoder.META;
    }

    public static C266370APg LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C266370APg c266370APg = new C266370APg();
        ShortTouchInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShortTouchInfo__ProtoDecoder.meta_img_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c266370APg.LJFF = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShortTouchInfo__ProtoDecoder.meta_short_touch_fallback_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c266370APg.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShortTouchInfo__ProtoDecoder.meta_animation_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c266370APg.LJIIIZ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShortTouchInfo__ProtoDecoder.meta_jump_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c266370APg.LJII = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ShortTouchInfo__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c266370APg.LJ = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ShortTouchInfo__ProtoDecoder.meta_container_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c266370APg.LIZJ = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ShortTouchInfo__ProtoDecoder.meta_accessible_name;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c266370APg.LJIIL = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ShortTouchInfo__ProtoDecoder.meta_show_animation;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c266370APg.LJIIIIZZ = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ShortTouchInfo__ProtoDecoder.meta_img_layers;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c266370APg.LJI = (C0AOY) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ShortTouchInfo__ProtoDecoder.meta_animation_quota;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c266370APg.LJIIJ = ((Integer) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = ShortTouchInfo__ProtoDecoder.meta_short_touch_url;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c266370APg.LIZ = (String) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = ShortTouchInfo__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c266370APg.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = ShortTouchInfo__ProtoDecoder.meta_sub_item_list;
        if (dataNode.contains(interfaceC21252217zR13)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR13);
        } else {
            if (c266370APg.LJIIJJI == null) {
                arrayList = new ArrayList<>();
            }
            return c266370APg;
        }
        c266370APg.LJIIJJI = arrayList;
        return c266370APg;
    }
}
