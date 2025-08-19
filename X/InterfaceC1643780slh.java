package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.GiftDataService")
/* renamed from: X.0slh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643780slh extends AioContainerService {
    @BindsRpc(rpcName = "CheckGiftResourceReadyById")
    C1643800slj checkGiftResourceReadyById(@RpcParam(paramName = "gift_id") long j);

    @BindsRpc(rpcName = "GetGiftById")
    C1643790sli getGiftById(@RpcParam(paramName = "gift_id") long j);
}
