package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.AstRuleDetail__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619520s8Z {
    public static C1619510s8Y LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619510s8Y c1619510s8Y = new C1619510s8Y();
        AstRuleDetail__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AstRuleDetail__ProtoDecoder.meta_rule;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619510s8Y.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AstRuleDetail__ProtoDecoder.meta_rule_key_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619510s8Y.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AstRuleDetail__ProtoDecoder.meta_root;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1619510s8Y.LIZJ = (C1619360s8J) dataNode.get(interfaceC21252217zR3);
        }
        return c1619510s8Y;
    }
}
