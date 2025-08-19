package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IndustryCertificationProfile;
import com.bytedance.android.live.base.model.user.IndustryCertificationProfile__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANW {
    public static InterfaceC21248117ym LIZIZ() {
        return IndustryCertificationProfile__ProtoDecoder.META;
    }

    public static IndustryCertificationProfile LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        IndustryCertificationProfile industryCertificationProfile = new IndustryCertificationProfile();
        ((ReflectiveFlexDataNode) industryCertificationProfile.getDataNode()).setupFieldValueMapFrom(dataNode);
        IndustryCertificationProfile__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IndustryCertificationProfile__ProtoDecoder.meta_content_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            industryCertificationProfile.contentColor = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = IndustryCertificationProfile__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            industryCertificationProfile.content = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = IndustryCertificationProfile__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR3)) {
            industryCertificationProfile.icon = (ImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = IndustryCertificationProfile__ProtoDecoder.meta_schema;
        if (dataNode.contains(interfaceC21252217zR4)) {
            industryCertificationProfile.schema = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = IndustryCertificationProfile__ProtoDecoder.meta_bg_color;
        if (dataNode.contains(interfaceC21252217zR5)) {
            industryCertificationProfile.bgColor = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = IndustryCertificationProfile__ProtoDecoder.meta_cert_type;
        if (dataNode.contains(interfaceC21252217zR6)) {
            industryCertificationProfile.certType = ((Long) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        return industryCertificationProfile;
    }
}
