package X;

import com.bytedance.android.live.recharge.panel.aio.PanelProperties;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.panel.RechargePanelService")
/* renamed from: X.17kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21159017kP extends AioContainerService {
    @BindsRpc(rpcName = "EnsureRechargeAgreementAccepted")
    Single<PanelProperties> ensureRechargeAgreementAccepted();

    @BindsRpc(rpcName = "ObservePanelProperties")
    BehaviorObservable<PanelProperties> observePanelProperties();

    @BindsRpc(rpcName = "UpdatePanelProperties")
    void updatePanelProperties(PanelProperties panelProperties);
}
