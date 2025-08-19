package X;

import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_GradientColor__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957010au0 {
    public static ProfileCustomSkin.GradientColor LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.GradientColor gradientColor = new ProfileCustomSkin.GradientColor();
        ProfileCustomSkin_GradientColor__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_GradientColor__ProtoDecoder.meta_from;
        if (dataNode.contains(interfaceC21252217zR)) {
            gradientColor.from = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin_GradientColor__ProtoDecoder.meta_to;
        if (dataNode.contains(interfaceC21252217zR2)) {
            gradientColor.to = (String) dataNode.get(interfaceC21252217zR2);
        }
        return gradientColor;
    }
}
