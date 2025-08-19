package X;

import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263310ADm {
    public static MiniAppEntrancePermissionResponse.PermissionThresholdInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MiniAppEntrancePermissionResponse.PermissionThresholdInfo permissionThresholdInfo = new MiniAppEntrancePermissionResponse.PermissionThresholdInfo();
        MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder.meta_desc;
        if (dataNode.contains(interfaceC21252217zR)) {
            permissionThresholdInfo.desc = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MiniAppEntrancePermissionResponse_PermissionThresholdInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            permissionThresholdInfo.status = (String) dataNode.get(interfaceC21252217zR2);
        }
        return permissionThresholdInfo;
    }
}
