package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenRoomInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475600oOR {
    public static C1475500oOH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475500oOH c1475500oOH = new C1475500oOH();
        OpenRoomInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenRoomInfoResponse__ProtoDecoder.meta_room_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475500oOH.LIZ = (C1475480oOF) dataNode.get(interfaceC21252217zR);
        }
        return c1475500oOH;
    }
}
