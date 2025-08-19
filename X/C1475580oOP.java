package X;

import com.bytedance.android.live.broadcastgame.opengame.network.FollowStatusResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475580oOP {
    public static C1475350oO2 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475350oO2 c1475350oO2 = new C1475350oO2();
        FollowStatusResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FollowStatusResponse__ProtoDecoder.meta_follow_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475350oO2.LIZ = (C1475440oOB) dataNode.get(interfaceC21252217zR);
        }
        return c1475350oO2;
    }
}
