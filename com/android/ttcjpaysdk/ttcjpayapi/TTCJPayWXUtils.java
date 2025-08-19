package com.android.ttcjpaysdk.ttcjpayapi;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInWXPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelpay.PayResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;

/* loaded from: classes35.dex */
public class TTCJPayWXUtils {
    public static boolean isFromTTCJPay() {
        return ((PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class)).isFromCJPay();
    }

    public static void handleIntent(Intent intent, IWXAPIEventHandler iWXAPIEventHandler) {
        Object currentSessionApi = ((PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class)).getCurrentSessionApi();
        if (currentSessionApi instanceof IWXAPI) {
            ((IWXAPI) currentSessionApi).handleIntent(intent, iWXAPIEventHandler);
        }
    }

    public static void handleResp(Activity activity, BaseResp baseResp) {
        if (activity != null && baseResp.getType() == 5) {
            PlugInWXPayService plugInWXPayService = (PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class);
            Object objCurrentSession = plugInWXPayService.currentSession();
            if (baseResp instanceof PayResp) {
                objCurrentSession = plugInWXPayService.getWxSession(((PayResp) baseResp).prepayId);
            }
            if (objCurrentSession != null) {
                plugInWXPayService.notifyResult(objCurrentSession, String.valueOf(baseResp.errCode));
            }
        }
    }
}
