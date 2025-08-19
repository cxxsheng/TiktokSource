package X;

import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260220A1p {
    public static UpdatedCartInfo.RoomCartIconsMsg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UpdatedCartInfo.RoomCartIconsMsg roomCartIconsMsg = new UpdatedCartInfo.RoomCartIconsMsg();
        UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder.meta_static_icon_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCartIconsMsg.staticIconUrl = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder.meta_animated_icon_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomCartIconsMsg.animatedIconUrl = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UpdatedCartInfo_RoomCartIconsMsg__ProtoDecoder.meta_animated_common_icon_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomCartIconsMsg.animatedCommonIconUrl = (String) dataNode.get(interfaceC21252217zR3);
        }
        return roomCartIconsMsg;
    }
}
