package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilityGetMemoryResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475240oNr {
    public static C1473970oLo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1473970oLo c1473970oLo = new C1473970oLo();
        MemoryAbilityGetMemoryResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MemoryAbilityGetMemoryResponse__ProtoDecoder.meta_cache_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1473970oLo.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1473970oLo;
    }
}
