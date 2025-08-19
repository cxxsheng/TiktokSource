package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.expansion_controls.ExpansionControlsDataUseCase")
/* renamed from: X.17bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21104917bg extends AioContainerService {
    @BindsRpc(rpcName = "ObserveExpansionControlsViewWidth")
    Observable<C21105017bh> observeExpansionControlsViewWidth();
}
