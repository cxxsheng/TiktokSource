package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart_RoomCartStateVertical__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AFX {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomCart_RoomCartStateVertical__ProtoDecoder.META;
    }

    public static RoomCart.RoomCartStateVertical LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomCart.RoomCartStateVertical roomCartStateVertical = new RoomCart.RoomCartStateVertical();
        RoomCart_RoomCartStateVertical__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomCart_RoomCartStateVertical__ProtoDecoder.meta_allow_show_cart;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCartStateVertical.allowShowCart = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return roomCartStateVertical;
    }
}
