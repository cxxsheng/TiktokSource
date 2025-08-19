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
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571130qsW extends BaseCommonJavaMethod {
    public final IESJsBridge a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1571130qsW(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = iESJsBridge;
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String strOptString3;
        String strOptString4 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("url");
        } else {
            strOptString = null;
        }
        int iOptInt = 0;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("fullpage", 0);
        }
        if (jSONObject == null || (strOptString2 = jSONObject.optString("nav_bar_color")) == null) {
            strOptString2 = "#ffffff";
        }
        try {
            if (jSONObject != null) {
                strOptString3 = jSONObject.optString("order_info");
            } else {
                strOptString3 = null;
            }
            jSONObject2 = new JSONObject(strOptString3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.cjp.CJModalViewMethod", "h", "org/json/JSONException", ProfileManager.VERSION);
            Logger.throwException(e);
            CrashlyticsWrapper.log("order_info is illegal params!");
            jSONObject2 = new JSONObject();
        }
        try {
            if (jSONObject != null) {
                strOptString4 = jSONObject.optString("channel_info");
            }
            jSONObject3 = new JSONObject(strOptString4);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.cjp.CJModalViewMethod", "h", "org/json/JSONException", ProfileManager.VERSION);
            Logger.throwException(e2);
            CrashlyticsWrapper.log("channel_info is illegal params!");
            jSONObject3 = new JSONObject();
        }
        String strLIZ = C818660VxF.LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            Logger.throwException(new IllegalArgumentException("sessionId is illegal params!"));
            CrashlyticsWrapper.log("sessionId is illegal params!");
        }
        Context context = this.mContextRef.get();
        if (context != null) {
            if (TextUtils.isEmpty(DeviceRegisterManager.getDeviceId())) {
                CrashlyticsWrapper.log("cjsdk fetch null device_id");
            }
            TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
            companion.setContext(context);
            HashMap map = new HashMap();
            map.put("did", DeviceRegisterManager.getDeviceId());
            map.put("channel", AppContextManager.INSTANCE.getChannel());
            map.put("iid", DeviceRegisterManager.getInstallId());
            companion.setRiskInfoParams(map);
            HashMap map2 = new HashMap();
            map2.put("sessionid", strLIZ);
            companion.setLoginToken(map2);
            companion.setObserver(new TTCJPayObserver() { // from class: X.12YZ
                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onMonitor(String str, int i, JSONObject jSONObject4) {
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onWebViewInit(WeakReference<WebView> weakReference) {
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public final void onPayCallback(TTCJPayResult tTCJPayResult) throws JSONException {
                    Integer numValueOf;
                    Map<String, String> callBackInfo;
                    String str;
                    BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                    if (iReturn2 != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        if (tTCJPayResult != null) {
                            numValueOf = Integer.valueOf(tTCJPayResult.getCode());
                        } else {
                            numValueOf = null;
                        }
                        jSONObject4.put("code", numValueOf);
                        if (tTCJPayResult != null && (callBackInfo = tTCJPayResult.getCallBackInfo()) != null && (str = callBackInfo.get("pay_info")) != null) {
                            JSONObject jSONObject5 = new JSONObject(str);
                            jSONObject4.put("amount", jSONObject5.optString("amount"));
                            jSONObject4.put("paytype", jSONObject5.optString("paytype"));
                        }
                        iReturn2.onRawSuccess(jSONObject4);
                    }
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                public void onEvent(String str, Map<String, String> map3) throws JSONException {
                    JSONObject jSONObject4;
                    Map<String, String> linkedHashMap;
                    if (str != null) {
                        if (map3 == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        } else {
                            linkedHashMap = map3;
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, linkedHashMap, "com.ss.android.ugc.aweme.fe.method.cjpay.CJModalViewMethod", "com.ss.android.ugc.aweme.fe.method.cjpay.CJModalViewMethod$handle$1$3", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                    }
                    this.getClass();
                    if (!Intrinsics.areEqual("wallet_cashier_imp", str) && !Intrinsics.areEqual("wallet_cashier_confirm_click", str) && !Intrinsics.areEqual("wallet_cashier_result", str)) {
                        this.getClass();
                        if (!Intrinsics.areEqual("wallet_cashier_cancel", str) && !Intrinsics.areEqual("wallet_cashier_sdk_error", str) && !Intrinsics.areEqual("wallet_cashier_confirm_error", str) && !Intrinsics.areEqual("wallet_cashier_create_order_error", str)) {
                            return;
                        }
                    }
                    try {
                        Intrinsics.checkNotNull(map3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                        jSONObject4 = new JSONObject(map3);
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.cjp.CJModalViewMethod$handle$1$3", "oe", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.throwException(e3);
                        jSONObject4 = new JSONObject();
                    }
                    IESJsBridge iESJsBridge = this.a;
                    if (iESJsBridge != null) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type", str);
                        jSONObject5.put("args", jSONObject4);
                        iESJsBridge.sendJsEvent("H5_nativeEvent", jSONObject5);
                    }
                }
            });
            companion.openH5CashDesk(strOptString, jSONObject2, jSONObject3, iOptInt, strOptString2);
        }
    }
}
