package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilityUpdateStatusResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475250oNs {
    public static C1475410oO8 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475410oO8 c1475410oO8 = new C1475410oO8();
        MemoryAbilityUpdateStatusResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MemoryAbilityUpdateStatusResponse__ProtoDecoder.meta_success;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475410oO8.LIZ = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        return c1475410oO8;
    }
}
