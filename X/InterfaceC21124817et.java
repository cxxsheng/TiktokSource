package X;

import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Unit;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.RouterService")
/* renamed from: X.17et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21124817et extends InterfaceC1610706Cg, AioContainerService {
    @BindsRpc(rpcName = "CloseSelf")
    Single<Unit> closeSelfAsync(AioCallContext aioCallContext);

    @BindsRpc(rpcName = "OpenSchema")
    Single<InterfaceC21121717eO> handleSchemeAsync(AioCallContext aioCallContext, @RpcParam(paramName = "schema") String str);

    @BindsRpc(rpcName = "ObserveUIHandleStatus")
    Observable<UIHandleStatus> observeUIHandleStatus(InterfaceC21125117ew interfaceC21125117ew);

    @BindsRpc(rpcName = "OpenHybridDialog")
    Single<InterfaceC21125117ew> openHybridDialogAsync(AioCallContext aioCallContext, @RpcParam(paramName = "schema") String str, @RpcParam(paramName = "config") InterfaceC21126117f6 interfaceC21126117f6);
}
