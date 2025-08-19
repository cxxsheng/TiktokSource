package X;

import O.O;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.1GVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class RunnableC2337631GVq implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ WebViewMonitorJsBridge b;

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(this.a);
        final JSONObject jSONObjectSafeToJsonOb2 = JsonUtils.safeToJsonOb(JsonUtils.safeOptStr(jSONObjectSafeToJsonOb, "performance"));
        final JSONObject jSONObjectSafeToJsonOb3 = JsonUtils.safeToJsonOb(JsonUtils.safeOptStr(jSONObjectSafeToJsonOb, "resource"));
        final String strSafeOptStr = JsonUtils.safeOptStr(jSONObjectSafeToJsonOb, "url");
        final JSONObject jSONObjectSafeToJsonOb4 = JsonUtils.safeToJsonOb(JsonUtils.safeOptStr(jSONObjectSafeToJsonOb, "cacheData"));
        this.b.mainHandler.post(new Runnable() { // from class: X.1GVr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    MonitorLog.d("WebViewMonitorJsBridge", O.C("reportPageLatestData : ", strSafeOptStr));
                    this.e.b.webViewDataManager.LJFF(jSONObjectSafeToJsonOb2);
                    this.e.b.webViewDataManager.LJFF(jSONObjectSafeToJsonOb3);
                    NavigationDataManager navigationManager = this.e.b.getNavigationManager();
                    if (navigationManager != null) {
                        navigationManager.LIZLLL();
                    }
                    if (jSONObjectSafeToJsonOb4.length() > 0) {
                        this.e.b.webViewDataManager.LJFF(jSONObjectSafeToJsonOb4);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.WebViewMonitorJsBridge$6$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException(th);
                }
            }
        });
    }

    public RunnableC2337631GVq(WebViewMonitorJsBridge webViewMonitorJsBridge, String str) {
        this.b = webViewMonitorJsBridge;
        this.a = str;
    }
}
