package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import java.util.Map;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.TeaLogService")
/* renamed from: X.0syP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651660syP extends AioContainerService, InterfaceC1610706Cg {
    @BindsRpc(rpcName = "SendLog")
    void sendLog(@RpcParam(paramName = "event_name") String str, @RpcParam(paramName = "params") Map<String, String> map);
}
