package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag_ListTagEcomFansClubContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJP {
    public static InterfaceC21248117ym LIZIZ() {
        return ListTag_ListTagEcomFansClubContent__ProtoDecoder.META;
    }

    public static ListTag.ListTagEcomFansClubContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListTag.ListTagEcomFansClubContent listTagEcomFansClubContent = new ListTag.ListTagEcomFansClubContent();
        ((ReflectiveFlexDataNode) listTagEcomFansClubContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListTag_ListTagEcomFansClubContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListTag_ListTagEcomFansClubContent__ProtoDecoder.meta_ecom_fans_club_tag;
        if (dataNode.contains(interfaceC21252217zR)) {
            listTagEcomFansClubContent.ecomFansClubTag = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ListTag_ListTagEcomFansClubContent__ProtoDecoder.meta_club_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            listTagEcomFansClubContent.clubName = (String) dataNode.get(interfaceC21252217zR2);
        }
        return listTagEcomFansClubContent;
    }
}
