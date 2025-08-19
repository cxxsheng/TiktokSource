package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.IFlexImageModel;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_BgUI__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956980atx {
    public static ProfileCustomSkin.BgUI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.BgUI bgUI = new ProfileCustomSkin.BgUI();
        ProfileCustomSkin_BgUI__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_BgUI__ProtoDecoder.meta_overall_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            bgUI.cardBg = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin_BgUI__ProtoDecoder.meta_top_border;
        if (dataNode.contains(interfaceC21252217zR2)) {
            bgUI.topBorder = (IFlexImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileCustomSkin_BgUI__ProtoDecoder.meta_right_image;
        if (dataNode.contains(interfaceC21252217zR3)) {
            bgUI.rightBottomImage = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileCustomSkin_BgUI__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR4)) {
            bgUI.bgColor = (ProfileCustomSkin.GradientColor) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ProfileCustomSkin_BgUI__ProtoDecoder.meta_split_line_color;
        if (dataNode.contains(interfaceC21252217zR5)) {
            bgUI.dividerColor = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ProfileCustomSkin_BgUI__ProtoDecoder.meta_extend_top_border;
        if (dataNode.contains(interfaceC21252217zR6)) {
            bgUI.extendTopBorder = (ProfileCustomSkin.ExtendTopBorder) dataNode.get(interfaceC21252217zR6);
        }
        return bgUI;
    }
}
