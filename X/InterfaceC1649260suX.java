package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.GiftReceiverDataService")
/* renamed from: X.0suX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1649260suX extends AioContainerService {
    @BindsRpc(rpcName = "ObserveCurrentReceiver")
    Observable<C1649280suZ> observeCurrentReceiver();

    @BindsRpc(rpcName = "ObserveEntranceReceiverList")
    Observable<C1649290sua> observeEntranceReceiverList();

    @BindsRpc(rpcName = "ObserveReceiverMode")
    Observable<C1649300sub> observeReceiverMode();
}
