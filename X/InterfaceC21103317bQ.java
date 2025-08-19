package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftTopPanelDataUseCase")
/* renamed from: X.17bQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21103317bQ extends AioContainerService {
    @BindsRpc(rpcName = "ObserveAboveComponentSize")
    Observable<C21103417bR> observeAboveComponentSize();
}
