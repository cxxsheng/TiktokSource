package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.CallNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619560s8d {
    public static C1619390s8M LIZ(FlexDataNode dataNode) {
        List<C1619360s8J> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619390s8M c1619390s8M = new C1619390s8M();
        CallNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CallNode__ProtoDecoder.meta_caller;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619390s8M.LIZ = (C1619310s8E) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CallNode__ProtoDecoder.meta_arguments;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (c1619390s8M.LIZIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c1619390s8M;
        }
        c1619390s8M.LIZIZ = arrayList;
        return c1619390s8M;
    }
}
