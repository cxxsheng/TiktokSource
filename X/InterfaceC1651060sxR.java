package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.GiftExtraService")
/* renamed from: X.0sxR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651060sxR extends AioContainerService {
    @BindsRpc(rpcName = "ObserveGiftExtraInfoById")
    Observable<C1651100sxV> observeGiftExtraInfoById(@RpcParam(paramName = "gift_id") long j, @RpcParam(paramName = "pb_definition") String str, @RpcParam(paramName = "fq_name") String str2);

    @BindsRpc(rpcName = "UpdateGiftExtraInfoById")
    Single<C1651080sxT> updateGiftExtraInfoById(@RpcParam(paramName = "gift_id") List<Long> list);
}
