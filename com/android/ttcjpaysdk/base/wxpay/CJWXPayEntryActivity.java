package com.android.ttcjpaysdk.base.wxpay;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInWXPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelpay.PayResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;

/* loaded from: classes35.dex */
public class CJWXPayEntryActivity extends Activity implements IWXAPIEventHandler {
    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public final void onReq(BaseReq baseReq) {
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        LIZ(getIntent());
        finish();
    }

    public void LIZ(Intent intent) {
        Object currentSessionApi = ((PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class)).getCurrentSessionApi();
        if (currentSessionApi instanceof IWXAPI) {
            ((IWXAPI) currentSessionApi).handleIntent(intent, this);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException unused) {
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        LIZ(getIntent());
        finish();
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public final void onResp(BaseResp baseResp) {
        if (baseResp.getType() == 5) {
            PlugInWXPayService plugInWXPayService = (PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class);
            Object objCurrentSession = plugInWXPayService.currentSession();
            if (baseResp instanceof PayResp) {
                objCurrentSession = plugInWXPayService.getWxSession(((PayResp) baseResp).prepayId);
            }
            if (objCurrentSession != null) {
                plugInWXPayService.notifyResult(objCurrentSession, String.valueOf(baseResp.errCode));
                if (plugInWXPayService.isWXPaySession(objCurrentSession)) {
                    finish();
                    overridePendingTransition(0, 0);
                }
            }
        }
    }
}
