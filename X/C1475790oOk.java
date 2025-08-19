package X;

import com.bytedance.android.live.broadcastgame.opengame.network.PayOrderStatusResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475790oOk {
    public static C1475810oOm LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475810oOm c1475810oOm = new C1475810oOm();
        PayOrderStatusResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PayOrderStatusResponse__ProtoDecoder.meta_order_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475810oOm.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PayOrderStatusResponse__ProtoDecoder.meta_order_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475810oOm.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c1475810oOm;
    }
}
