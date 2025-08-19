package X;

import com.bytedance.android.live.broadcastgame.opengame.network.CreateOrderIdResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475660oOX {
    public static C1475700oOb LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475700oOb c1475700oOb = new C1475700oOb();
        CreateOrderIdResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CreateOrderIdResponse__ProtoDecoder.meta_order_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475700oOb.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1475700oOb;
    }
}
