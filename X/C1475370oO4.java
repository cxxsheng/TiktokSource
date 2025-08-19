package X;

import com.bytedance.android.live.openplatform.impl.openapi.api.response.FollowStatusResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oO4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475370oO4 {
    public static C1475360oO3 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475360oO3 c1475360oO3 = new C1475360oO3();
        FollowStatusResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FollowStatusResponse__ProtoDecoder.meta_follow_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475360oO3.LIZ = (C1475420oO9) dataNode.get(interfaceC21252217zR);
        }
        return c1475360oO3;
    }
}
