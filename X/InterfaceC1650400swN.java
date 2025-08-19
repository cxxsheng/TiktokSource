package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftActivityProgressDataUseCase")
/* renamed from: X.0swN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1650400swN extends AioContainerService {
    @BindsRpc(rpcName = "ObserveGiftPanelTopBar")
    Observable<C1650650swm> observeGiftPanelTopBar();
}
