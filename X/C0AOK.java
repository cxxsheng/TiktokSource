package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.CircleInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOK {
    public static InterfaceC21248117ym LIZIZ() {
        return CircleInfo__ProtoDecoder.META;
    }

    public static CircleInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CircleInfo circleInfo = new CircleInfo();
        ((ReflectiveFlexDataNode) circleInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        CircleInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CircleInfo__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR)) {
            circleInfo.circleName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CircleInfo__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR2)) {
            circleInfo.circleDesc = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CircleInfo__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            circleInfo.circleId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CircleInfo__ProtoDecoder.meta_cover_img;
        if (dataNode.contains(interfaceC21252217zR4)) {
            circleInfo.circleCover = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        return circleInfo;
    }
}
