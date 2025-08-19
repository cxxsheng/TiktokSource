package X;

import com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Crypt__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oO6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475390oO6 {
    public static C1475380oO5 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475380oO5 c1475380oO5 = new C1475380oO5();
        BootConfigResponse_Crypt__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BootConfigResponse_Crypt__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475380oO5.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1475380oO5;
    }
}
