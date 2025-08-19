package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.HonorWallBg;
import com.bytedance.android.live.base.model.user.HonorWallBg__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0apo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954410apo {
    public static HonorWallBg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HonorWallBg honorWallBg = new HonorWallBg();
        HonorWallBg__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HonorWallBg__ProtoDecoder.meta_color_start;
        if (dataNode.contains(interfaceC21252217zR)) {
            honorWallBg.colorStart = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HonorWallBg__ProtoDecoder.meta_color_end;
        if (dataNode.contains(interfaceC21252217zR2)) {
            honorWallBg.colorEnd = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HonorWallBg__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            honorWallBg.icon = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HonorWallBg__ProtoDecoder.meta_border_color;
        if (dataNode.contains(interfaceC21252217zR4)) {
            honorWallBg.borderColor = (String) dataNode.get(interfaceC21252217zR4);
        }
        return honorWallBg;
    }
}
