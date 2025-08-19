package X;

import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "core.service.NativeHostService")
/* renamed from: X.17W5, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17W5 extends AioContainerService {
    @BindsRpc(rpcName = "NotifyServiceCenterState")
    void notifyServiceCenterState(NotifyServiceCenterStateRequest notifyServiceCenterStateRequest, AioCallContext aioCallContext);
}
