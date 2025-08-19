package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import java.util.Map;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftGroupCardActionUseCase")
/* renamed from: X.0sxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651200sxf extends AioContainerService {
    @BindsRpc(rpcName = "SelectGroupCard")
    void selectGroupCard(@RpcParam(paramName = "group_count") int i, @RpcParam(paramName = "group_text") String str, @RpcParam(paramName = "select_gift_id") long j);

    @BindsRpc(rpcName = "sendLog")
    void sendLog(@RpcParam(paramName = "event_name") String str, @RpcParam(paramName = "params") Map<String, String> map);
}
