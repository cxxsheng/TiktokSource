package X;

import com.bytedance.android.live.liveinteract.plantform.model.ListTag;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJL {
    public static InterfaceC21248117ym LIZIZ() {
        return ListTag__ProtoDecoder.META;
    }

    public static ListTag LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListTag listTag = new ListTag();
        ((ReflectiveFlexDataNode) listTag.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListTag__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListTag__ProtoDecoder.meta_ecom_view_tag;
        if (dataNode.contains(interfaceC21252217zR)) {
            listTag.ecomViewTag = (ListTag.ListTagEcomViewContent) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ListTag__ProtoDecoder.meta_fans_tag;
        if (dataNode.contains(interfaceC21252217zR2)) {
            listTag.listTagFansContent = (ListTag.ListTagFansContent) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ListTag__ProtoDecoder.meta_fans_club_tag;
        if (dataNode.contains(interfaceC21252217zR3)) {
            listTag.listTagFansClubContent = (ListTag.ListTagFansClubContent) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ListTag__ProtoDecoder.meta_list_tag_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            listTag.type = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ListTag__ProtoDecoder.meta_honor_level_tag;
        if (dataNode.contains(interfaceC21252217zR5)) {
            listTag.listTagHonorLevelContent = (ListTag.ListTagHonorLevelContent) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ListTag__ProtoDecoder.meta_ecom_fans_club_tag;
        if (dataNode.contains(interfaceC21252217zR6)) {
            listTag.ecomFansClubTag = (ListTag.ListTagEcomFansClubContent) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ListTag__ProtoDecoder.meta_friend_tag;
        if (dataNode.contains(interfaceC21252217zR7)) {
            listTag.listTagFriendContent = (ListTag.ListTagFriendContent) dataNode.get(interfaceC21252217zR7);
        }
        return listTag;
    }
}
