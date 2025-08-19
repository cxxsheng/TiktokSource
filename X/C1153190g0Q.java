package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153190g0Q extends BaseLuckyDogXBridgeMethod implements IShakeListener {
    public final String a = "luckycatSubscribeShake";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener
    public final void hearShake() throws JSONException {
        LuckyDogLogger.i("LuckyXBridge", "hearShake() on call");
        final JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEventToWebView() on call; eventName = ");
        sb.append("luckycatOnShake");
        sb.append("; params = ");
        sb.append(jSONObject);
        LuckyDogLogger.i("LuckyDogWebViewEventUtil", StringBuilderCache.release(sb));
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
            JSONObject jSONObjectLIZ = C1153010g08.LIZ(jSONObject);
            ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig = luckyDogSDKConfigManager.LIZLLL;
            if (iLuckyDogAdapterCatConfig != null) {
                iLuckyDogAdapterCatConfig.sendEventToLynxView("luckycatOnShake", jSONObjectLIZ);
            }
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LuckyDogWebViewEventUtil_sendEventToLynxView");
            transmitHandler.post(new Runnable() { // from class: X.0g0A
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "luckycatOnShake";

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    LuckyDogSDKConfigManager luckyDogSDKConfigManager2 = C1146870fqE.LIZ;
                    String str = this.a;
                    JSONObject jSONObjectLIZ2 = C1153010g08.LIZ(jSONObject);
                    ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig2 = luckyDogSDKConfigManager2.LIZLLL;
                    if (iLuckyDogAdapterCatConfig2 != null) {
                        iLuckyDogAdapterCatConfig2.sendEventToLynxView(str, jSONObjectLIZ2);
                    }
                }
            });
        }
        ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
        if (iLuckyDogContainerService != null) {
            iLuckyDogContainerService.sendEventToLynxView("luckycatOnShake", jSONObject);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
    public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
        LuckyDogLogger.i("LuckyXBridge", "luckycatSubscribeShake on call");
        int i = xReadableMap.getInt("type");
        String strOptString = XCollectionsKt.optString(xReadableMap, "business_id", "");
        C1153300g0b.onShakeBridgeEvent(strOptString, "luckycatSubscribeShake", "lynx");
        if (C1153370g0i.LIZ.LIZ(strOptString, i, this)) {
            luckyDogXBridgeCallbackProxy.invoke(1, new JSONObject(), "success");
        } else {
            luckyDogXBridgeCallbackProxy.invoke(0, new JSONObject(), "fail");
        }
    }
}
