package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "webcast.revenue.biz.luckyBox.LuckyBoxRouterService")
/* renamed from: X.17RI, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17RI extends AioContainerService, C07VH {
    @BindsRpc(rpcName = "OpenGrabLuckyBoxView")
    void openGrabLuckyBoxView();

    @BindsRpc(rpcName = "OpenSendLuckyBoxView")
    void openSendLuckyBoxView();
}
