package X;

import com.bytedance.android.livesdk.feed.feed.ItemTabExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFC, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFC {
    public static C2284801EOl LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2284801EOl c2284801EOl = new C2284801EOl();
        ItemTabExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ItemTabExtra__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2284801EOl.a = (String) dataNode.get(interfaceC21252217zR);
        }
        return c2284801EOl;
    }
}
