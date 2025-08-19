package X;

import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.android.livesdkapi.message.TextFormat__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266030ANy {
    public static InterfaceC21248117ym LIZIZ() {
        return TextFormat__ProtoDecoder.META;
    }

    public static TextFormat LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TextFormat textFormat = new TextFormat();
        ((ReflectiveFlexDataNode) textFormat.getDataNode()).setupFieldValueMapFrom(dataNode);
        TextFormat__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TextFormat__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            textFormat.color = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TextFormat__ProtoDecoder.meta_use_heigh_light_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            textFormat.useHeighLight = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TextFormat__ProtoDecoder.meta_ignore_color_mapping;
        if (dataNode.contains(interfaceC21252217zR3)) {
            textFormat.ignoreColorMapping = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TextFormat__ProtoDecoder.meta_font_size;
        if (dataNode.contains(interfaceC21252217zR4)) {
            textFormat.fontSize = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TextFormat__ProtoDecoder.meta_weight;
        if (dataNode.contains(interfaceC21252217zR5)) {
            textFormat.weight = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TextFormat__ProtoDecoder.meta_use_remote_clor;
        if (dataNode.contains(interfaceC21252217zR6)) {
            textFormat.useRemoteColor = ((Boolean) dataNode.get(interfaceC21252217zR6)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = TextFormat__ProtoDecoder.meta_italic;
        if (dataNode.contains(interfaceC21252217zR7)) {
            textFormat.italic = ((Boolean) dataNode.get(interfaceC21252217zR7)).booleanValue();
        }
        return textFormat;
    }
}
