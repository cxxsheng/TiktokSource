package X;

import com.bytedance.android.live.base.model.user.ProfileTextFormat;
import com.bytedance.android.live.base.model.user.ProfileTextFormat__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957350auY {
    public static ProfileTextFormat LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileTextFormat profileTextFormat = new ProfileTextFormat();
        ProfileTextFormat__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileTextFormat__ProtoDecoder.meta_font_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileTextFormat.fontType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileTextFormat__ProtoDecoder.meta_font_size;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileTextFormat.fontSize = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileTextFormat__ProtoDecoder.meta_font_style;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileTextFormat.fontStyle = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileTextFormat__ProtoDecoder.meta_font_color;
        if (dataNode.contains(interfaceC21252217zR4)) {
            profileTextFormat.fontColor = (String) dataNode.get(interfaceC21252217zR4);
        }
        return profileTextFormat;
    }
}
