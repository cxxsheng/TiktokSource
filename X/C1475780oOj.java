package X;

import com.bytedance.android.live.broadcastgame.opengame.network.PayDiamondsV2Response__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475780oOj {
    public static C1475800oOl LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475800oOl c1475800oOl = new C1475800oOl();
        PayDiamondsV2Response__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PayDiamondsV2Response__ProtoDecoder.meta_order_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475800oOl.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PayDiamondsV2Response__ProtoDecoder.meta_order_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475800oOl.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c1475800oOl;
    }
}
