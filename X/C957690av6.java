package X;

import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0av6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957690av6 {
    public static ProfileCustomSkin.SecondaryButtonUI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.SecondaryButtonUI secondaryButtonUI = new ProfileCustomSkin.SecondaryButtonUI();
        ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder.meta_icon_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            secondaryButtonUI.iconColor = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder.meta_border_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            secondaryButtonUI.borderColor = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder.meta_background_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            secondaryButtonUI.backgroundColor = (String) dataNode.get(interfaceC21252217zR3);
        }
        return secondaryButtonUI;
    }
}
