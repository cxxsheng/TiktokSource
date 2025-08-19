package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.operation.OperationTopicService")
/* renamed from: X.0szv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1652600szv extends AioContainerService {
    @BindsRpc(rpcName = "ClickSearch")
    void clickSearch();

    @BindsRpc(rpcName = "ObserveCurrentSelectTopic")
    Observable<C100R> observeCurrentSelectTopic();

    @BindsRpc(rpcName = "ObserveUpdateAllTopic")
    Observable<C1652380szZ> observeTopicDataChange();

    @BindsRpc(rpcName = "SelectTopic")
    void selectTopic(@RpcParam(paramName = "topic_id") long j, @RpcParam(paramName = "page_type") long j2);
}
