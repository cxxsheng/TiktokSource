package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Unit;

@BindsService(serviceFullName = "webcast.revenue.biz.demo.DemoService")
/* renamed from: X.17WA, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17WA extends AioContainerService {
    @BindsRpc(rpcName = "Hello")
    C21141417hZ hello(@RpcParam(paramName = "my_name") String str);

    @BindsRpc(rpcName = "HelloStream")
    Observable<C21141417hZ> helloStream(@RpcParam(paramName = "my_name") String str);

    @BindsRpc(rpcName = "HelloStreamActiveClose")
    Observable<C21141417hZ> helloStreamActiveClose();

    @BindsRpc(rpcName = "HelloStreamPassiveClose")
    Observable<C21141417hZ> helloStreamPassiveClose();

    @BindsRpc(rpcName = "HelloThrowBizError")
    void helloThrowBizError();

    @BindsRpc(rpcName = "HelloThrowInternalError")
    Single<Unit> helloThrowInternalError();

    @BindsRpc(rpcName = "NativeTriggerBizError")
    Single<Unit> nativeTriggerBizError();

    @BindsRpc(rpcName = "NativeTriggerHello")
    Single<Unit> nativeTriggerHello();

    @BindsRpc(rpcName = "NativeTriggerHelloStream")
    Single<Unit> nativeTriggerHelloStream();

    @BindsRpc(rpcName = "NativeTriggerNoSuchMethod")
    Single<Unit> nativeTriggerNoSuchMethod();

    @BindsRpc(rpcName = "NativeTriggerNoSuchService")
    Single<Unit> nativeTriggerNoSuchService();

    @BindsRpc(rpcName = "NativeTriggerStreamActiveClose")
    Single<Unit> nativeTriggerStreamActiveClose(@RpcParam(paramName = "my_name") String str);

    @BindsRpc(rpcName = "NativeTriggerStreamPassiveClose")
    Single<Unit> nativeTriggerStreamPassiveClose(@RpcParam(paramName = "my_name") String str);
}
