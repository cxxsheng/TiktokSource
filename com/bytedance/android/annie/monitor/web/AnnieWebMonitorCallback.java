package com.bytedance.android.annie.monitor.web;

import X.C1538060q1B;
import X.InterfaceC1483760obb;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class AnnieWebMonitorCallback extends C1538060q1B {
    public static boolean LIZIZ = true;
    public static final Lazy<Map<String, String>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(40));

    public AnnieWebMonitorCallback() {
        super(null);
    }

    @Override // X.C1538060q1B
    public final void LJJ(WebView webView) {
        WebViewMonitorHelper.getInstance().report();
    }

    @Override // X.C1538060q1B
    public final void LJIIJ(WebView webView) {
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().onAttachedToWindow(webView);
        }
    }

    @Override // X.C1538060q1B
    public final void LJIIJJI(WebView webView) {
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().destroy(webView);
        }
    }

    @Override // X.C1538060q1B
    public final void LJIILL(WebView webView) {
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().goBack(webView);
        }
    }

    @Override // X.C1538060q1B
    public final void LJJIFFI(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().handleViewCreate(webView);
        }
    }

    @Override // X.C1538060q1B
    public final void LJJII(WebView webView) {
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().reload(webView);
        }
    }

    @Override // X.C1538060q1B
    public final void LJIIZILJ(WebView webView, String str) {
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().onLoadUrl(webView, str);
        }
    }

    @Override // X.C1538060q1B
    public final void LJIJ(WebView webView, int i) {
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().onProgressChanged(webView, i);
        }
    }

    @Override // X.C1538060q1B, X.InterfaceC1538090q1E
    public final void onPageFinished(View view, String str) {
        if (!(view instanceof WebView)) {
            return;
        }
        super.onPageFinished(view, str);
        if (!AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().onPageFinished((WebView) view, str);
        }
    }

    @Override // X.C1538060q1B
    public final void LJJIII(WebView webView, String str, boolean z) {
        WebViewMonitorHelper.getInstance().onClientOffline(webView, str, z);
    }

    @Override // X.C1538060q1B
    public final void LJIJI(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Uri url;
        String path;
        if ((webResourceRequest == null || webResourceRequest.isForMainFrame() || (url = webResourceRequest.getUrl()) == null || (path = url.getPath()) == null || !StringsKt__StringsJVMKt.endsWith$default(path, "favicon.ico", false, 2, null)) && !AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().handleRequestError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // X.C1538060q1B
    public final void LJIJJ(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Uri url;
        String path;
        if ((webResourceRequest == null || webResourceRequest.isForMainFrame() || (url = webResourceRequest.getUrl()) == null || (path = url.getPath()) == null || !StringsKt__StringsJVMKt.endsWith$default(path, "favicon.ico", false, 2, null)) && !AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
            WebViewMonitorHelper.getInstance().handleRequestHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // X.C1538060q1B, X.InterfaceC1538090q1E
    public final void LJ(View view, String str, Bitmap bitmap, boolean z) {
        String str2;
        if (!(view instanceof WebView)) {
            return;
        }
        try {
            String str3 = "yes";
            if (AnnieConfigSettingKeys.ENABLE_HYBRID_KIT.LIZ().booleanValue()) {
                IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                WebView webView = (WebView) view;
                Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_WEB_PRE_CREATE.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_WEB_PRE_CREATE.value");
                if (boolLIZ.booleanValue()) {
                    str2 = "yes";
                } else {
                    str2 = "no";
                }
                webViewMonitorHelper.addContext(webView, "webkit_pre_create", str2);
            } else {
                WebViewMonitorHelper.getInstance().onPageStarted((WebView) view, str);
            }
            String strLJLJLJ = ((InterfaceC1483760obb) Annie.LJIIIZ(InterfaceC1483760obb.class, "host")).LJLJLJ();
            if (strLJLJLJ != null) {
                WebViewMonitorHelper.getInstance().addContext((WebView) view, "webcast_sdk_version", strLJLJLJ);
            }
            WebViewMonitorHelper.getInstance().addContext((WebView) view, "use_new_container", ProfileManager.VERSION);
            IWebViewMonitorHelper webViewMonitorHelper2 = WebViewMonitorHelper.getInstance();
            WebView webView2 = (WebView) view;
            if (!LIZIZ) {
                str3 = "no";
            }
            webViewMonitorHelper2.addContext(webView2, "engine_first_open", str3);
            LIZIZ = false;
            Map<String, String> value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-annieMonitorAbConfig>(...)");
            for (Map.Entry<String, String> entry : value.entrySet()) {
                WebViewMonitorHelper.getInstance().addContext((WebView) view, entry.getKey(), entry.getValue());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.web.ann67", "opagsta7", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        super.LJ(view, str, bitmap, z);
    }
}
