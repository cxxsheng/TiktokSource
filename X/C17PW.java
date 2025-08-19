package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.TimeService")
/* renamed from: X.17PW, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17PW extends AioContainerService, InterfaceC1610706Cg {
    @BindsRpc(rpcName = "GetServerTimestamp")
    Single<C17PY> getServerTimestamp();
}
