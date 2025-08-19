package X;

import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.nopassword.NoPasswordService")
/* renamed from: X.17ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21149417ir extends AioContainerService {
    @BindsRpc(rpcName = "ObserveSignInfo")
    BehaviorObservable<C21165117lO> observeSignInfo();

    @BindsRpc(rpcName = "RequestSignInfo")
    void requestSignInfo(@RpcParam(paramName = "amount") Long l);
}
