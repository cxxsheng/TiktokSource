package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475520oOJ {
    public static C1475340oO1 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475340oO1 c1475340oO1 = new C1475340oO1();
        OpenUserInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenUserInfoResponse__ProtoDecoder.meta_user_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475340oO1.LIZ = (C1475270oNu) dataNode.get(interfaceC21252217zR);
        }
        return c1475340oO1;
    }
}
