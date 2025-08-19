package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.deal.RechargeDealService")
/* renamed from: X.17o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21181817o5 extends AioContainerService {
    @BindsRpc(rpcName = "CreateCustomDeal")
    Observable<InterfaceC21165717lU> createCustomDeal(InterfaceC21177117nK interfaceC21177117nK);
}
