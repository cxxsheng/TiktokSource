package X;

import com.bytedance.android.live.base.model.feed.WidgetGuide;
import com.bytedance.android.live.base.model.feed.WidgetGuide__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AHK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHK {
    public static InterfaceC21248117ym LIZIZ() {
        return WidgetGuide__ProtoDecoder.META;
    }

    public static WidgetGuide LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        WidgetGuide widgetGuide = new WidgetGuide();
        WidgetGuide__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WidgetGuide__ProtoDecoder.meta_guide_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            widgetGuide.guideText = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WidgetGuide__ProtoDecoder.meta_guide_text_tag;
        if (dataNode.contains(interfaceC21252217zR2)) {
            widgetGuide.guideTextTag = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = WidgetGuide__ProtoDecoder.meta_is_anchor;
        if (dataNode.contains(interfaceC21252217zR3)) {
            widgetGuide.isAnchor = (Boolean) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = WidgetGuide__ProtoDecoder.meta_button_schema_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            widgetGuide.buttonSchemaUrl = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = WidgetGuide__ProtoDecoder.meta_button_type;
        if (dataNode.contains(interfaceC21252217zR5)) {
            widgetGuide.buttonType = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = WidgetGuide__ProtoDecoder.meta_button_text;
        if (dataNode.contains(interfaceC21252217zR6)) {
            widgetGuide.buttonText = (String) dataNode.get(interfaceC21252217zR6);
        }
        return widgetGuide;
    }
}
