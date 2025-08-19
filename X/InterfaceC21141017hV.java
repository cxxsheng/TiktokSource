package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Unit;

@BindsService(serviceFullName = "webcast.revenue.biz.demo.DynamicDemoService")
/* renamed from: X.17hV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21141017hV extends AioContainerService {
    @BindsRpc(rpcName = "DynamicHello")
    Single<C21141517ha> dynamicHello(@RpcParam(paramName = "my_name") String str);

    @BindsRpc(rpcName = "DynamicHelloStream")
    Observable<C21141517ha> dynamicHelloStream(@RpcParam(paramName = "my_name") String str);

    @BindsRpc(rpcName = "DynamicHelloStreamActiveClose")
    Observable<C21141517ha> dynamicHelloStreamActiveClose();

    @BindsRpc(rpcName = "DynamicHelloStreamPassiveClose")
    Observable<C21141517ha> dynamicHelloStreamPassiveClose();

    @BindsRpc(rpcName = "DynamicHelloThrowBizError")
    Single<Unit> dynamicHelloThrowBizError();
}
