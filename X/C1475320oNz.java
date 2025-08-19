package X;

import com.bytedance.android.live.openplatform.impl.base.api.response.BootConfigResponse_Domain__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475320oNz {
    public static C1475330oO0 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475330oO0 c1475330oO0 = new C1475330oO0();
        BootConfigResponse_Domain__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BootConfigResponse_Domain__ProtoDecoder.meta_kind;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475330oO0.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BootConfigResponse_Domain__ProtoDecoder.meta_domain;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1475330oO0.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c1475330oO0;
    }
}
