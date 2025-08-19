package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.ToastService")
/* renamed from: X.0skp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643240skp extends AioContainerService, InterfaceC1610706Cg {
    @BindsRpc(rpcName = "ShowIconToast")
    void showIconToast(@RpcParam(paramName = "text") String str, @RpcParam(paramName = "status") String str2);

    @BindsRpc(rpcName = "ShowImageToast")
    void showImageToast(@RpcParam(paramName = "text") String str, @RpcParam(paramName = "image") String str2);

    @BindsRpc(rpcName = "ShowPromptToast")
    void showPromptToast(@RpcParam(paramName = "text") String str);
}
