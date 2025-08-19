package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenRoomInfoResponse_RoomInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475630oOU {
    public static C1475480oOF LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475480oOF c1475480oOF = new C1475480oOF();
        OpenRoomInfoResponse_RoomInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenRoomInfoResponse_RoomInfo__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475480oOF.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OpenRoomInfoResponse_RoomInfo__ProtoDecoder.meta_live_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475480oOF.LIZIZ = ((Integer) dataNode.get(interfaceC21252217zR2)).toString();
        }
        return c1475480oOF;
    }
}
