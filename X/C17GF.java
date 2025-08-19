package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftOperationDataUseCase")
/* renamed from: X.17GF, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17GF extends AioContainerService {
    @BindsRpc(rpcName = "ObserveCurrentTopViewMode")
    Observable<C1665580tKr> observeCurrentTopViewMode();
}
