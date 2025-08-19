package X;

import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21169817m9 implements C07VH, InterfaceC21163517l8 {
    public final C21167017lh a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21169817m9(C21167017lh exchangeService) {
        Intrinsics.checkNotNullParameter(exchangeService, "exchangeService");
        this.a = exchangeService;
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZ(C21174517mu order) {
        Intrinsics.checkNotNullParameter(order, "order");
        order.LIZIZ(this);
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZIZ(Order order, C21174417mt handle) {
        String str;
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(handle, "handle");
        AbstractC21156117jw deal = order.getDeal();
        IExchangeService.ExchangeApiType exchangeApiTypeLIZIZ = C21167617ln.LIZIZ(order.getDeal());
        if (C20470314wc.LIZ()) {
            str = "v1";
        } else {
            str = "";
        }
        this.a.LJJIL(new C21170917mK(deal, exchangeApiTypeLIZIZ, str, true, 14), order.LIZ(), new C21175717n6(handle));
    }
}
