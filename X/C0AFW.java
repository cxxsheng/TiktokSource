package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart_RoomCartStateHorizontal__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AFW {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomCart_RoomCartStateHorizontal__ProtoDecoder.META;
    }

    public static RoomCart.RoomCartStateHorizontal LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomCart.RoomCartStateHorizontal roomCartStateHorizontal = new RoomCart.RoomCartStateHorizontal();
        RoomCart_RoomCartStateHorizontal__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomCart_RoomCartStateHorizontal__ProtoDecoder.meta_allow_show_cart;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCartStateHorizontal.allowShowCart = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return roomCartStateHorizontal;
    }
}
