package X;

import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkMicIdInfo;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265890ANk {
    public static InterfaceC21248117ym LIZIZ() {
        return ListUserLinkmicContent__ProtoDecoder.META;
    }

    public static ListUserLinkmicContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ListUserLinkmicContent listUserLinkmicContent = new ListUserLinkmicContent();
        ((ReflectiveFlexDataNode) listUserLinkmicContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        ListUserLinkmicContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ListUserLinkmicContent__ProtoDecoder.meta_pk_user_role;
        if (dataNode.contains(interfaceC21252217zR)) {
            listUserLinkmicContent.role = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ListUserLinkmicContent__ProtoDecoder.meta_resource_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            listUserLinkmicContent.resourceId = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ListUserLinkmicContent__ProtoDecoder.meta_game_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            listUserLinkmicContent.mGameName = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ListUserLinkmicContent__ProtoDecoder.meta_anchor_linkmic_id_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            listUserLinkmicContent.mAnchorLinkMicIdInfo = (AnchorLinkMicIdInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ListUserLinkmicContent__ProtoDecoder.meta_anchor_auth_role;
        if (dataNode.contains(interfaceC21252217zR5)) {
            listUserLinkmicContent.anchorAuthRole = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        return listUserLinkmicContent;
    }
}
