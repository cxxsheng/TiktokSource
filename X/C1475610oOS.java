package X;

import com.bytedance.android.live.broadcastgame.opengame.network.TotalDiamondResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475610oOS {
    public static C1475750oOg LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475750oOg c1475750oOg = new C1475750oOg();
        TotalDiamondResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TotalDiamondResponse__ProtoDecoder.meta_total_diamonds;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475750oOg.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return c1475750oOg;
    }
}
