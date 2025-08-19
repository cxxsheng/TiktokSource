package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.room.GlobalRoomService")
/* renamed from: X.17Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21063317Oa extends AioContainerService {
    @BindsRpc(rpcName = "ObserveCoreRoomInfo")
    Observable<C17WK> observeCoreRoomInfo();
}
