package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import java.util.Map;

@BindsService(serviceFullName = "webcast.revenue.biz.revlink.CreateLinkService")
/* renamed from: X.16xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20987916xu extends AioContainerService {
    @BindsRpc(rpcName = "Apply")
    void apply(@RpcParam(paramName = "server_extra_params") Map<String, String> map, @RpcParam(paramName = "request_params") C20987716xs c20987716xs, @RpcParam(paramName = "client_params") Map<String, String> map2);

    @BindsRpc(rpcName = "Cancel")
    void cancel(@RpcParam(paramName = "server_extra_params") Map<String, String> map, @RpcParam(paramName = "request_params") C20962116tk c20962116tk, @RpcParam(paramName = "client_params") Map<String, String> map2);

    @BindsRpc(rpcName = "Invite")
    void invite(@RpcParam(paramName = "server_extra_params") Map<String, String> map, @RpcParam(paramName = "request_params") C20987016xl c20987016xl, @RpcParam(paramName = "client_params") Map<String, String> map2);

    @BindsRpc(rpcName = "ObserveApplyMessage")
    Observable<C20988716y2> observeApplyLinkMessage();

    @BindsRpc(rpcName = "ObserveApplyResult")
    Observable<C20989116y6> observeApplyResult();

    @BindsRpc(rpcName = "ObserveCancelMessage")
    Observable<C20988716y2> observeCancelLinkMessage();

    @BindsRpc(rpcName = "ObserveCancelResult")
    Observable<C20989216y7> observeCancelResult();

    @BindsRpc(rpcName = "ObserveInviteMessage")
    Observable<C20988716y2> observeInviteLinkMessage();

    @BindsRpc(rpcName = "ObserveInviteResult")
    Observable<C20988816y3> observeInviteResult();

    @BindsRpc(rpcName = "ObservePermitMessage")
    Observable<C20988716y2> observePermitLinkMessage();

    @BindsRpc(rpcName = "ObservePermitResult")
    Observable<C20988916y4> observePermitResult();

    @BindsRpc(rpcName = "ObserveReplyMessage")
    Observable<C20988716y2> observeReplyLinkMessage();

    @BindsRpc(rpcName = "ObserveReplyResult")
    Observable<C20989016y5> observeReplyResult();

    @BindsRpc(rpcName = "Permit")
    void permit(@RpcParam(paramName = "server_extra_params") Map<String, String> map, @RpcParam(paramName = "request_params") C20988016xv c20988016xv, @RpcParam(paramName = "client_params") Map<String, String> map2);

    @BindsRpc(rpcName = "Reply")
    void reply(@RpcParam(paramName = "server_extra_params") Map<String, String> map, @RpcParam(paramName = "request_params") C20987216xn c20987216xn, @RpcParam(paramName = "client_params") Map<String, String> map2);
}
