package X;

import com.bytedance.android.live.broadcastgame.opengame.network.OpenUserInfoV2Response_UserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473930oLk {
    public static C1473840oLb LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1473840oLb c1473840oLb = new C1473840oLb();
        OpenUserInfoV2Response_UserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenUserInfoV2Response_UserInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1473840oLb.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OpenUserInfoV2Response_UserInfo__ProtoDecoder.meta_role;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1473840oLb.LIZLLL = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OpenUserInfoV2Response_UserInfo__ProtoDecoder.meta_avatar_url;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1473840oLb.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OpenUserInfoV2Response_UserInfo__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1473840oLb.LIZIZ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c1473840oLb;
    }
}
