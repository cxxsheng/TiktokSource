package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ConditionNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619540s8b {
    public static C1619260s89 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619260s89 c1619260s89 = new C1619260s89();
        ConditionNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ConditionNode__ProtoDecoder.meta_condition;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619260s89.LIZ = (C1619360s8J) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ConditionNode__ProtoDecoder.meta_then;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619260s89.LIZIZ = (C1619360s8J) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ConditionNode__ProtoDecoder.meta_otherwise;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1619260s89.LIZJ = (C1619360s8J) dataNode.get(interfaceC21252217zR3);
        }
        return c1619260s89;
    }
}
