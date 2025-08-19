package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.TextEffect;
import com.bytedance.android.livesdk.message.model.TextEffect_Detail__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQM {
    public static InterfaceC21248117ym LIZIZ() {
        return TextEffect_Detail__ProtoDecoder.META;
    }

    public static TextEffect.Detail LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextEffect.Detail detail = new TextEffect.Detail();
        ((ReflectiveFlexDataNode) detail.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextEffect_Detail__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextEffect_Detail__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            detail.text = (Text) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextEffect_Detail__ProtoDecoder.meta_text_font_size;
        if (dataNode.contains(interfaceC21252217zR2)) {
            detail.textFontSize = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TextEffect_Detail__ProtoDecoder.meta_background;
        if (dataNode.contains(interfaceC21252217zR3)) {
            detail.background = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TextEffect_Detail__ProtoDecoder.meta_start;
        if (dataNode.contains(interfaceC21252217zR4)) {
            detail.start = ((Integer) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TextEffect_Detail__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR5)) {
            detail.duration = ((Integer) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TextEffect_Detail__ProtoDecoder.meta_x;
        if (dataNode.contains(interfaceC21252217zR6)) {
            detail.x = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = TextEffect_Detail__ProtoDecoder.meta_y;
        if (dataNode.contains(interfaceC21252217zR7)) {
            detail.y = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = TextEffect_Detail__ProtoDecoder.meta_width;
        if (dataNode.contains(interfaceC21252217zR8)) {
            detail.width = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = TextEffect_Detail__ProtoDecoder.meta_height;
        if (dataNode.contains(interfaceC21252217zR9)) {
            detail.height = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = TextEffect_Detail__ProtoDecoder.meta_shadow_dx;
        if (dataNode.contains(interfaceC21252217zR10)) {
            detail.shadowDx = ((Integer) dataNode.get(interfaceC21252217zR10)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR11 = TextEffect_Detail__ProtoDecoder.meta_shadow_dy;
        if (dataNode.contains(interfaceC21252217zR11)) {
            detail.shadowDy = ((Integer) dataNode.get(interfaceC21252217zR11)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR12 = TextEffect_Detail__ProtoDecoder.meta_shadow_radius;
        if (dataNode.contains(interfaceC21252217zR12)) {
            detail.shadowRadius = ((Integer) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = TextEffect_Detail__ProtoDecoder.meta_shadow_color;
        if (dataNode.contains(interfaceC21252217zR13)) {
            detail.shadowColor = (String) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = TextEffect_Detail__ProtoDecoder.meta_stroke_color;
        if (dataNode.contains(interfaceC21252217zR14)) {
            detail.strokeColor = (String) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = TextEffect_Detail__ProtoDecoder.meta_stroke_width;
        if (dataNode.contains(interfaceC21252217zR15)) {
            detail.strokeWidth = ((Integer) dataNode.get(interfaceC21252217zR15)).intValue();
        }
        return detail;
    }
}
