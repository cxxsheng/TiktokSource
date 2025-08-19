package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AFZ {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomCart__ProtoDecoder.META;
    }

    public static RoomCart LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomCart roomCart = new RoomCart();
        ((ReflectiveFlexDataNode) roomCart.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomCart__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomCart__ProtoDecoder.meta_horizontal;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCart.horizontal = (RoomCart.RoomCartStateHorizontal) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomCart__ProtoDecoder.meta_contain_cart;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomCart.containCart = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomCart__ProtoDecoder.meta_flash_total;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomCart.flashTotal = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomCart__ProtoDecoder.meta_cart_icon;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomCart.cartIcon = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomCart__ProtoDecoder.meta_global_custom_icons;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomCart.roomCartIcons = (RoomCart.RoomCartIcons) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomCart__ProtoDecoder.meta_total;
        if (dataNode.contains(interfaceC21252217zR6)) {
            roomCart.total = ((Long) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomCart__ProtoDecoder.meta_show_cart;
        if (dataNode.contains(interfaceC21252217zR7)) {
            roomCart.showCart = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomCart__ProtoDecoder.meta_vertical;
        if (dataNode.contains(interfaceC21252217zR8)) {
            roomCart.vertical = (RoomCart.RoomCartStateVertical) dataNode.get(interfaceC21252217zR8);
        }
        return roomCart;
    }
}
