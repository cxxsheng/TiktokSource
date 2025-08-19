package X;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571120qsV extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "CJModalView";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1571120qsV(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String sessionId;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("url");
        int iOptInt = params.optInt("fullpage", 0);
        String strOptString2 = params.optString("nav_bar_color");
        if (strOptString2 == null) {
            strOptString2 = "#ffffff";
        }
        try {
            jSONObject = new JSONObject(params.optString("order_info"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.dou1.CJModalViewMethod", "h", "org/json/JSONException", ProfileManager.VERSION);
            Logger.throwException(e);
            CrashlyticsWrapper.log("order_info is illegal params!");
            jSONObject = new JSONObject();
        }
        try {
            jSONObject2 = new JSONObject(params.optString("channel_info"));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.dou1.CJModalViewMethod", "h", "org/json/JSONException", ProfileManager.VERSION);
            Logger.throwException(e2);
            CrashlyticsWrapper.log("channel_info is illegal params!");
            jSONObject2 = new JSONObject();
        }
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ == null || (sessionId = interfaceC1549190qJ8LIZ.getSessionId()) == null) {
            sessionId = "";
        }
        if (TextUtils.isEmpty(sessionId)) {
            Logger.throwException(new IllegalArgumentException("sessionId is illegal params!"));
            CrashlyticsWrapper.log("sessionId is illegal params!");
        }
        if (getContext() == null) {
            CrashlyticsWrapper.log("getContext is null!");
            Logger.throwException(new Throwable("getContext is null!"));
        }
        Context context = getContext();
        if (context != null) {
            if (TextUtils.isEmpty(DeviceRegisterManager.getDeviceId())) {
                CrashlyticsWrapper.log("cjsdk fetch null device_id");
            }
            TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
            companion.setContext(context);
            companion.setIsHideStatusBar(false);
            HashMap map = new HashMap();
            map.put("did", DeviceRegisterManager.getDeviceId());
            map.put("channel", AppContextManager.INSTANCE.getChannel());
            map.put("iid", DeviceRegisterManager.getInstallId());
            companion.setRiskInfoParams(map);
            HashMap map2 = new HashMap();
            map2.put("sessionid", sessionId);
            companion.setLoginToken(map2);
            companion.setObserver(new TTCJPayObserver() { // from class: X.12Ya
                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onMonitor(String str, int i, JSONObject jSONObject3) {
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onWebViewInit(WeakReference<WebView> weakReference) {
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onPayCallback(TTCJPayResult tTCJPayResult) throws JSONException {
                    Integer numValueOf;
                    Map<String, String> callBackInfo;
                    String str;
                    InterfaceC537170KvI interfaceC537170KvI = iReturn;
                    JSONObject jSONObject3 = new JSONObject();
                    if (tTCJPayResult != null) {
                        numValueOf = Integer.valueOf(tTCJPayResult.getCode());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject3.put("code", numValueOf);
                    if (tTCJPayResult != null && (callBackInfo = tTCJPayResult.getCallBackInfo()) != null && (str = callBackInfo.get("pay_info")) != null) {
                        JSONObject jSONObject4 = new JSONObject(str);
                        jSONObject3.put("amount", jSONObject4.optString("amount"));
                        jSONObject3.put("paytype", jSONObject4.optString("paytype"));
                    }
                    interfaceC537170KvI.onRawSuccess(jSONObject3);
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public void onEvent(String str, Map<String, String> map3) throws JSONException {
                    JSONObject jSONObject3;
                    this.getClass();
                    if (!Intrinsics.areEqual("wallet_cashier_imp", str) && !Intrinsics.areEqual("wallet_cashier_confirm_click", str) && !Intrinsics.areEqual("wallet_cashier_result", str)) {
                        this.getClass();
                        if (!Intrinsics.areEqual("wallet_cashier_cancel", str) && !Intrinsics.areEqual("wallet_cashier_sdk_error", str) && !Intrinsics.areEqual("wallet_cashier_confirm_error", str) && !Intrinsics.areEqual("wallet_cashier_create_order_error", str)) {
                            return;
                        }
                    }
                    try {
                        Intrinsics.checkNotNull(map3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                        jSONObject3 = new JSONObject(map3);
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.br.dou1.CJModalViewMethod$handle$1$3", "oe", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.throwException(e3);
                        jSONObject3 = new JSONObject();
                    }
                    C1571120qsV c1571120qsV = this;
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("type", str);
                    jSONObject4.put("args", jSONObject3);
                    c1571120qsV.sendEvent("H5_nativeEvent", jSONObject4);
                }
            });
            companion.openH5CashDesk(strOptString, jSONObject, jSONObject2, iOptInt, strOptString2);
        }
    }
}
