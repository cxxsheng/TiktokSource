package X;

import com.bytedance.android.live.broadcastgame.opengame.network.GetUserCollectionStatusResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475720oOd {
    public static C1475710oOc LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475710oOc c1475710oOc = new C1475710oOc();
        GetUserCollectionStatusResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetUserCollectionStatusResponse__ProtoDecoder.meta_user_collection_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475710oOc.LIZ = (C1475730oOe) dataNode.get(interfaceC21252217zR);
        }
        return c1475710oOc;
    }
}
