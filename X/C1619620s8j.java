package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.RuleDetail__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619620s8j {
    public static C1619690s8q LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619690s8q c1619690s8q = new C1619690s8q();
        RuleDetail__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RuleDetail__ProtoDecoder.meta_ast_rule;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619690s8q.LIZ = (C1619510s8Y) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RuleDetail__ProtoDecoder.meta_json_rule;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619690s8q.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c1619690s8q;
    }
}
