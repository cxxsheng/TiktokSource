package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151490fxg {
    public C1150650fwK LIZ;
    public C1151800fyB LIZIZ;
    public C1151020fwv LIZJ;
    public C1151300fxN LIZLLL;
    public C1151370fxU LJ;
    public InterfaceC1151850fyG LJFF;
    public C1157710g7i LJI;
    public boolean LJII;

    public final void LJFF(boolean z) {
        C1150650fwK c1150650fwK = this.LIZ;
        if (c1150650fwK != null) {
            c1150650fwK.LIZIZ = z;
        }
    }

    public final void LIZIZ(WebView webView) throws JSONException {
        if (this.LIZ != null) {
            C1150650fwK c1150650fwK = this.LIZ;
            c1150650fwK.LIZIZ(webView, false);
            c1150650fwK.LIZ(webView, false);
        }
        C1151800fyB c1151800fyB = this.LIZIZ;
        if (c1151800fyB != null) {
            c1151800fyB.LIZJ = true;
        }
    }

    public final void LIZJ(WebView webView) throws JSONException {
        if (this.LIZ != null) {
            C1150650fwK c1150650fwK = this.LIZ;
            c1150650fwK.LIZIZ(webView, true);
            c1150650fwK.LIZ(webView, true);
        }
        C1151800fyB c1151800fyB = this.LIZIZ;
        if (c1151800fyB != null) {
            c1151800fyB.LIZJ = false;
        }
        C1151020fwv c1151020fwv = this.LIZJ;
        if (c1151020fwv != null) {
            c1151020fwv.onResume();
        }
    }

    public final void LJ(WebView webView) {
        getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bridge_version", UPnP.VERSION);
            JsbridgeEventHelper.INSTANCE.sendEvent("luckycatOnBackKeyPressed", jSONObject, webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatBackKeyBridge", "sendBackKeyPressedEvent", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LIZ(String str) {
        Uri uri = Uri.parse(str);
        if ("log_event_v3".equals(uri.getHost())) {
            try {
                String queryParameter = uri.getQueryParameter("event");
                String queryParameter2 = uri.getQueryParameter("params");
                if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
                    C1156380g5Z.onAppLogEvent(URLDecoder.decode(queryParameter, "UTF-8"), new JSONObject(URLDecoder.decode(queryParameter2, "UTF-8")));
                    return true;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatBridge3", "handleUrl", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0fxU] */
    public final void LIZLLL(WebView webView, String str, Lifecycle lifecycle) {
        if (LuckyCatConfigManager.getInstance().enableJSBCheckSafeHost() && !LuckyCatUtils.LJFF(str)) {
            if (C1151120fx5.LIZ <= 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not safe domain ");
                sb.append(str);
                StringBuilderCache.release(sb);
                return;
            }
            return;
        }
        JsBridgeManager.INSTANCE.delegateJavaScriptInterface(webView);
        LuckyCatConfigManager.getInstance().registerBridge(webView, lifecycle);
        C1150650fwK c1150650fwK = new C1150650fwK();
        this.LIZ = c1150650fwK;
        c1150650fwK.LIZ = this.LJII;
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(this.LIZ, webView);
        C1151800fyB c1151800fyB = new C1151800fyB();
        this.LIZIZ = c1151800fyB;
        c1151800fyB.LIZ = new WeakReference<>(this.LJFF);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(this.LIZIZ, webView);
        this.LIZJ = new C1151020fwv();
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(this.LIZJ, webView);
        C1151300fxN c1151300fxN = new C1151300fxN();
        this.LIZLLL = c1151300fxN;
        c1151300fxN.LIZIZ = new WeakReference<>(webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(this.LIZLLL, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0fy5
            @BridgeMethod("luckycatShowRewardVideoAd")
            public void showExcitingVideoAd(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("data") JSONObject jSONObject) throws JSONException {
                C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatShowRewardVideoAd");
                C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_exciting_video_ad_request", jSONObject);
                if (jSONObject == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_code", 90031);
                        jSONObject2.put("error_msg", "input_params_empty");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAdBridge", "showExcitingVideoAd", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C1156380g5Z.LJ(false, 90031, jSONObject);
                    iBridgeContext.callback(C1151830fyE.LIZ(2, jSONObject2, "data empty"));
                    return;
                }
                String strOptString = jSONObject.optString("task_key");
                String strOptString2 = jSONObject.optString("ad_rit");
                String strOptString3 = jSONObject.optString("ad_alias_position");
                int iOptInt = jSONObject.optInt("amount");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                    LuckyCatConfigManager.getInstance().startExcitingVideoAd(iBridgeContext.getActivity(), strOptString2, strOptString3, strOptString, iOptInt, jSONObject, new C1152790fzm(jSONObject.optBoolean("need_reward", true), iBridgeContext, strOptString, jSONObject));
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("error_code", 90012);
                    jSONObject3.put("error_msg", "input_params_empty");
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAdBridge", "showExcitingVideoAd", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C1156380g5Z.LJ(false, 90012, jSONObject);
                iBridgeContext.callback(C1151830fyE.LIZ(3, jSONObject3, "failed"));
            }
        }, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0fxj
            @BridgeMethod("luckycatAuthWX")
            public void wxAuth(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatAuthWX");
                if (!C0IJR.LIZ("com.tencent.mm")) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", 90021);
                        jSONObject.put("error_msg", "wx_not_install");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAuthBridge", "wxAuth", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, "failed"));
                    return;
                }
                RunnableC436420GxB.LIZ(new RunnableC1159090g9w(iBridgeContext));
            }

            @BridgeMethod("wx_auth")
            public void wxAuthOld(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: wx_auth");
                if (!C0IJR.LIZ("com.tencent.mm")) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", 90021);
                        jSONObject.put("error_msg", "wx_not_install");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAuthBridge", "wxAuthOld", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, "failed"));
                    return;
                }
                RunnableC436420GxB.LIZ(new RunnableC1159110g9y(iBridgeContext));
            }

            @BridgeMethod("luckycatAuthAlipay")
            public void aplipayAuth(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("auth_info") String str2) throws JSONException {
                C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatAuthAlipay");
                if (!C0IJR.LIZ("com.eg.android.AlipayGphone")) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", 90021);
                        jSONObject.put("error_msg", "wx_not_install");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAuthBridge", "aplipayAuth", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, "failed"));
                    return;
                }
                RunnableC436420GxB.LIZ(new RunnableC1159150gA2(str2, iBridgeContext));
            }
        }, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new C18LR(), webView);
        C1157880g7z c1157880g7z = new C1157880g7z();
        c1157880g7z.LIZ = new WeakReference<>(this.LJI);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(c1157880g7z, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0fxf
            @BridgeMethod("luckycatDirectShare")
            public void directShare(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("data") JSONObject jSONObject) {
                String str2;
                Activity activity = iBridgeContext.getActivity();
                if (activity == null) {
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context_null"));
                    return;
                }
                if (LuckyCatConfigManager.getInstance().share(activity, C1IF5.LIZ(jSONObject))) {
                    str2 = "success";
                } else {
                    str2 = "failed";
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, str2));
            }
        }, webView);
        C1151650fxw c1151650fxw = new C1151650fxw();
        lifecycle.addObserver(c1151650fxw);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(c1151650fxw, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0fwI
            @BridgeMethod("luckycatSendCustomReport")
            public void sendCustomReport(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("data") JSONObject jSONObject) {
                LuckyCatUtils.LJI(iBridgeContext.getWebView(), jSONObject);
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
            }

            @BridgeMethod("luckycatSendCustomReports")
            public void sendCustomReports(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("reports") JSONArray jSONArray) {
                JSONObject jSONObjectOptJSONObject;
                if (jSONArray == null || jSONArray.length() == 0) {
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, "failed"));
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) != null) {
                        LuckyCatUtils.LJI(iBridgeContext.getWebView(), jSONObjectOptJSONObject);
                    }
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
            }

            @BridgeMethod("luckycatSendLogV3s")
            public void sendEventLogs(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("events") JSONArray jSONArray) throws JSONException {
                if (jSONArray != null && jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            C1156380g5Z.onAppLogEvent(jSONObjectOptJSONObject.optString("event_name"), jSONObjectOptJSONObject.optJSONObject("params"), false);
                        }
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
                    return;
                }
                iBridgeContext.callback(C1151830fyE.LIZ(0, null, "failed"));
            }

            @BridgeMethod("luckycatSendLogV3")
            public void sendEventLog(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("event_name") String str2, @BridgeParam("params") JSONObject jSONObject) throws JSONException {
                C1156380g5Z.onAppLogEvent(str2, jSONObject, false);
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
            }
        }, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g3S
            @BridgeMethod("luckycatGetGeckoInfo")
            public void getGeckoInfo(@BridgeParam("channels") JSONArray jSONArray, @BridgeParam("access_key") String str2, @BridgeContext IBridgeContext iBridgeContext) {
                if (iBridgeContext == null || TextUtils.isEmpty(str2)) {
                    return;
                }
                if (jSONArray != null && jSONArray.length() != 0) {
                    InterfaceC1156210g5I geckoClient = C1156280g5P.b.getGeckoClient(str2);
                    if (geckoClient == null) {
                        iBridgeContext.callback(C1151830fyE.LIZ(0, null, "gecko client is null"));
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            String strOptString = jSONArray.optString(i, "");
                            if (!TextUtils.isEmpty(strOptString)) {
                                String strLIZIZ = geckoClient.LIZIZ(strOptString);
                                if (!TextUtils.isEmpty(strLIZIZ)) {
                                    jSONObject.put(strOptString, strLIZIZ);
                                } else {
                                    jSONObject.put(strOptString, GeckoXAdapter.INVALID_BUCKET_ID);
                                }
                            }
                        }
                        iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, ""));
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatGetGeckoInfoModule", "ggeci", "java/lang/Throwable", ProfileManager.VERSION);
                        th.getMessage();
                        iBridgeContext.callback(C1151830fyE.LIZ(0, null, Log.getStackTraceString(th)));
                        return;
                    }
                }
                iBridgeContext.callback(C1151830fyE.LIZ(0, null, "channel length is 0"));
            }
        }, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0g3T
            @BridgeMethod("luckycatUpdateGeckoInfo")
            public void updateGeckoInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("access_key") String str2) {
                String strLIZLLL;
                if (iBridgeContext == null || TextUtils.isEmpty(str2)) {
                    return;
                }
                C1156280g5P c1156280g5P = C1156280g5P.b;
                InterfaceC1156210g5I geckoClient = c1156280g5P.getGeckoClient(str2);
                C1156270g5O defaultGeckoConfigInfo = c1156280g5P.getDefaultGeckoConfigInfo();
                if (defaultGeckoConfigInfo != null && !TextUtils.isEmpty(defaultGeckoConfigInfo.LIZLLL())) {
                    strLIZLLL = defaultGeckoConfigInfo.LIZLLL();
                } else {
                    strLIZLLL = "default";
                }
                geckoClient.LIZJ(strLIZLLL);
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, ""));
            }
        }, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new Object() { // from class: X.0fxB
            @BridgeMethod("luckycatRemoveStorageItem")
            public void removeStorageItem(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("key") String str2) {
                if (iBridgeContext == null) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    iBridgeContext.callback(C1151830fyE.LIZ(-1, null, "msg_is_null"));
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    ContainerLocalStorage.LIZ().LIZJ(str2);
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, ""));
            }

            @BridgeMethod("luckycatGetStorageItem")
            public void getStorageItem(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("key") String str2) {
                if (iBridgeContext == null) {
                    return;
                }
                JSONObject jSONObject = null;
                if (TextUtils.isEmpty(str2)) {
                    iBridgeContext.callback(C1151830fyE.LIZ(-1, null, "msg_is_null"));
                    return;
                }
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("data", ContainerLocalStorage.LIZ().LIZIZ(str2));
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatStorageBridge", "gsto2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, ""));
            }

            @BridgeMethod("luckycatSetStorageItem")
            public void setStorageItem(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("key") String str2, @BridgeParam("data") String str3, @BridgeParam(defaultLong = -1, value = "expired") long j) {
                if (iBridgeContext == null) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    iBridgeContext.callback(C1151830fyE.LIZ(-1, null, "msg_is_null"));
                    return;
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = "";
                }
                if (j < 0) {
                    j = -1;
                }
                if (!TextUtils.isEmpty(str2) && str3 != null) {
                    ContainerLocalStorage.LIZ().LIZLLL(j, str3, str2);
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, ""));
            }
        }, webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(new ByteXGenericLifecycleObserver() { // from class: X.0fxn
            public static final Map<String, String[]> a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            static {
                HashMap map = new HashMap();
                a = map;
                map.put("camera", new String[]{"android.permission.CAMERA"});
                map.put("calendar", new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"});
                map.put("location", new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
                map.put("activity_recognition", new String[]{"android.permission.ACTIVITY_RECOGNITION"});
            }

            @BridgeMethod("luckycatApplyPermission")
            public void applyPermission(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("permission") String str2) throws JSONException {
                String[] strArr;
                if (iBridgeContext == null) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, "permission is null"));
                    return;
                }
                HashMap map = (HashMap) a;
                if (map.containsKey(str2)) {
                    strArr = (String[]) map.get(str2);
                } else {
                    strArr = new String[]{str2};
                }
                if (LuckyCatConfigManager.getInstance().hasPermissions(iBridgeContext.getActivity(), strArr)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("status", "permitted");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatPermissionBridge", "applyPermission", "org/json/JSONException", ProfileManager.VERSION);
                        e.toString();
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, ""));
                    return;
                }
                LuckyCatConfigManager.getInstance().requestPermissions(iBridgeContext.getActivity(), strArr, new InterfaceC1550930qLw() { // from class: X.0fxp
                    @Override // X.InterfaceC1550930qLw
                    public final void onGranted() throws JSONException {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("status", "permitted");
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.bro1.br.LuckyCatPermissionBridge$1", "onGranted", "org/json/JSONException", ProfileManager.VERSION);
                            e2.toString();
                        }
                        iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject2, ""));
                    }

                    @Override // X.InterfaceC1550930qLw
                    public final void onDenied(String str3) throws JSONException {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("status", "denied");
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.bro1.br.LuckyCatPermissionBridge$1", "onDenied", "org/json/JSONException", ProfileManager.VERSION);
                            e2.toString();
                        }
                        iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject2, ""));
                    }
                });
            }

            @BridgeMethod("luckycatCheckPermission")
            public void checkPermission(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("permission") String str2) throws JSONException {
                String[] strArr;
                String str3;
                if (iBridgeContext == null) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, "permission is null"));
                    return;
                }
                Map<String, String[]> map = a;
                if (((HashMap) map).containsKey(str2)) {
                    strArr = (String[]) ((HashMap) map).get(str2);
                } else {
                    strArr = new String[]{str2};
                }
                boolean zHasPermissions = LuckyCatConfigManager.getInstance().hasPermissions(iBridgeContext.getActivity(), strArr);
                JSONObject jSONObject = new JSONObject();
                if (zHasPermissions) {
                    str3 = "permitted";
                } else {
                    str3 = "denied";
                }
                try {
                    jSONObject.put("status", str3);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatPermissionBridge", "chpe", "org/json/JSONException", ProfileManager.VERSION);
                    e.toString();
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, ""));
            }
        }, webView);
        this.LJ = new Object() { // from class: X.0fxU
            @BridgeMethod("luckycatAddBackKey")
            public final void addBackKeyInterceptor(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                if (iBridgeContext != null) {
                    Activity activity = iBridgeContext.getActivity();
                    if (activity == null) {
                        if (iBridgeContext != null) {
                            BridgeResult bridgeResultLIZ = C1151830fyE.LIZ(1, null, "activity is null");
                            Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ, "BridgeUtils.getResult(1, null, \"activity is null\")");
                            iBridgeContext.callback(bridgeResultLIZ);
                            return;
                        }
                        return;
                    }
                    if (activity instanceof InterfaceC969190bDe) {
                        C969180bDd.LIZ.put(new WeakReference<>(activity), new WeakReference<>(activity));
                    }
                    if (iBridgeContext != null) {
                        BridgeResult bridgeResultLIZ2 = C1151830fyE.LIZ(1, null, "");
                        Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ2, "BridgeUtils.getResult(1, null, \"\")");
                        iBridgeContext.callback(bridgeResultLIZ2);
                    }
                }
            }

            @BridgeMethod("luckycatRemoveBackKey")
            public final void removeBackKeyInterceptor(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
                if (iBridgeContext != null) {
                    Activity activity = iBridgeContext.getActivity();
                    if (activity == null) {
                        if (iBridgeContext != null) {
                            BridgeResult bridgeResultLIZ = C1151830fyE.LIZ(1, null, "activity is null");
                            Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ, "BridgeUtils.getResult(1, null, \"activity is null\")");
                            iBridgeContext.callback(bridgeResultLIZ);
                            return;
                        }
                        return;
                    }
                    C969180bDd.LIZJ(activity);
                    if (iBridgeContext != null) {
                        BridgeResult bridgeResultLIZ2 = C1151830fyE.LIZ(1, null, "");
                        Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ2, "BridgeUtils.getResult(1, null, \"\")");
                        iBridgeContext.callback(bridgeResultLIZ2);
                    }
                }
            }
        };
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(this.LJ, webView);
        JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
        jsBridgeManager.registerJsBridgeWithWebView(new Object() { // from class: X.0fwG
            @BridgeMethod("luckycatOpenFunctionSwitch")
            public final void openFunctionSwitch(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("function_name") String str2) throws JSONException {
                if (iBridgeContext != null) {
                    if (C0HME.LJFF(iBridgeContext.getActivity(), str2)) {
                        BridgeResult bridgeResultLIZ = C1151830fyE.LIZ(1, null, "success");
                        Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ, "getResult(1, null, \"success\")");
                        iBridgeContext.callback(bridgeResultLIZ);
                    } else {
                        BridgeResult bridgeResultLIZ2 = C1151830fyE.LIZ(0, null, "fail");
                        Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ2, "getResult(0, null, \"fail\")");
                        iBridgeContext.callback(bridgeResultLIZ2);
                    }
                }
            }

            @BridgeMethod("luckycatCheckFunctionSwitch")
            public final void checkFunctionSwitch(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("function_list") JSONArray jSONArray) throws JSONException {
                if (iBridgeContext != null) {
                    if (jSONArray.length() > 0) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                String strOptString = jSONArray.optString(i);
                                if (strOptString != null) {
                                    arrayList.add(strOptString);
                                }
                            }
                            String json = GsonProtectorUtils.toJson(new Gson(), C0HME.LIZ(iBridgeContext.getActivity(), arrayList));
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("function_switch", new JSONArray(json));
                            BridgeResult bridgeResultLIZ = C1151830fyE.LIZ(1, jSONObject, "success");
                            Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ, "getResult(1, resObj, \"success\")");
                            iBridgeContext.callback(bridgeResultLIZ);
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCheckFunctionSwitchModule", "checkFunctionSwitch", "org/json/JSONException", ProfileManager.VERSION);
                            BridgeResult bridgeResultLIZ2 = C1151830fyE.LIZ(0, null, "fail");
                            Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ2, "getResult(0, null, \"fail\")");
                            iBridgeContext.callback(bridgeResultLIZ2);
                            e.getLocalizedMessage();
                            return;
                        }
                    }
                    BridgeResult bridgeResultLIZ3 = C1151830fyE.LIZ(0, null, "fail");
                    Intrinsics.checkExpressionValueIsNotNull(bridgeResultLIZ3, "getResult(0, null, \"fail\")");
                    iBridgeContext.callback(bridgeResultLIZ3);
                }
            }
        }, webView);
        jsBridgeManager.registerJsEvent("luckycatCurrentStepChange", "protected");
        jsBridgeManager.registerJsEvent("luckycatSubscribeGeckoUpdate", "protected");
        jsBridgeManager.registerJsEvent("luckycatVisible", "protected");
        jsBridgeManager.registerJsEvent("luckycatInvisible", "protected");
        jsBridgeManager.registerJsEvent("visible", "protected");
        jsBridgeManager.registerJsEvent("invisible", "protected");
        jsBridgeManager.registerJsEvent("luckycatOnBackKeyPressed", "protected");
    }
}
