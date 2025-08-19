package X;

import com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenUserInfoResponse_UserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475290oNw {
    public static C1475280oNv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475280oNv c1475280oNv = new C1475280oNv();
        OpenUserInfoResponse_UserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_role;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475280oNv.LIZLLL = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_sec_avatar_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475280oNv.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_sec_nick_name;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1475280oNv.LIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OpenUserInfoResponse_UserInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1475280oNv.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c1475280oNv;
    }
}
