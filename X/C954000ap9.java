package X;

import com.bytedance.android.live.base.model.user.ExtraInfo;
import com.bytedance.android.live.base.model.user.HonorWallContent;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.HonorWallElement__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ap9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954000ap9 {
    public static HonorWallElement LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        HonorWallElement honorWallElement = new HonorWallElement();
        HonorWallElement__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = HonorWallElement__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            honorWallElement.id = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = HonorWallElement__ProtoDecoder.meta_honor_wall_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            honorWallElement.honorWallContent = (HonorWallContent) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = HonorWallElement__ProtoDecoder.meta_extra_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            honorWallElement.extraInfo = (ExtraInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = HonorWallElement__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            honorWallElement.name = (String) dataNode.get(interfaceC21252217zR4);
        }
        return honorWallElement;
    }
}
