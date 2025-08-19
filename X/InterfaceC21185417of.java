package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.PrivilegeDataUseCase")
/* renamed from: X.17of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21185417of extends AioContainerService {
    @BindsRpc(rpcName = "ObservePayGrade")
    Observable<C21207217sB> observePayGrade();

    @BindsRpc(rpcName = "ObserveTouchPositionInfo")
    Observable<C21207517sE> observeTouchPositionInfo();
}
