package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.GiftReceiverActionUseCase")
/* renamed from: X.0svN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1649780svN extends AioContainerService {
    @BindsRpc(rpcName = "SelectReceiver")
    void selectReceiver(@RpcParam(paramName = "receiver_id") String str);
}
