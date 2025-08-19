package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftBuffCardService")
/* renamed from: X.17I2, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17I2 extends AioContainerService, C07VH {
    @BindsRpc(rpcName = "ObserveCurrentSelectCard")
    Observable<C20019213El> observeCurrentSelectCard();
}
