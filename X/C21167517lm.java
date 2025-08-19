package X;

import com.bytedance.android.live.recharge.RechargeCenter;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import com.bytedance.android.live.recharge.platform.service.PayService;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17lm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21167517lm implements C07VH, InterfaceC21163417l7 {
    public final PayService a;
    public final C21167017lh b;
    public final C21167417ll c;
    public final C21165917lW d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static int LIZJ() {
        ExchangeInfo exchangeInfo = RechargeCenter.getInstance().getExchangeInfo();
        if (exchangeInfo != null) {
            return exchangeInfo.getExchangeBalance();
        }
        return 0;
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZ(C21174517mu order) {
        Intrinsics.checkNotNullParameter(order, "order");
        if (!order.LIZ.LIZJ().LIZIZ() || C21146617iP.LIZIZ() || !order.LIZIZ.LJ) {
            return;
        }
        order.LIZIZ(this);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.17ll] */
    public C21167517lm(PayService payService, C21167017lh exchangeService) {
        Intrinsics.checkNotNullParameter(payService, "payService");
        Intrinsics.checkNotNullParameter(exchangeService, "exchangeService");
        this.a = payService;
        this.b = exchangeService;
        this.c = new InterfaceC21186917ou() { // from class: X.17ll
            @Override // X.InterfaceC21186917ou
            public final void LIZ(C21174517mu order) {
                Intrinsics.checkNotNullParameter(order, "order");
            }

            public final void LIZLLL(Order order, C21174417mt c21174417mt) {
                String str;
                AbstractC21156117jw deal = order.getDeal();
                IExchangeService.ExchangeApiType exchangeApiTypeLIZIZ = C21167617ln.LIZIZ(order.getDeal());
                if (C20470314wc.LIZ()) {
                    str = "v1";
                } else {
                    str = "";
                }
                this.a.b.LJJIL(new C21170917mK(deal, exchangeApiTypeLIZIZ, str, false, 14), order.LIZ(), new C21175717n6(c21174417mt));
            }

            @Override // X.InterfaceC21186917ou
            public final void LIZIZ(Order order, C21174417mt handle) {
                Intrinsics.checkNotNullParameter(order, "order");
                Intrinsics.checkNotNullParameter(handle, "handle");
                this.a.getClass();
                int iLIZJ = C21167517lm.LIZJ();
                C21185317oe c21185317oe = (C21185317oe) C21146617iP.LJIILL.getValue(null, C21146617iP.LIZ[13]);
                if (c21185317oe.LIZIZ() != 0 && !C20470314wc.LIZ()) {
                    if (c21185317oe.LIZIZ() == 1) {
                        if (iLIZJ >= order.getDeal().LJI()) {
                            LIZJ(order, handle, 1L);
                            return;
                        } else {
                            LIZJ(order, handle, 0L);
                            return;
                        }
                    }
                    if (c21185317oe.LIZIZ() != 2) {
                        return;
                    }
                    if (iLIZJ >= order.getDeal().LJI()) {
                        if (order.getDeal().LJ() <= c21185317oe.LIZ()) {
                            LIZLLL(order, handle);
                            return;
                        } else {
                            LIZJ(order, handle, 1L);
                            return;
                        }
                    }
                    LIZJ(order, handle, 0L);
                    return;
                }
                if (iLIZJ >= order.getDeal().LJI()) {
                    LIZLLL(order, handle);
                } else {
                    LIZJ(order, handle, 0L);
                }
            }

            public final void LIZJ(Order order, C21174417mt c21174417mt, long j) {
                this.a.getClass();
                int iLIZJ = C21167517lm.LIZJ();
                if (j > 0) {
                    C21166217lZ c21166217lZ = order.LIZ().LIZ;
                    c21166217lZ.getClass();
                    c21166217lZ.g.LIZIZ(c21166217lZ, ProfileManager.VERSION, C21166217lZ.i[5]);
                    this.a.a.LIZ(order.getDeal(), order.LIZ(), new C21175617n5(c21174417mt), (int) (order.getDeal().LJI() - j));
                    return;
                }
                this.a.a.LIZ(order.getDeal(), order.LIZ(), new C21175617n5(c21174417mt), iLIZJ);
            }
        };
        this.d = new C21165917lW(this);
    }

    @Override // X.InterfaceC21186917ou
    public final void LIZIZ(Order order, C21174417mt handle) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(handle, "handle");
        if (order.LIZ().LJFF) {
            handle.Pg(this.c);
        } else {
            handle.Pg(this.d);
        }
    }
}
