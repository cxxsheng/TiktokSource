package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.expansion_controls.RechargeActionUseCase")
/* renamed from: X.0stB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1648420stB extends AioContainerService {
    @BindsRpc(rpcName = "OpenRechargeDialog")
    void openRechargeDialog();
}
