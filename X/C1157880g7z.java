package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: X.0g7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157880g7z {
    public WeakReference<C1157710g7i> LIZ;

    public final void LIZ(final IBridgeContext iBridgeContext, final JSONObject jSONObject) {
        final String strOptString = jSONObject.optString("method");
        final String strOptString2 = jSONObject.optString("url");
        String strOptString3 = jSONObject.optString("params");
        String strOptString4 = jSONObject.optString("body_content_type");
        final boolean zOptBoolean = jSONObject.optBoolean("force_request", true);
        IWebView iWebView = iBridgeContext.getIWebView();
        String str = "";
        if (iWebView != null) {
            String url = iWebView.getUrl();
            if (!TextUtils.isEmpty(url)) {
                str = url;
            }
        }
        RunnableC436420GxB.LIZ(new RunnableC1157930g84(strOptString2, strOptString, strOptString3, strOptString4, "luckycatRequestNetwork", str, new InterfaceC1157980g89() { // from class: X.0g7x
            @Override // X.InterfaceC1157980g89
            public final void onSuccess(String str2) {
                int i;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error_code", CameraPositionSearchWaitTime.DEFAULT);
                    jSONObject2.put("is_succ", "succ");
                    jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, "success");
                    jSONObject2.put("res_data", new JSONObject(str2));
                    if (zOptBoolean) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject2.put("force_request", i);
                    jSONObject2.put("url", strOptString2);
                    if (!zOptBoolean) {
                        jSONObject2.put("prefetch_status", 3);
                        jSONObject2.put("prefetch_error_msg", jSONObject.optString("prefetch_error_msg", ""));
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject2, "success"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatNetworkBridge$2", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
                }
            }

            @Override // X.InterfaceC1157980g89
            public final void onFailed(int i, String str2) {
                int i2;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("is_succ", "fail");
                    jSONObject2.put("error_code", i);
                    jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, str2);
                    jSONObject2.put("url", strOptString2);
                    if (zOptBoolean) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    jSONObject2.put("force_request", i2);
                    if (!zOptBoolean) {
                        jSONObject2.put("prefetch_status", 3);
                        jSONObject2.put("prefetch_error_msg", jSONObject.optString("prefetch_error_msg", ""));
                    }
                    C1157870g7y c1157870g7y = new C1157870g7y();
                    c1157870g7y.LIZLLL = i;
                    c1157870g7y.LIZJ = str2;
                    c1157870g7y.LIZ = strOptString;
                    c1157870g7y.LIZIZ = strOptString2;
                    C1157710g7i c1157710g7i = this.LJFF.LIZ.get();
                    if (c1157710g7i != null) {
                        c1157710g7i.LJI(iBridgeContext.getWebView(), c1157870g7y);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatNetworkBridge$2", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject2, "failed"));
            }
        }));
    }

    @BridgeMethod("luckycatRequestNetwork")
    public void requestNetwork(@BridgeParam("data") JSONObject jSONObject, @BridgeContext IBridgeContext iBridgeContext) {
        if (jSONObject == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "data empty"));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("force_request", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("force request : ");
        sb.append(zOptBoolean);
        StringBuilderCache.release(sb);
        if (zOptBoolean) {
            LIZ(iBridgeContext, jSONObject);
            return;
        }
        boolean zIsConfigPreFetch = LuckyCatConfigManager.getInstance().isConfigPreFetch();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("config prefetch : ");
        sb2.append(zIsConfigPreFetch);
        StringBuilderCache.release(sb2);
        if (!zIsConfigPreFetch) {
            LIZ(iBridgeContext, jSONObject);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("prefetch url: ");
        sb3.append(jSONObject.optString("url"));
        C1160410gC4.LIZJ("LuckyCatBridge3", StringBuilderCache.release(sb3));
        LuckyCatConfigManager.getInstance().fetch(jSONObject, new C1157890g80(this, jSONObject, iBridgeContext, zOptBoolean));
    }

    @BridgeMethod("safeHttpRequest")
    public void safeHttpRequest(@BridgeParam("method") String str, @BridgeParam("url") String str2, @BridgeParam("params") String str3, @BridgeParam("body_content_type") String str4, @BridgeContext final IBridgeContext iBridgeContext) {
        IWebView iWebView = iBridgeContext.getIWebView();
        String str5 = "";
        if (iWebView != null) {
            String url = iWebView.getUrl();
            if (!TextUtils.isEmpty(url)) {
                str5 = url;
            }
        }
        RunnableC436420GxB.LIZ(new RunnableC1157930g84(str2, str, str3, str4, "safeHttpRequest", str5, new InterfaceC1157980g89() { // from class: X.0fwY
            @Override // X.InterfaceC1157980g89
            public final void onSuccess(String str6) {
                try {
                    iBridgeContext.callback(C1151830fyE.LIZ(1, new JSONObject(str6), "success"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatNetworkBridge$3", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
                }
            }

            @Override // X.InterfaceC1157980g89
            public final void onFailed(int i, String str6) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errorCode", i);
                    jSONObject.put("errorMessage", str6);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatNetworkBridge$3", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, "fail"));
            }
        }));
    }
}
