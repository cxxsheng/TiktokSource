package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ImageModel_Content__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQX {
    public static InterfaceC21248117ym LIZIZ() {
        return ImageModel_Content__ProtoDecoder.META;
    }

    public static ImageModel.Content LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ImageModel.Content content = new ImageModel.Content();
        ((ReflectiveFlexDataNode) content.getDataNode()).setupFieldValueMapFrom(dataNode);
        ImageModel_Content__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ImageModel_Content__ProtoDecoder.meta_font_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            content.fontColor = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ImageModel_Content__ProtoDecoder.meta_alternative_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            content.accessibilityText = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ImageModel_Content__ProtoDecoder.meta_level;
        if (dataNode.contains(interfaceC21252217zR3)) {
            content.level = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ImageModel_Content__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            content.name = (String) dataNode.get(interfaceC21252217zR4);
        }
        return content;
    }
}
