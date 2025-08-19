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
/* renamed from: X.17es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21124717es extends InterfaceC21124817et, AioContainerService {
    InterfaceC21121717eO LLIIIILZ(@RpcParam(paramName = "schema") String str);

    @Override // X.InterfaceC21124817et
    @BindsRpc(rpcName = "CloseSelf")
    /* synthetic */ Single<Unit> closeSelfAsync(AioCallContext aioCallContext);

    @Override // X.InterfaceC21124817et
    @BindsRpc(rpcName = "OpenSchema")
    /* synthetic */ Single<InterfaceC21121717eO> handleSchemeAsync(AioCallContext aioCallContext, @RpcParam(paramName = "schema") String str);

    @Override // X.InterfaceC21124817et
    @BindsRpc(rpcName = "ObserveUIHandleStatus")
    /* synthetic */ Observable<UIHandleStatus> observeUIHandleStatus(InterfaceC21125117ew interfaceC21125117ew);

    @Override // X.InterfaceC21124817et
    @BindsRpc(rpcName = "OpenHybridDialog")
    /* synthetic */ Single<InterfaceC21125117ew> openHybridDialogAsync(AioCallContext aioCallContext, @RpcParam(paramName = "schema") String str, @RpcParam(paramName = "config") InterfaceC21126117f6 interfaceC21126117f6);
}
