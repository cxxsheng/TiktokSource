package X;

import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.message.model.OrderInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATD {
    public static InterfaceC21248117ym LIZIZ() {
        return OrderInfo__ProtoDecoder.META;
    }

    public static OrderInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        OrderInfo orderInfo = new OrderInfo();
        ((ReflectiveFlexDataNode) orderInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        OrderInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OrderInfo__ProtoDecoder.meta_order_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            orderInfo.orderCount = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OrderInfo__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            orderInfo.score = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OrderInfo__ProtoDecoder.meta_has_added;
        if (dataNode.contains(interfaceC21252217zR3)) {
            orderInfo.hasAdded = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OrderInfo__ProtoDecoder.meta_top_user;
        if (dataNode.contains(interfaceC21252217zR4)) {
            orderInfo.topUser = (InteractiveSongUserInfo) dataNode.get(interfaceC21252217zR4);
        }
        return orderInfo;
    }
}
