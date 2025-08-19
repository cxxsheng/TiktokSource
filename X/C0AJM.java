package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag_ListTagEcomViewContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJM {
    public static InterfaceC21248117ym LIZIZ() {
        return ListTag_ListTagEcomViewContent__ProtoDecoder.META;
    }

    public static ListTag.ListTagEcomViewContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListTag.ListTagEcomViewContent listTagEcomViewContent = new ListTag.ListTagEcomViewContent();
        ((ReflectiveFlexDataNode) listTagEcomViewContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListTag_ListTagEcomViewContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListTag_ListTagEcomViewContent__ProtoDecoder.meta_ecom_view_tag;
        if (dataNode.contains(interfaceC21252217zR)) {
            listTagEcomViewContent.ecomViewTag = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        return listTagEcomViewContent;
    }
}
