package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.TraceService")
/* renamed from: X.0skg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643150skg extends AioContainerService, InterfaceC1610706Cg {
    @BindsRpc(rpcName = "Monitor")
    void monitor(InterfaceC1643070skY interfaceC1643070skY);
}
