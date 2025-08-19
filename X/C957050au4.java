package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfileStyleTemplate;
import com.bytedance.android.live.base.model.user.ProfileStyleTemplate__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957050au4 {
    public static ProfileStyleTemplate LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileStyleTemplate profileStyleTemplate = new ProfileStyleTemplate();
        ProfileStyleTemplate__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileStyleTemplate__ProtoDecoder.meta_template_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileStyleTemplate.templateId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileStyleTemplate__ProtoDecoder.meta_template_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileStyleTemplate.templateName = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileStyleTemplate__ProtoDecoder.meta_template_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileStyleTemplate.templateUrl = (IImageModel) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileStyleTemplate__ProtoDecoder.meta_template_description;
        if (dataNode.contains(interfaceC21252217zR4)) {
            profileStyleTemplate.templateDescription = (String) dataNode.get(interfaceC21252217zR4);
        }
        return profileStyleTemplate;
    }
}
