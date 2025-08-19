package X;

import com.bytedance.android.live.openplatform.impl.openapi.api.response.OpenUserInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475300oNx {
    public static C1475310oNy LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475310oNy c1475310oNy = new C1475310oNy();
        OpenUserInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OpenUserInfoResponse__ProtoDecoder.meta_user_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475310oNy.LIZ = (C1475280oNv) dataNode.get(interfaceC21252217zR);
        }
        return c1475310oNy;
    }
}
