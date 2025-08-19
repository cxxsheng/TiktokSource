package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.BoolNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619660s8n {
    public static C1619500s8X LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619500s8X c1619500s8X = new C1619500s8X();
        BoolNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BoolNode__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619500s8X.LIZ = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        return c1619500s8X;
    }
}
