package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilitySetMemoryResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475260oNt {
    public static C1475400oO7 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475400oO7 c1475400oO7 = new C1475400oO7();
        MemoryAbilitySetMemoryResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MemoryAbilitySetMemoryResponse__ProtoDecoder.meta_success;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475400oO7.LIZ = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        return c1475400oO7;
    }
}
