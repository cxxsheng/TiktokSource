package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.revlink.RevlinkExtraService")
/* renamed from: X.0skr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643260skr extends AioContainerService {
    @BindsRpc(rpcName = "DismissNativePanel")
    void dismissNativePanel(@RpcParam(paramName = "panel_type") int i);

    @BindsRpc(rpcName = "OpenPanel")
    void openPanel(@RpcParam(paramName = "panel_type") int i);

    @BindsRpc(rpcName = "ShowTipsOnPkIcon")
    void showTipsOnPkIcon(@RpcParam(paramName = "tip_string") String str);
}
