package X;

import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.data.RechargePanelDataUseCase")
/* renamed from: X.17jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21152217jJ extends AioContainerService {
    @BindsRpc(rpcName = "ObserveDealSet")
    BehaviorObservable<C21165417lR> observeDealSet();

    @BindsRpc(rpcName = "RequestDealSet")
    void requestDealSet();
}
