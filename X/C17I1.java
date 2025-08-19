package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.LinkMicStateService")
/* renamed from: X.17I1, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17I1 extends AioContainerService {
    @BindsRpc(rpcName = "GetCurrentLinkMicState")
    C1428930nBA getCurrentLinkMicState();
}
