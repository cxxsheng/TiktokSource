package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.0fxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151300fxN {
    public InterfaceC1151290fxM LIZ;
    public WeakReference<WebView> LIZIZ;

    public C1151300fxN() {
        if (this.LIZ == null) {
            this.LIZ = LuckyCatConfigManager.getInstance().createAppDownloadManager(new InterfaceC1525430pgo() { // from class: X.0fxP
                @Override // X.InterfaceC1525430pgo
                public final void LIZ(JSONObject jSONObject) {
                    WebView webView;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    WeakReference<WebView> weakReference = this.LIZ.LIZIZ;
                    if (weakReference != null && (webView = weakReference.get()) != null) {
                        if (jSONObject.has("data") && (jSONObject = jSONObject.optJSONObject("data")) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "null data";
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        C1159330gAK.LIZJ("down_load", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        JsbridgeEventHelper.INSTANCE.sendEvent("luckycatEventDownloadStatus", jSONObject, webView);
                    }
                }
            });
        }
    }

    public static JSONObject LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("data", jSONObject);
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatJsAppDownloadModule", "wrapData", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            return jSONObject2;
        }
    }

    @BridgeMethod("luckycatCancelDownloadAppAd")
    public void cancelDownloadApp(@BridgeParam("data") JSONObject jSONObject, @BridgeContext IBridgeContext iBridgeContext) {
        InterfaceC1151290fxM interfaceC1151290fxM = this.LIZ;
        if (interfaceC1151290fxM == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, ""));
        } else {
            interfaceC1151290fxM.LIZ(LIZ(jSONObject));
            iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
        }
    }

    @BridgeMethod("luckycatDownloadAppAd")
    public void downloadApp(@BridgeParam("data") JSONObject jSONObject, @BridgeContext IBridgeContext iBridgeContext) {
        InterfaceC1151290fxM interfaceC1151290fxM = this.LIZ;
        if (interfaceC1151290fxM == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, ""));
        } else {
            interfaceC1151290fxM.downloadApp(iBridgeContext.getActivity(), LIZ(jSONObject));
            iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
        }
    }

    @BridgeMethod("luckycatSubscribeAppAd")
    public void subscribeApp(@BridgeParam("data") JSONObject jSONObject, @BridgeContext IBridgeContext iBridgeContext) {
        InterfaceC1151290fxM interfaceC1151290fxM = this.LIZ;
        if (interfaceC1151290fxM == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, ""));
        } else {
            interfaceC1151290fxM.subscribeApp(iBridgeContext.getActivity(), LIZ(jSONObject));
            iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
        }
    }

    @BridgeMethod("luckycatUnSubscribeAppAd")
    public void unSubscribeApp(@BridgeParam("data") JSONObject jSONObject, @BridgeContext IBridgeContext iBridgeContext) {
        InterfaceC1151290fxM interfaceC1151290fxM = this.LIZ;
        if (interfaceC1151290fxM == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, ""));
        } else {
            interfaceC1151290fxM.unSubscribeApp(LIZ(jSONObject));
            iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
        }
    }
}
