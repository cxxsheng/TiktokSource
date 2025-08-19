package X;

import com.bytedance.android.live.base.model.PanelWidget;
import com.bytedance.android.live.base.model.PanelWidget__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261930A8e {
    public static InterfaceC21248117ym LIZIZ() {
        return PanelWidget__ProtoDecoder.META;
    }

    public static PanelWidget LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PanelWidget panelWidget = new PanelWidget();
        PanelWidget__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PanelWidget__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            panelWidget.id = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PanelWidget__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            panelWidget.name = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = PanelWidget__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR3)) {
            panelWidget.title = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = PanelWidget__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            panelWidget.type = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = PanelWidget__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR5)) {
            panelWidget.scheme = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = PanelWidget__ProtoDecoder.meta_image_url;
        if (dataNode.contains(interfaceC21252217zR6)) {
            panelWidget.imageUrl = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = PanelWidget__ProtoDecoder.meta_image_fallback_url;
        if (dataNode.contains(interfaceC21252217zR7)) {
            panelWidget.imageFallbackUrl = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = PanelWidget__ProtoDecoder.meta_is_gray;
        if (dataNode.contains(interfaceC21252217zR8)) {
            panelWidget.isGray = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = PanelWidget__ProtoDecoder.meta_toast;
        if (dataNode.contains(interfaceC21252217zR9)) {
            panelWidget.toast = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = PanelWidget__ProtoDecoder.meta_show_type;
        if (dataNode.contains(interfaceC21252217zR10)) {
            panelWidget.showType = ((Integer) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = PanelWidget__ProtoDecoder.meta_payload;
        if (dataNode.contains(interfaceC21252217zR11)) {
            panelWidget.payload = (String) dataNode.get(interfaceC21252217zR11);
        }
        return panelWidget;
    }
}
