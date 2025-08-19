package X;

import com.bytedance.android.live.base.model.user.ShopEntrance;
import com.bytedance.android.live.base.model.user.ShopEntrance__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957210auK {
    public static ShopEntrance LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ShopEntrance shopEntrance = new ShopEntrance();
        ShopEntrance__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShopEntrance__ProtoDecoder.meta_entrance_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            shopEntrance.entranceType = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShopEntrance__ProtoDecoder.meta_shop_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            shopEntrance.shopUrl = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShopEntrance__ProtoDecoder.meta_window_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            shopEntrance.windowUrl = (String) dataNode.get(interfaceC21252217zR3);
        }
        return shopEntrance;
    }
}
