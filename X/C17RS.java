package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.StorageService")
/* renamed from: X.17RS, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17RS extends AioContainerService {
    @BindsRpc(rpcName = "GetStorage")
    C17RT getStorage(@RpcParam(paramName = "key") String str);

    @BindsRpc(rpcName = "RemoveStorage")
    void removeStorage(@RpcParam(paramName = "key") String str);

    @BindsRpc(rpcName = "SetStorage")
    void setStorage(@RpcParam(paramName = "key") String str, @RpcParam(paramName = "value") String str2);
}
