package com.bytedance.android.live.revenue.service.recharge;

import X.C21155217jn;
import X.InterfaceC21148917im;
import X.InterfaceC21151517jC;
import X.InterfaceC21151817jF;
import X.InterfaceC275950Akw;
import X.InterfaceC945740abp;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.recharge.RechargeService;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.revenue.service.base.RevenueExposedWrapperBase;
import com.bytedance.android.livesdk.chatroom.event.ShowPayCancelChargePanelEvent;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class RechargeServiceWrapper extends RevenueExposedWrapperBase<IRechargeService> implements IRechargeServiceExternal {
    public RechargeServiceWrapper() {
        super(IRechargeService.class);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public InterfaceC945740abp getRechargeJsFactory() {
        return new InterfaceC945740abp() { // from class: X.17j5
            @Override // X.InterfaceC945740abp
            public final Map<String, IJavaMethod> LIZ(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
                this.LIZ.getRealInstance().getRechargeJsFactory().getClass();
                return RechargeService.lambda$getRechargeJsFactory$0(weakReference, iESJsBridge);
            }
        };
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public void clearCurrentRechargeCacheDataObject() {
        getRealInstance().clearCurrentRechargeCacheDataObject();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public InterfaceC275950Akw getCJExternalService() {
        InterfaceC275950Akw cJExternalService = getRealInstance().getCJExternalService();
        Intrinsics.checkNotNullExpressionValue(cJExternalService, "getCJExternalService(...)");
        return cJExternalService;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public RechargeCurrentCacheData getCurrentRechargeCacheDataObject() {
        RechargeCurrentCacheData currentRechargeCacheDataObject = getRealInstance().getCurrentRechargeCacheDataObject();
        Intrinsics.checkNotNullExpressionValue(currentRechargeCacheDataObject, "getCurrentRechargeCacheDataObject(...)");
        return currentRechargeCacheDataObject;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public IAutoExchangeService getExchangeUtils() {
        IAutoExchangeService exchangeUtils = getRealInstance().getExchangeUtils();
        Intrinsics.checkNotNullExpressionValue(exchangeUtils, "getExchangeUtils(...)");
        return exchangeUtils;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public boolean isRechargeDialogShowing() {
        return getRealInstance().isRechargeDialogShowing();
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public InterfaceC21148917im rechargeCenter() {
        InterfaceC21148917im interfaceC21148917imRechargeCenter = getRealInstance().rechargeCenter();
        Intrinsics.checkNotNullExpressionValue(interfaceC21148917imRechargeCenter, "rechargeCenter(...)");
        return interfaceC21148917imRechargeCenter;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public void fetchAutoExchangeStatus(int i) {
        getRealInstance().fetchAutoExchangeStatus(i);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public void showPayCancelChargePanel(Context context, ShowPayCancelChargePanelEvent event) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        getRealInstance().showPayCancelChargePanel(context, event);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public DialogFragment showRechargeDialogFragment(Context context, Bundle bundle, final InterfaceC21151517jC interfaceC21151517jC) {
        return getRealInstance().showRechargeDialogFragment(context, bundle, new InterfaceC21151817jF() { // from class: X.17j9
            @Override // X.InterfaceC21151817jF
            public final /* synthetic */ void LIZ() {
            }

            @Override // X.InterfaceC21151817jF
            public final void LIZIZ(int i, int i2, long j) {
                InterfaceC21151517jC interfaceC21151517jC2 = interfaceC21151517jC;
                if (interfaceC21151517jC2 != null) {
                    interfaceC21151517jC2.LIZ(i);
                }
            }
        });
    }

    @Override // com.bytedance.android.live.recharge.IRechargeServiceExternal
    public DialogFragment showRechargeDialogFragment(Context context, C21155217jn c21155217jn, final InterfaceC21151517jC interfaceC21151517jC) {
        return getRealInstance().showRechargeDialogFragment(context, c21155217jn, new InterfaceC21151817jF() { // from class: X.17j8
            @Override // X.InterfaceC21151817jF
            public final /* synthetic */ void LIZ() {
            }

            @Override // X.InterfaceC21151817jF
            public final void LIZIZ(int i, int i2, long j) {
                InterfaceC21151517jC interfaceC21151517jC2 = interfaceC21151517jC;
                if (interfaceC21151517jC2 != null) {
                    interfaceC21151517jC2.LIZ(i);
                }
            }
        });
    }
}
