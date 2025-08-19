package com.bytedance.android.live.recharge;

import X.C21155217jn;
import X.InterfaceC1610706Cg;
import X.InterfaceC1648280ssx;
import X.InterfaceC21148917im;
import X.InterfaceC21151317jA;
import X.InterfaceC21151417jB;
import X.InterfaceC21151817jF;
import X.InterfaceC275950Akw;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.event.ShowPayCancelChargePanelEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.live.revenue.service.recharge.RechargeServiceKt")
/* loaded from: classes39.dex */
public interface IRechargeService extends InterfaceC21151417jB, InterfaceC1610706Cg, IService {
    /* synthetic */ void clearCurrentRechargeCacheDataObject();

    @Override // X.InterfaceC21151417jB
    /* synthetic */ void fetchAutoExchangeStatus(int i);

    /* synthetic */ InterfaceC275950Akw getCJExternalService();

    InterfaceC1648280ssx getCashExchangeDelegate(View view, List<View> list, TextView textView, Function1<Integer, Unit> function1, int i, Context context);

    @Override // X.InterfaceC21151417jB
    /* synthetic */ RechargeCurrentCacheData getCurrentRechargeCacheDataObject();

    /* synthetic */ IAutoExchangeService getExchangeUtils();

    /* synthetic */ InterfaceC21151317jA getRechargeJsFactory();

    @Override // X.InterfaceC21151417jB
    /* synthetic */ List getRechargeLynxBehaviorList();

    /* synthetic */ boolean isRechargeDialogShowing();

    @Override // X.InterfaceC21151417jB
    /* synthetic */ InterfaceC21148917im rechargeCenter();

    /* synthetic */ void showPayCancelChargePanel(Context context, ShowPayCancelChargePanelEvent showPayCancelChargePanelEvent);

    /* synthetic */ DialogFragment showRechargeDialogFragment(Context context, C21155217jn c21155217jn, InterfaceC21151817jF interfaceC21151817jF);

    /* synthetic */ DialogFragment showRechargeDialogFragment(Context context, Bundle bundle, InterfaceC21151817jF interfaceC21151817jF);
}
