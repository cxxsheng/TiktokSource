package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.expansion_controls.RechargeDataUseCase")
/* renamed from: X.0swO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1650410swO extends AioContainerService {
    @BindsRpc(rpcName = "ObserveRechargeIconInfo")
    Observable<C21196817qV> observeRechargeIconInfo();
}
