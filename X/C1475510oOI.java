package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoResponse_UserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475510oOI {
    public static C1475270oNu LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475270oNu c1475270oNu = new C1475270oNu();
        OpenUserInfoResponse_UserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_role;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475270oNu.LIZLLL = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_sec_avatar_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475270oNu.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_sec_nick_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1475270oNu.LIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1475270oNu.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c1475270oNu;
    }
}
