package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_ExtendTopBorder__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0avP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957880avP {
    public static ProfileCustomSkin.ExtendTopBorder LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.ExtendTopBorder extendTopBorder = new ProfileCustomSkin.ExtendTopBorder();
        ProfileCustomSkin_ExtendTopBorder__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_ExtendTopBorder__ProtoDecoder.meta_overlay_pic_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            extendTopBorder.overlayPicType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin_ExtendTopBorder__ProtoDecoder.meta_overlay_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            extendTopBorder.overlayImage = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileCustomSkin_ExtendTopBorder__ProtoDecoder.meta_overlay_webp_enter;
        if (dataNode.contains(interfaceC21252217zR3)) {
            extendTopBorder.overlayWebpEnter = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileCustomSkin_ExtendTopBorder__ProtoDecoder.meta_overlay_webp_loop;
        if (dataNode.contains(interfaceC21252217zR4)) {
            extendTopBorder.overlayWebpLoop = (IImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return extendTopBorder;
    }
}
