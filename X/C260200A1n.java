package X;

import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260200A1n {
    public static UpdatedCartInfo.RoomCartStateHorizontal LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UpdatedCartInfo.RoomCartStateHorizontal roomCartStateHorizontal = new UpdatedCartInfo.RoomCartStateHorizontal();
        UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdatedCartInfo_RoomCartStateHorizontal__ProtoDecoder.meta_allow_show_cart;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCartStateHorizontal.allowShowCart = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return roomCartStateHorizontal;
    }
}
