package X;

import com.bytedance.android.live.broadcastgame.opengame.network.PayDiamondsResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475770oOi {
    public static C1475760oOh LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475760oOh c1475760oOh = new C1475760oOh();
        PayDiamondsResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PayDiamondsResponse__ProtoDecoder.meta_order_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475760oOh.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PayDiamondsResponse__ProtoDecoder.meta_order_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475760oOh.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c1475760oOh;
    }
}
