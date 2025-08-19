package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.ExchangeDataUseCase")
/* renamed from: X.0swM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1650390swM extends AioContainerService {
    @BindsRpc(rpcName = "ObserveExchangeInfo")
    Observable<C21178717na> observeExchangeInfo();
}
