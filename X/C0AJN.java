package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag_ListTagHonorLevelContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJN {
    public static InterfaceC21248117ym LIZIZ() {
        return ListTag_ListTagHonorLevelContent__ProtoDecoder.META;
    }

    public static ListTag.ListTagHonorLevelContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListTag.ListTagHonorLevelContent listTagHonorLevelContent = new ListTag.ListTagHonorLevelContent();
        ((ReflectiveFlexDataNode) listTagHonorLevelContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListTag_ListTagHonorLevelContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListTag_ListTagHonorLevelContent__ProtoDecoder.meta_new_im_icon_with_level;
        if (dataNode.contains(interfaceC21252217zR)) {
            listTagHonorLevelContent.newImIconWithLevel = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        return listTagHonorLevelContent;
    }
}
