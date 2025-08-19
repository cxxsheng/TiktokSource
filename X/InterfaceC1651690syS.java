package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.kmp.dialog.BigGiftComboDialogUseCase")
/* renamed from: X.0syS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651690syS extends AioContainerService {
    @BindsRpc(rpcName = "ContinueSendGift")
    void continueSendGift(@RpcParam(paramName = "add_combo_num") int i);

    @BindsRpc(rpcName = "DismissBigGiftComboDialog")
    void dismissBigGiftComboDialog();
}
