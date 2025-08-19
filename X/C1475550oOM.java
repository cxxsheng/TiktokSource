package X;

import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Domain__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475550oOM {
    public static C1475160oNj LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475160oNj c1475160oNj = new C1475160oNj();
        BootConfigResponse_Domain__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BootConfigResponse_Domain__ProtoDecoder.meta_kind;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475160oNj.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BootConfigResponse_Domain__ProtoDecoder.meta_domain;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475160oNj.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c1475160oNj;
    }
}
