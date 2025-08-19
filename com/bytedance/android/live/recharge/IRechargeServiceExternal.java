package com.bytedance.android.live.recharge;

import X.C21155217jn;
import X.InterfaceC21148917im;
import X.InterfaceC21151517jC;
import X.InterfaceC275950Akw;
import X.InterfaceC945740abp;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.event.ShowPayCancelChargePanelEvent;

@ServiceLookup("com.bytedance.android.live.revenue.service.recharge.RechargeServiceWrapper")
/* loaded from: classes39.dex */
public interface IRechargeServiceExternal extends IService {
    void clearCurrentRechargeCacheDataObject();

    void fetchAutoExchangeStatus(int i);

    InterfaceC275950Akw getCJExternalService();

    RechargeCurrentCacheData getCurrentRechargeCacheDataObject();

    IAutoExchangeService getExchangeUtils();

    InterfaceC945740abp getRechargeJsFactory();

    boolean isRechargeDialogShowing();

    InterfaceC21148917im rechargeCenter();

    void showPayCancelChargePanel(Context context, ShowPayCancelChargePanelEvent showPayCancelChargePanelEvent);

    DialogFragment showRechargeDialogFragment(Context context, C21155217jn c21155217jn, InterfaceC21151517jC interfaceC21151517jC);

    DialogFragment showRechargeDialogFragment(Context context, Bundle bundle, InterfaceC21151517jC interfaceC21151517jC);
}
