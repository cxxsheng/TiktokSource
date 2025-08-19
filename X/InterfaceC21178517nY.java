package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.incentive.exchange.IncentiveExchangeService")
/* renamed from: X.17nY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21178517nY extends AioContainerService {
    @BindsRpc(rpcName = "ObserveExchangeInfo")
    Observable<C21180917nw> observeExchangeInfo();

    @BindsRpc(rpcName = "UpdateExchangeInfo")
    Single<C21180917nw> updateExchangeInfo(C21190517pU c21190517pU);
}
