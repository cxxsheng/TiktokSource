package X;

import com.bytedance.android.livesdkapi.depend.model.backtrace.AnchorBackRecordData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AN6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AN6 {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorBackRecordData__ProtoDecoder.META;
    }

    public static C0AN7 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AN7 c0an7 = new C0AN7();
        AnchorBackRecordData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorBackRecordData__ProtoDecoder.meta_approximate_wait_seconds;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0an7.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorBackRecordData__ProtoDecoder.meta_wait_timeout_seconds;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0an7.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorBackRecordData__ProtoDecoder.meta_execution_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0an7.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c0an7;
    }
}
