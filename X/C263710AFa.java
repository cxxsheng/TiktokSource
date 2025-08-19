package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart_RoomCartIcons__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263710AFa {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomCart_RoomCartIcons__ProtoDecoder.META;
    }

    public static RoomCart.RoomCartIcons LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomCart.RoomCartIcons roomCartIcons = new RoomCart.RoomCartIcons();
        RoomCart_RoomCartIcons__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomCart_RoomCartIcons__ProtoDecoder.meta_animated_common_icon_url;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomCartIcons.animatedCommonIconUrl = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomCart_RoomCartIcons__ProtoDecoder.meta_static_icon_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomCartIcons.staticIconUrl = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomCart_RoomCartIcons__ProtoDecoder.meta_animated_icon_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomCartIcons.animatedIconUrl = (String) dataNode.get(interfaceC21252217zR3);
        }
        return roomCartIcons;
    }
}
