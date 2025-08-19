package com.bytedance.android.annie.xbridge.mix;

import O.O;
import X.AbstractC1429300nBl;
import X.AbstractC1429360nBr;
import X.InterfaceC1429290nBk;
import X.InterfaceC1429310nBm;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public abstract class BaseA2BBridgeMethod extends AbstractC1429360nBr implements ByteXGenericLifecycleObserver {
    public final boolean needCallback;

    public void handle(JSONObject params, InterfaceC1429310nBm iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public boolean getNeedCallback() {
        return this.needCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseA2BBridgeMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.InterfaceC1505790pB8
    public void handle(JSONObject params, final InterfaceC1429290nBk callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handle(params, new AbstractC1429300nBl() { // from class: X.0nBj
            @Override // X.InterfaceC1429310nBm
            public final void LIZ(Object obj) throws JSONException {
                JSONObject jSONObjectLIZ = JSB2ConvertUtilsKt.LIZ(obj);
                if (jSONObjectLIZ != null) {
                    callback.LIZ(jSONObjectLIZ);
                } else {
                    callback.LIZ(C1429320nBn.LIZJ(obj));
                }
            }

            @Override // X.InterfaceC1429310nBm
            public final void onRawResult(JSONObject jSONObject) throws JSONException {
                InterfaceC1429290nBk interfaceC1429290nBk = callback;
                if (jSONObject != null) {
                    if (IConditionCallKt.enableAnnieXIgnoreJSB2Failure()) {
                        jSONObject.put("ignoreJSB2Error", 1);
                    }
                } else {
                    jSONObject = null;
                }
                interfaceC1429290nBk.LIZ(jSONObject);
            }

            @Override // X.InterfaceC1429310nBm
            public final void onSucceed(Object obj) throws JSONException {
                JSONObject jSONObjectLIZ = JSB2ConvertUtilsKt.LIZ(obj);
                if (jSONObjectLIZ != null) {
                    callback.LIZ(jSONObjectLIZ);
                } else {
                    callback.LIZ(C1429320nBn.LIZJ(obj));
                }
            }

            @Override // X.InterfaceC1429310nBm
            public final void onFailed(Throwable th) throws JSONException {
                InterfaceC1429290nBk interfaceC1429290nBk = callback;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 0);
                    if (th != null && !TextUtils.isEmpty(th.getMessage())) {
                        jSONObject.put("msg", th.getMessage());
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.xb.mix1.jsb15", "gerres1", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject.put("msg", O.C("ignored error:", e.getMessage()));
                }
                if (IConditionCallKt.enableAnnieXIgnoreJSB2Failure()) {
                    jSONObject.put("ignoreJSB2Error", 1);
                }
                interfaceC1429290nBk.LIZ(jSONObject);
            }
        });
    }
}
