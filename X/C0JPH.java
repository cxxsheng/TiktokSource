package X;

import Y.ACallableS0S2101000_11;
import android.webkit.JavascriptInterface;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.WebViewManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.0JPH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JPH {
    public static final boolean LJFF;
    public static final List<String> LJI;
    public final C484670Iso LIZ;
    public final InterfaceC495850JPw LIZIZ;
    public final IApiRuntime LIZJ;
    public final C0JPJ LIZLLL = new IApiRuntime() { // from class: X.0JPJ
        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public final int getRuntimeId() {
            return -1;
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public final String getType() {
            return "WEB_BRIDGE";
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime
        public final BdpAppContext getAppContext() {
            return this.LIZ.LIZ;
        }

        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase
        public final ApiInvokeResult handleApiInvoke(ApiInvokeInfo apiInvokeInfo) throws IOException {
            WebViewManager webViewManager = (WebViewManager) this.LIZ.LIZ.getService(WebViewManager.class);
            if (webViewManager != null) {
                webViewManager.publish(this.LIZ.LIZIZ.getWebViewId(), apiInvokeInfo.getApiName(), apiInvokeInfo.getJsonParams().toString());
            }
            return ApiInvokeResult.ASYNC_HANDLE;
        }
    };
    public final C0JPK LJ = new IAsyncApiHandleScheduler() { // from class: X.0JPK
        @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler
        public final void scheduleHandle(ApiInfoEntity apiInfoEntity, final Runnable runnable) {
            C0J9U.LJFF(new Runnable() { // from class: X.0JPL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    runnable.run();
                }
            }, ThreadPools.defaults(), true);
        }
    };

    static {
        boolean z = true;
        JSONObject settingsNonNull = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_WEBVIEW_AUTH});
        if (settingsNonNull.optInt(Settings.BdpWebViewAuth.ENABLE_PUBLISH_INTERCEPT.toString()) != 1) {
            z = false;
        }
        LJFF = z;
        LJI = MiniAppSettingsHelper.optListString(settingsNonNull, Settings.BdpWebViewAuth.PUBLISH_EVENT_ALLOWLIST.toString());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0JPJ] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0JPK] */
    public C0JPH(C484670Iso c484670Iso, C489960J3f c489960J3f) {
        this.LIZ = c484670Iso;
        this.LIZIZ = c489960J3f;
        this.LIZJ = ((CpApiService) c484670Iso.getService(CpApiService.class)).getApiRuntime();
    }

    @JavascriptInterface
    public String invoke(String str, String str2, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebBridge invoke event:");
        sb.append(str);
        sb.append(" param:");
        sb.append(str2);
        return (String) BdpPool.directRun(StringBuilderCache.release(sb), new ACallableS0S2101000_11(this, i, str, str2, 2));
    }

    @JavascriptInterface
    public String publish(final String str, final String str2, final int[] iArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebBridge publish event:");
        sb.append(str);
        sb.append(" param:");
        sb.append(str2);
        return (String) BdpPool.directRun(StringBuilderCache.release(sb), new Callable<String>() { // from class: X.0JPG
            @Override // java.util.concurrent.Callable
            public final String call() {
                List<String> list;
                BdpLogger.d("WebBridge", " publish event ", str, " param ", str2, " webviewIds ", iArr);
                if (C0JPH.LJFF && (list = C0JPH.LJI) != null && !list.contains(str)) {
                    BdpLogger.e("WebBridge", "intercept illegal event: ", str);
                    return null;
                }
                ((JsRuntimeService) this.d.LIZ.getService(JsRuntimeService.class)).sendMsgToJsCore(str, str2, this.d.LIZIZ.getWebViewId());
                return null;
            }
        });
    }
}
