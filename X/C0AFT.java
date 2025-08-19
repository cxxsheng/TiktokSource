package X;

import com.bytedance.android.livesdkapi.depend.model.live.EcomData;
import com.bytedance.android.livesdkapi.depend.model.live.EcomData__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCartV2;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AFT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AFT {
    public static InterfaceC21248117ym LIZIZ() {
        return EcomData__ProtoDecoder.META;
    }

    public static EcomData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        EcomData ecomData = new EcomData();
        ((ReflectiveFlexDataNode) ecomData.getDataNode()).setupFieldValueMapFrom(dataNode);
        EcomData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EcomData__ProtoDecoder.meta_room_cart_v2;
        if (dataNode.contains(interfaceC21252217zR)) {
            ecomData.roomCartV2 = (RoomCartV2) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EcomData__ProtoDecoder.meta_route_rule;
        if (dataNode.contains(interfaceC21252217zR2)) {
            ecomData.routeRule = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EcomData__ProtoDecoder.meta_instant_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            ecomData.instantType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return ecomData;
    }
}
