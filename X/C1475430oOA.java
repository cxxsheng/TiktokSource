package X;

import com.bytedance.android.live.openplatform.impl.openapi.api.response.FollowStatusResponse_FollowInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475430oOA {
    public static C1475420oO9 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475420oO9 c1475420oO9 = new C1475420oO9();
        FollowStatusResponse_FollowInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FollowStatusResponse_FollowInfo__ProtoDecoder.meta_has_followed;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475420oO9.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        return c1475420oO9;
    }
}
