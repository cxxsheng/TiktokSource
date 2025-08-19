package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoV2Response__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473980oLp {
    public static C1473990oLq LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1473990oLq c1473990oLq = new C1473990oLq();
        OpenUserInfoV2Response__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenUserInfoV2Response__ProtoDecoder.meta_user_unencrypted_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1473990oLq.LIZ = (C1473840oLb) dataNode.get(interfaceC21252217zR);
        }
        return c1473990oLq;
    }
}
