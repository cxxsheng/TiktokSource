package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import java.util.Map;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.tab.GiftTabActionUseCase")
/* renamed from: X.0swB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1650280swB extends AioContainerService {
    @BindsRpc(rpcName = "ClickTab")
    void clickTab(@RpcParam(paramName = "tab_index") int i, @RpcParam(paramName = "tab_type") int i2, @RpcParam(paramName = "log_extra") Map<String, String> map, @RpcParam(paramName = "order_rule") int i3, @RpcParam(paramName = "related_topic_id") long j);
}
