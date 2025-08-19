package X;

import com.bytedance.android.live.broadcastgame.opengame.network.BootConfigResponse_Crypt__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475670oOY {
    public static C1475190oNm LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475190oNm c1475190oNm = new C1475190oNm();
        BootConfigResponse_Crypt__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BootConfigResponse_Crypt__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475190oNm.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1475190oNm;
    }
}
