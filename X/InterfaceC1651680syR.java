package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.kmp.dialog.GiftDialogActionUseCase")
/* renamed from: X.0syR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651680syR extends AioContainerService {
    @BindsRpc(rpcName = "ChangeTab")
    void changeTab(@RpcParam(paramName = "tab_position") int i);

    @BindsRpc(rpcName = "ComboCountDownFinish")
    void comboCountDownFinish();

    @BindsRpc(rpcName = "ContinueSendGiftOnDialog")
    void continueSendGiftOnDialog(@RpcParam(paramName = "tab_position") int i, @RpcParam(paramName = "gift_position") int i2, @RpcParam(paramName = "add_combo_num") int i3, @RpcParam(paramName = "gift_id") long j, @RpcParam(paramName = "group_count") int i4, @RpcParam(paramName = "buff_level") int i5, @RpcParam(paramName = "diy_card_info") InterfaceC21221417uT interfaceC21221417uT, @RpcParam(paramName = "prop_params") InterfaceC21218117tw interfaceC21218117tw);

    @BindsRpc(rpcName = "DismissGiftDialog")
    void dismissGiftDialog(@RpcParam(paramName = "source") String str);

    @BindsRpc(rpcName = "EndScrollGiftPanel")
    void endScrollGiftPanel(@RpcParam(paramName = "start_line") int i, @RpcParam(paramName = "end_line") int i2);

    @BindsRpc(rpcName = "FocusOnGiftDialog")
    void focusOnGiftDialog();

    @BindsRpc(rpcName = "SelectGift")
    void selectGift(@RpcParam(paramName = "tab_position") int i, @RpcParam(paramName = "gift_position") int i2, @RpcParam(paramName = "gift_id") long j);

    @BindsRpc(rpcName = "StartScrollGiftPanel")
    void startScrollGiftPanel(@RpcParam(paramName = "start_line") int i, @RpcParam(paramName = "end_line") int i2);

    @BindsRpc(rpcName = "StartSendGiftOnDialog")
    void startSendGiftOnDialog(@RpcParam(paramName = "tab_position") int i, @RpcParam(paramName = "gift_position") int i2, @RpcParam(paramName = "gift_id") long j, @RpcParam(paramName = "buff_level") int i3, @RpcParam(paramName = "group_count") int i4, @RpcParam(paramName = "diy_card_info") InterfaceC21221417uT interfaceC21221417uT, @RpcParam(paramName = "prop_params") InterfaceC21218117tw interfaceC21218117tw);
}
