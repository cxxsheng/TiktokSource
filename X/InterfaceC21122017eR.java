package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Single;
import kotlin.Unit;

@BindsService(serviceFullName = "core.service.DynamicHostService")
/* renamed from: X.17eR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21122017eR extends AioContainerService {
    @BindsRpc(rpcName = "NotifyRoomState")
    Single<Unit> notifyRoomState(@RpcParam(paramName = "state") int i);
}
