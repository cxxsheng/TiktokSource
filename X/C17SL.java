package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Single;

@BindsService(serviceFullName = "core.service.LazyLoadService")
/* renamed from: X.17SL, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17SL extends AioContainerService {
    @BindsRpc(rpcName = "Load")
    Single<InterfaceC21126217f7> load(C17SM c17sm);
}
