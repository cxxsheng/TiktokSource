package X;

import android.app.Activity;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.BridgeParamInfo;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1517680pUJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ JsBridgeContext b;
    public final /* synthetic */ Lifecycle c;
    public final /* synthetic */ JSONObject d;

    public RunnableC1517680pUJ(Lifecycle lifecycle, JsBridgeContext jsBridgeContext, String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jsBridgeContext;
        this.c = lifecycle;
        this.d = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String uri;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap<String, List<C1517730pUO>> concurrentHashMap = C1517690pUK.LIZ;
        String str = this.a;
        Object webView = this.b.getWebView();
        if (webView == null) {
            webView = this.b.getIWebView();
        }
        C1517730pUO c1517730pUOLIZLLL = C1517690pUK.LIZLLL(str, webView, this.c);
        WebView webView2 = this.b.getWebView();
        if (webView2 == null || (uri = webView2.getUrl()) == null) {
            uri = this.b.getUri();
        }
        Activity activity = this.b.getActivity();
        if (c1517730pUOLIZLLL == null) {
            JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
            jsBridgeManager.getJsBridgeMessageHandler();
            jsBridgeManager.getFlutterInterceptorListener();
            this.b.callback(BridgeResult.Companion.createMethodNotFoundResult("", null));
            JSONObject jSONObject = new JSONObject();
            if (uri != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("webPageUrl =  ");
                sb.append(uri);
                jSONObject.put("error_url", StringBuilderCache.release(sb));
            }
            if (activity != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("activity = ");
                sb2.append(activity.getPackageName());
                jSONObject.put("error_activity", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("js call error with method not found, bridgeName =  ");
            sb3.append(this.a);
            jSONObject.put("error_msg", StringBuilderCache.release(sb3));
            jSONObject.put("bridge_name", this.a);
            jSONObject.put("is_sync", 0);
            jSONObject.put("error_code", 2);
            jSONObject.put("event_type", "jsCall");
            BridgeMonitor bridgeMonitor = BridgeMonitor.INSTANCE;
            jSONObject.put("extra_params", bridgeMonitor.dealWithFetchMethod(this.a, this.d));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("js_call_not_found_time_cost_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
            bridgeMonitor.monitorEvent(2, "jsCall", jSONObject2, jSONObject, this.b);
            Logger.INSTANCE.d("JsBridgeRegistry", "Bridge method not exist.");
            i = 2;
        } else {
            BridgeMethodInfo bridgeMethodInfo = c1517730pUOLIZLLL.LIZIZ;
            ConcurrentHashMap<String, CopyOnWriteArrayList<C1517730pUO>> concurrentHashMap2 = C1517700pUL.LIZ;
            JSONObject jSONObject3 = this.d;
            BridgeParamInfo[] paramInfos = bridgeMethodInfo.getParamInfos();
            Intrinsics.checkExpressionValueIsNotNull(paramInfos, "methodInfo.paramInfos");
            BridgeResult bridgeResultLIZ = C1517700pUL.LIZ(jSONObject3, paramInfos);
            if (bridgeResultLIZ != null) {
                this.b.callback(bridgeResultLIZ);
                JSONObject jSONObject4 = new JSONObject();
                if (uri != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("webPageUrl =  ");
                    sb4.append(uri);
                    jSONObject4.put("error_url", StringBuilderCache.release(sb4));
                }
                if (activity != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("activity = ");
                    sb5.append(activity.getPackageName());
                    jSONObject4.put("error_activity", StringBuilderCache.release(sb5));
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("js call error with no params, bridgeName =  ");
                sb6.append(this.a);
                jSONObject4.put("error_msg", StringBuilderCache.release(sb6));
                jSONObject4.put("bridge_name", this.a);
                jSONObject4.put("is_sync", 0);
                i = 5;
                jSONObject4.put("error_code", 5);
                jSONObject4.put("event_type", "jsCall");
                BridgeMonitor bridgeMonitor2 = BridgeMonitor.INSTANCE;
                jSONObject4.put("extra_params", bridgeMonitor2.dealWithFetchMethod(this.a, this.d));
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("js_call_no_params_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                bridgeMonitor2.monitorEvent(5, "jsCall", jSONObject5, jSONObject4, this.b);
            } else if (!C1517690pUK.LIZ(this.b, bridgeMethodInfo)) {
                JsBridgeContext jsBridgeContext = this.b;
                if (jsBridgeContext != null) {
                    jsBridgeContext.callback(BridgeResult.Companion.createNoPrivilegeResult("", null));
                }
                JSONObject jSONObject6 = new JSONObject();
                if (uri != null) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("webPageUrl =  ");
                    sb7.append(uri);
                    jSONObject6.put("error_url", StringBuilderCache.release(sb7));
                }
                if (activity != null) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("activity = ");
                    sb8.append(activity.getPackageName());
                    jSONObject6.put("error_activity", StringBuilderCache.release(sb8));
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("js call error with no privilege, bridgeName =  ");
                sb9.append(this.a);
                jSONObject6.put("error_msg", StringBuilderCache.release(sb9));
                jSONObject6.put("bridge_name", this.a);
                jSONObject6.put("is_sync", 0);
                jSONObject6.put("error_code", 3);
                jSONObject6.put("event_type", "jsCall");
                BridgeMonitor bridgeMonitor3 = BridgeMonitor.INSTANCE;
                jSONObject6.put("extra_params", bridgeMonitor3.dealWithFetchMethod(this.a, this.d));
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("js_call_no_privilege_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                bridgeMonitor3.monitorEvent(3, "jsCall", jSONObject7, jSONObject6, this.b);
                i = 3;
            } else {
                BridgeResult bridgeResultLJFF = C1517700pUL.LJFF(c1517730pUOLIZLLL, this.d, this.b);
                if (Intrinsics.areEqual(bridgeMethodInfo.getSyncType(), "SYNC")) {
                    if (bridgeResultLJFF == null) {
                        this.b.callback(BridgeResult.Companion.createErrorResult("js call error with result null", null));
                        JSONObject jSONObject8 = new JSONObject();
                        if (uri != null) {
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("webPageUrl =  ");
                            sb10.append(uri);
                            jSONObject8.put("error_url", StringBuilderCache.release(sb10));
                        }
                        if (activity != null) {
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("activity = ");
                            sb11.append(activity.getPackageName());
                            jSONObject8.put("error_activity", StringBuilderCache.release(sb11));
                        }
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("js call error with null, bridgeName =  ");
                        sb12.append(this.a);
                        jSONObject8.put("error_msg", StringBuilderCache.release(sb12));
                        jSONObject8.put("bridge_name", this.a);
                        jSONObject8.put("is_sync", 0);
                        i = 4;
                        jSONObject8.put("error_code", 4);
                        jSONObject8.put("event_type", "jsCall");
                        BridgeMonitor bridgeMonitor4 = BridgeMonitor.INSTANCE;
                        jSONObject8.put("extra_params", bridgeMonitor4.dealWithFetchMethod(this.a, this.d));
                        JSONObject jSONObject9 = new JSONObject();
                        jSONObject9.put("js_call_null_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                        bridgeMonitor4.monitorEvent(4, "jsCall", jSONObject9, jSONObject8, this.b);
                    } else {
                        this.b.callback(bridgeResultLJFF);
                        i = 0;
                    }
                } else {
                    i = 0;
                }
            }
        }
        Boolean boolJsCallSuccessCostEnable = BridgeManager.INSTANCE.getBridgeConfig().jsCallSuccessCostEnable();
        Intrinsics.checkExpressionValueIsNotNull(boolJsCallSuccessCostEnable, "BridgeManager.bridgeConf…jsCallSuccessCostEnable()");
        if (boolJsCallSuccessCostEnable.booleanValue()) {
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put(this.a + "_js_call_success_time_cost", System.currentTimeMillis() - jCurrentTimeMillis);
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("jsCall", i);
            jSONObject11.put("bridge_name", this.a);
            BridgeMonitor.INSTANCE.monitorJsSuccessEvent(jSONObject11, jSONObject10, new JSONObject());
        }
    }
}
