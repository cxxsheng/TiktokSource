package X;

import com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenRoomInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475450oOC {
    public static C1475490oOG LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475490oOG c1475490oOG = new C1475490oOG();
        OpenRoomInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenRoomInfoResponse__ProtoDecoder.meta_room_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475490oOG.LIZ = (C1475460oOD) dataNode.get(interfaceC21252217zR);
        }
        return c1475490oOG;
    }
}
