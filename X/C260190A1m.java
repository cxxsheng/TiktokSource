package X;

import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260190A1m {
    public static UpdatedCartInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        UpdatedCartInfo updatedCartInfo = new UpdatedCartInfo();
        UpdatedCartInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UpdatedCartInfo__ProtoDecoder.meta_vertical;
        if (dataNode.contains(interfaceC21252217zR)) {
            updatedCartInfo.vertical = (UpdatedCartInfo.RoomCartStateVertical) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UpdatedCartInfo__ProtoDecoder.meta_horizontal;
        if (dataNode.contains(interfaceC21252217zR2)) {
            updatedCartInfo.horizontal = (UpdatedCartInfo.RoomCartStateHorizontal) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = UpdatedCartInfo__ProtoDecoder.meta_global_custom_icons;
        if (dataNode.contains(interfaceC21252217zR3)) {
            updatedCartInfo.roomCartIcons = (UpdatedCartInfo.RoomCartIconsMsg) dataNode.get(interfaceC21252217zR3);
        }
        return updatedCartInfo;
    }
}
