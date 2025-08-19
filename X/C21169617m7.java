package X;

import com.bytedance.android.live.recharge.order.Order;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21169617m7 implements C07VH, InterfaceC21186917ou {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZ(C21174517mu order) {
        Intrinsics.checkNotNullParameter(order, "order");
        if (((Boolean) C21146617iP.LJIJJ.getValue(null, C21146617iP.LIZ[18])).booleanValue() && !((InterfaceC21191817ph) C658270Pl8.LIZ(InterfaceC21191817ph.class)).isFinancialVisible()) {
            order.LIZIZ(this);
        }
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZIZ(Order order, C21174417mt handle) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(handle, "handle");
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119986, C633220Olp.LIZ());
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        handle.Sg(new C21170717mI(strLJJIIJ));
    }
}
