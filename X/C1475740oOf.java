package X;

import com.bytedance.android.live.broadcastgame.opengame.network.GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475740oOf {
    public static C1475730oOe LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475730oOe c1475730oOe = new C1475730oOe();
        GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder.meta_is_collected;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475730oOe.LIZ = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder.meta_last_collect_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475730oOe.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        return c1475730oOe;
    }
}
