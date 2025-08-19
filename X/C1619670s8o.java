package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.IdentifierNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619670s8o {
    public static C1619310s8E LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619310s8E c1619310s8E = new C1619310s8E();
        IdentifierNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = IdentifierNode__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619310s8E.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1619310s8E;
    }
}
