package X;

import com.bytedance.android.live.anchorlink.network.model.RivalsLogPbExtra__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AML, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AML {
    public static InterfaceC21248117ym LIZIZ() {
        return RivalsLogPbExtra__ProtoDecoder.META;
    }

    public static C0AMM LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AMM c0amm = new C0AMM();
        RivalsLogPbExtra__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RivalsLogPbExtra__ProtoDecoder.meta_log_pb;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0amm.a = (C0AMO) dataNode.get(interfaceC21252217zR);
        }
        return c0amm;
    }
}
