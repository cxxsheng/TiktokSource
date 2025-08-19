package X;

import com.bytedance.android.live.base.model.user.IndustryCertification;
import com.bytedance.android.live.base.model.user.IndustryCertificationProfile;
import com.bytedance.android.live.base.model.user.IndustryCertificationRoom;
import com.bytedance.android.live.base.model.user.IndustryCertification__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJV {
    public static InterfaceC21248117ym LIZIZ() {
        return IndustryCertification__ProtoDecoder.META;
    }

    public static IndustryCertification LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        IndustryCertification industryCertification = new IndustryCertification();
        ((ReflectiveFlexDataNode) industryCertification.getDataNode()).setupFieldValueMapFrom(dataNode);
        IndustryCertification__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IndustryCertification__ProtoDecoder.meta_profile;
        if (dataNode.contains(interfaceC21252217zR)) {
            industryCertification.profile = (IndustryCertificationProfile) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = IndustryCertification__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR2)) {
            industryCertification.room = (IndustryCertificationRoom) dataNode.get(interfaceC21252217zR2);
        }
        return industryCertification;
    }
}
