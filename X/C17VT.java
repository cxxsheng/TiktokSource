package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.user.UserService")
/* renamed from: X.17VT, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17VT extends AioContainerService {
    @BindsRpc(rpcName = "GetCurrentUser")
    Single<C21081817Vd> getCurrentUserSingle();

    @BindsRpc(rpcName = "ObserveCurrentUserInfo")
    Observable<C17VZ> observeCurrentUserInfo();
}
