package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftGroupDataUseCase")
/* renamed from: X.16yB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20989616yB extends AioContainerService {
    @BindsRpc(rpcName = "ObservableSelectGroupCard")
    Observable<C1651190sxe> ObservableSelectGroupCard();
}
