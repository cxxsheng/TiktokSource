package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.tab.TabItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APG {
    public static InterfaceC21248117ym LIZIZ() {
        return TabItem__ProtoDecoder.META;
    }

    public static C0APH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0APH c0aph = new C0APH();
        TabItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TabItem__ProtoDecoder.meta_inter_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0aph.LJIIIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TabItem__ProtoDecoder.meta_event;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0aph.LJFF = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TabItem__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0aph.LIZ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TabItem__ProtoDecoder.meta_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0aph.LIZIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TabItem__ProtoDecoder.meta_enable_draw_stream;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0aph.LJIIIIZZ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TabItem__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0aph.LIZJ = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = TabItem__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0aph.LJIIJ = (ImageModel) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = TabItem__ProtoDecoder.meta_umeng_event;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0aph.LJ = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = TabItem__ProtoDecoder.meta_style;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0aph.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = TabItem__ProtoDecoder.meta_xigua_old_tab_data;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c0aph.LJIIJJI = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = TabItem__ProtoDecoder.meta_enable_dislike;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c0aph.LJII = ((Long) dataNode.get(interfaceC21252217zR11)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = TabItem__ProtoDecoder.meta_umeng_source;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c0aph.LJI = ((Long) dataNode.get(interfaceC21252217zR12)).longValue();
        }
        return c0aph;
    }
}
