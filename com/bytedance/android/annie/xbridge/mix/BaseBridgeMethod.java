package com.bytedance.android.annie.xbridge.mix;

import X.AbstractC1217250hfk;
import X.InterfaceC1217260hfl;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.ui.common.bridge.ContainerBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public abstract class BaseBridgeMethod extends ContainerBridgeMethod implements StatefulMethod, ByteXGenericLifecycleObserver {
    public void handle(JSONObject params, InterfaceC1217260hfl iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBridgeMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, final IBridgeMethod.ICallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handle(params, new AbstractC1217250hfk() { // from class: X.0hfj
            @Override // X.InterfaceC1217260hfl
            public final void onFailed(String str) {
                IBridgeMethod.ICallback iCallback = callback;
                if (str == null) {
                    str = "";
                }
                iCallback.onError(-1, str);
            }

            @Override // X.InterfaceC1217260hfl
            public final void onRawSuccess(JSONObject jSONObject) {
                try {
                    callback.onComplete(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.xb.mix1.BaseBridgeMethod$handle$1", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.InterfaceC1217260hfl
            public final void onSuccess(Object obj) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    jSONObject.put("data", obj);
                    callback.onComplete(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.xb.mix1.BaseBridgeMethod$handle$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }
}
