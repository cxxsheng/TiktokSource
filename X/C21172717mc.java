package X;

import com.bytedance.android.live.wallet.model.queryorder.CheckOrderData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21172717mc {
    public static C19913212ox LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C19913212ox c19913212ox = new C19913212ox();
        CheckOrderData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CheckOrderData__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c19913212ox.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CheckOrderData__ProtoDecoder.meta_money;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c19913212ox.LIZIZ = (Long) dataNode.get(interfaceC21252217zR2);
        }
        return c19913212ox;
    }
}
