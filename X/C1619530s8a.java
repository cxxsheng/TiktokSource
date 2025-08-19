package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.BinaryNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619530s8a {
    public static C1619250s88 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619250s88 c1619250s88 = new C1619250s88();
        BinaryNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BinaryNode__ProtoDecoder.meta_operator;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619250s88.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BinaryNode__ProtoDecoder.meta_left;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619250s88.LIZIZ = (C1619360s8J) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BinaryNode__ProtoDecoder.meta_right;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1619250s88.LIZJ = (C1619360s8J) dataNode.get(interfaceC21252217zR3);
        }
        return c1619250s88;
    }
}
