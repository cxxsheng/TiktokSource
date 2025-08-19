package X;

import com.bytedance.android.live.broadcastgame.opengame.network.FollowStatusResponse_FollowInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475620oOT {
    public static C1475440oOB LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475440oOB c1475440oOB = new C1475440oOB();
        FollowStatusResponse_FollowInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FollowStatusResponse_FollowInfo__ProtoDecoder.meta_has_followed;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475440oOB.LIZ = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        return c1475440oOB;
    }
}
