package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.wallet.RechargeWalletService")
/* renamed from: X.17nH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21176817nH extends AioContainerService {
    @BindsRpc(rpcName = "ObserveBalanceInfo")
    Observable<C21189917pO> observeBalanceInfo();

    @BindsRpc(rpcName = "UpdateBalanceInfo")
    Single<C21189917pO> updateBalanceInfo(C21189817pN c21189817pN);
}
