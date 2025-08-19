package X;

import com.bytedance.android.live.wallet.model.CJOrderInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479000oTv {
    public static C1478990oTu LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1478990oTu c1478990oTu = new C1478990oTu();
        CJOrderInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CJOrderInfo__ProtoDecoder.meta_order_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1478990oTu.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CJOrderInfo__ProtoDecoder.meta_pay_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1478990oTu.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CJOrderInfo__ProtoDecoder.meta_params;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1478990oTu.LIZIZ = (String) dataNode.get(interfaceC21252217zR3);
        }
        return c1478990oTu;
    }
}
