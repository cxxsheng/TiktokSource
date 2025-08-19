package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.PairNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619580s8f {
    public static C1619290s8C LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619290s8C c1619290s8C = new C1619290s8C();
        PairNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PairNode__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619290s8C.LIZ = (C1619360s8J) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = PairNode__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619290s8C.LIZIZ = (C1619360s8J) dataNode.get(interfaceC21252217zR2);
        }
        return c1619290s8C;
    }
}
