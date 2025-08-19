package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftDIYCardService")
/* renamed from: X.17I3, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17I3 extends AioContainerService, C07VH {
    @BindsRpc(rpcName = "ObserveCurrentSelectCard")
    Observable<C1652590szu> observeCurrentSelectCard();
}
