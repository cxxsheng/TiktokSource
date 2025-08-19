package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import java.util.List;
import java.util.Map;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.et.RechargeEventTrackerService")
/* renamed from: X.17MY, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17MY extends AioContainerService {
    @BindsRpc(rpcName = "ReportEvent")
    void reportEvent(@RpcParam(paramName = "event_name") String str, @RpcParam(paramName = "event_properties") Map<String, String> map, @RpcParam(paramName = "event_context") List<? extends Object> list);
}
