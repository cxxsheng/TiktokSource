package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.tab.GiftTabDataUseCase")
/* renamed from: X.0sxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651050sxQ extends AioContainerService {
    @BindsRpc(rpcName = "ObserveTabList")
    Observable<C1651730syW> observeTabList();
}
