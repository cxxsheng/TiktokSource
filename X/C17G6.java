package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.room.RoomService")
/* renamed from: X.17G6, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17G6 extends AioContainerService {
    @BindsRpc(rpcName = "GetCurrentRoom")
    Single<C17G7> getCurrentRoom();

    @BindsRpc(rpcName = "GetOrientation")
    Single<C17G8> getOrientation();
}
