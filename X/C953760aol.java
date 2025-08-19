package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.HonorWallUi;
import com.bytedance.android.live.base.model.user.HonorWallUi_HonorWallBg__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953760aol {
    public static HonorWallUi.HonorWallBg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HonorWallUi.HonorWallBg honorWallBg = new HonorWallUi.HonorWallBg();
        HonorWallUi_HonorWallBg__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HonorWallUi_HonorWallBg__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            honorWallBg.icon = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HonorWallUi_HonorWallBg__ProtoDecoder.meta_gradient_start;
        if (dataNode.contains(interfaceC21252217zR2)) {
            honorWallBg.gradientStart = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HonorWallUi_HonorWallBg__ProtoDecoder.meta_gradient_end;
        if (dataNode.contains(interfaceC21252217zR3)) {
            honorWallBg.gradientEnd = (String) dataNode.get(interfaceC21252217zR3);
        }
        return honorWallBg;
    }
}
