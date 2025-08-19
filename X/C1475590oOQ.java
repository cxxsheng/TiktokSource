package X;

import com.bytedance.android.live.broadcastgame.opengame.network.GetCryptResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475590oOQ {
    public static C1474100oM1 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1474100oM1 c1474100oM1 = new C1474100oM1();
        GetCryptResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetCryptResponse__ProtoDecoder.meta_crypt;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1474100oM1.LIZ = (C1474110oM2) dataNode.get(interfaceC21252217zR);
        }
        return c1474100oM1;
    }
}
