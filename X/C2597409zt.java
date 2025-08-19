package X;

import com.bytedance.android.live.base.model.message.AnchorFaceConfig;
import com.bytedance.android.live.base.model.message.AnchorFaceConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2597409zt {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorFaceConfig__ProtoDecoder.META;
    }

    public static AnchorFaceConfig LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorFaceConfig anchorFaceConfig = new AnchorFaceConfig();
        AnchorFaceConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorFaceConfig__ProtoDecoder.meta_contour_enable;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorFaceConfig.contourEnable = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorFaceConfig__ProtoDecoder.meta_frequency;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorFaceConfig.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorFaceConfig__ProtoDecoder.meta_user_count;
        if (dataNode.contains(interfaceC21252217zR3)) {
            anchorFaceConfig.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return anchorFaceConfig;
    }
}
