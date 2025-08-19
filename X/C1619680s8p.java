package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.StringNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619680s8p {
    public static C1619330s8G LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619330s8G c1619330s8G = new C1619330s8G();
        StringNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = StringNode__ProtoDecoder.meta_value;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619330s8G.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1619330s8G;
    }
}
