package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.DoubleNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619630s8k {
    public static C1619300s8D LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619300s8D c1619300s8D = new C1619300s8D();
        DoubleNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DoubleNode__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619300s8D.LIZ = ((Double) dataNode.get(interfaceC21252217zR)).doubleValue();
        }
        return c1619300s8D;
    }
}
