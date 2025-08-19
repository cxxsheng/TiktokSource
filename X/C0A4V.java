package X;

import com.bytedance.android.live.wallet.model.WalletCouponDetailBean__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A4V, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4V {
    public static C0A4W LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A4W c0a4w = new C0A4W();
        WalletCouponDetailBean__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = WalletCouponDetailBean__ProtoDecoder.meta_discount;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a4w.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = WalletCouponDetailBean__ProtoDecoder.meta_product;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0a4w.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c0a4w;
    }
}
