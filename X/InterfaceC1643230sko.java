package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Single;
import java.util.List;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.SettingService")
/* renamed from: X.0sko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643230sko extends AioContainerService {
    @BindsRpc(rpcName = "getClientSetting")
    Single<C634602Sv> getClientSettingAsync(@RpcParam(paramName = "type") int i, @RpcParam(paramName = "key") String str);

    @BindsRpc(rpcName = "getClientSettingList")
    Single<C634502Su> getClientSettingList(@RpcParam(paramName = "params") List<? extends InterfaceC21126317f8> list);
}
