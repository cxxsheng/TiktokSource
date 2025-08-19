package X;

import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin_HonorWallUI__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957020au1 {
    public static ProfileCustomSkin.HonorWallUI LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin.HonorWallUI honorWallUI = new ProfileCustomSkin.HonorWallUI();
        ProfileCustomSkin_HonorWallUI__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin_HonorWallUI__ProtoDecoder.meta_title_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            honorWallUI.titleColor = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin_HonorWallUI__ProtoDecoder.meta_content_color;
        if (dataNode.contains(interfaceC21252217zR2)) {
            honorWallUI.contentColor = (String) dataNode.get(interfaceC21252217zR2);
        }
        return honorWallUI;
    }
}
