package X;

import com.bytedance.android.live.base.model.user.HonorWallBg;
import com.bytedance.android.live.base.model.user.HonorWallContent;
import com.bytedance.android.live.base.model.user.HonorWallContent__ProtoDecoder;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0app, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954420app {
    public static HonorWallContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HonorWallContent honorWallContent = new HonorWallContent();
        HonorWallContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HonorWallContent__ProtoDecoder.meta_honor_wall_bg;
        if (dataNode.contains(interfaceC21252217zR)) {
            honorWallContent.honorWallBg = (HonorWallBg) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HonorWallContent__ProtoDecoder.meta_honor_wall_top_display;
        if (dataNode.contains(interfaceC21252217zR2)) {
            honorWallContent.honorWallTopDisplay = (ProfileText) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HonorWallContent__ProtoDecoder.meta_honor_wall_bottom_display;
        if (dataNode.contains(interfaceC21252217zR3)) {
            honorWallContent.honorWallBottomDisplay = (ProfileText) dataNode.get(interfaceC21252217zR3);
        }
        return honorWallContent;
    }
}
