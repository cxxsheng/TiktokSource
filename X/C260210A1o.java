package X;

import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo_RoomCartStateVertical__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260210A1o {
    public static UpdatedCartInfo.RoomCartStateVertical LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UpdatedCartInfo.RoomCartStateVertical roomCartStateVertical = new UpdatedCartInfo.RoomCartStateVertical();
        UpdatedCartInfo_RoomCartStateVertical__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdatedCartInfo_RoomCartStateVertical__ProtoDecoder.meta_allow_show_cart;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCartStateVertical.allowShowCart = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return roomCartStateVertical;
    }
}
