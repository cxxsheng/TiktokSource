package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.UnaryNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619550s8c {
    public static C1619270s8A LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619270s8A c1619270s8A = new C1619270s8A();
        UnaryNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = UnaryNode__ProtoDecoder.meta_operator;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619270s8A.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = UnaryNode__ProtoDecoder.meta_node;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619270s8A.LIZIZ = (C1619360s8J) dataNode.get(interfaceC21252217zR2);
        }
        return c1619270s8A;
    }
}
