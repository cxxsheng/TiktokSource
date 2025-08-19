package X;

import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.service.PayService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21172617mb implements C07VH, InterfaceC21186917ou {
    public final PayService a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21172617mb(PayService payService) {
        Intrinsics.checkNotNullParameter(payService, "payService");
        this.a = payService;
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZ(C21174517mu order) {
        Intrinsics.checkNotNullParameter(order, "order");
        order.LIZIZ(this);
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZIZ(Order order, C21174417mt handle) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.a.LIZ(order.getDeal(), order.LIZ(), new C21175617n5(handle), 0);
    }
}
