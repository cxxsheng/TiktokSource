package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.order.RechargeOrderService")
/* renamed from: X.17o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21181917o6 extends AioContainerService {
    @BindsRpc(rpcName = "BuyDiamond")
    Observable<C21181317o0> buyDiamond(InterfaceC21171617mR interfaceC21171617mR);
}
