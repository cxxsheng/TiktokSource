package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.trace.RechargePanelSessionService")
/* renamed from: X.17MZ, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17MZ extends AioContainerService {
    @BindsRpc(rpcName = "ReportEvent")
    void reportEvent(C21154217jd c21154217jd);
}
