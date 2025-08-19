package X;

import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.kmp.dialog.ShowGiftDialogDataUseCase")
/* renamed from: X.17r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21199917r0 extends AioContainerService {
    @BindsRpc(rpcName = "GetInitialPanelInfo")
    C1651800syd getInitialPanelInfo();

    @BindsRpc(rpcName = "ObserveCashExchangeInfo")
    BehaviorObservable<C20830216Wj> observeCashExchangeInfo();

    @BindsRpc(rpcName = "ObserveCurrentTab")
    BehaviorObservable<C745440T5v> observeCurrentTab();

    @BindsRpc(rpcName = "ObserveDialogList")
    BehaviorObservable<InterfaceC21219517uA> observeDialogList();

    @BindsRpc(rpcName = "ObserveGiftCombo")
    BehaviorObservable<C21224117uu> observeGiftCombo();

    @BindsRpc(rpcName = "ObserveGiftPosition")
    BehaviorObservable<C21223017uj> observeGiftPosition();

    @BindsRpc(rpcName = "ObservePanelBackgroundInfo")
    BehaviorObservable<C262680ABb> observePanelBackgroundInfo();

    @BindsRpc(rpcName = "ObserveRechargeIconInfo")
    BehaviorObservable<C21223817ur> observeRechargeIconInfo();

    @BindsRpc(rpcName = "ObserveShowImage")
    BehaviorObservable<C21224417ux> observeShowImage(@RpcParam(paramName = "gift_position") int i, @RpcParam(paramName = "tab_position") int i2);
}
