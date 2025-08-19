package com.bytedance.android.ad.security.adlp;

import X.C0W9D;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceExtension;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceManager;
import com.bytedance.android.ad.security.api.adlp.IAdLpSecService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.core.webview.WebViewContainer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class AdLpSecServiceImpl implements IAdLpSecService {
    @Override // com.bytedance.android.ad.security.api.adlp.IAdLpSecService
    public C0W9D createAdLpSecManager(final WebView webView, final String str, final String str2, final String str3) {
        return new C0W9D(webView, str, str2, str3) { // from class: X.0W8y
            public final AtomicBoolean LIZ;
            public final AdLpSecResourceManager LIZIZ;
            public final C822670W8w LIZJ;
            public final WebView LIZLLL;
            public final String LJ;
            public final String LJFF;
            public final String LJI;

            @Override // X.C0W9D
            public final void onDestroy() {
                if (this.LIZ.compareAndSet(false, true)) {
                    AdLpSecResourceManager adLpSecResourceManager = this.LIZIZ;
                    if (((Boolean) adLpSecResourceManager.LIZLLL.getValue()).booleanValue()) {
                        AdLpSecResourceExtension adLpSecResourceExtension = adLpSecResourceManager.LJ;
                        adLpSecResourceExtension.LJ().destroy(adLpSecResourceManager.LJFF);
                    }
                    getClass();
                }
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [X.0W8w] */
            {
                this.LIZLLL = webView;
                this.LJ = str;
                this.LJFF = str2;
                this.LJI = str3;
                new AtomicBoolean(false);
                this.LIZ = new AtomicBoolean(false);
                this.LIZIZ = new AdLpSecResourceManager(this.LIZLLL, this.LJ, this.LJFF, this.LJI);
                this.LIZJ = new Object(webView, str, str2) { // from class: X.0W8w
                    {
                        if (webView instanceof WebViewContainer) {
                            final WebViewContainer webViewContainer = (WebViewContainer) webView;
                            AbstractC822500W8f<WebViewContainer> abstractC822500W8f = new AbstractC822500W8f<WebViewContainer>(webViewContainer, str2) { // from class: X.0W9Q
                                public final C0W9T g;
                                public final WebViewContainer h;
                                public final String i;

                                @Override // X.AbstractC822500W8f
                                public final void LIZJ() {
                                    Object objCreateFailure;
                                    try {
                                        objCreateFailure = new JSONObject(this.i).optString("req_id");
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.ttwv.AdLpSecTTWVExtension", "greqid", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = null;
                                    }
                                    final String str4 = (String) objCreateFailure;
                                    if (str4 != null) {
                                        WebViewContainer webViewContainer2 = this.h;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("ttwebview:/*ad_req_id=");
                                        sb.append(str4);
                                        sb.append("*/;");
                                        webViewContainer2.evaluateJavascript(StringBuilderCache.release(sb), new ValueCallback<String>() { // from class: X.0W8n
                                            @Override // android.webkit.ValueCallback
                                            public final void onReceiveValue(String str5) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("pass req id to ttwebview success, req_id = ");
                                                sb2.append(str4);
                                                C1572190quE.LIZ("AdLpSecTTWVExtension", StringBuilderCache.release(sb2));
                                            }
                                        });
                                    }
                                    C0W9V c0w9v = this.g.LIZ;
                                    if (c0w9v != null && c0w9v.LIZ) {
                                        this.h.evaluateJavascript("ttwebview:/*sccFingerprintHook*/;", null);
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
                                {
                                    /*
                                        r5 = this;
                                        r5.<init>()
                                        r5.h = r6
                                        r5.i = r7
                                        X.0W9T r0 = X.C0W9T.LIZIZ
                                        X.0W9R r0 = X.C0W9R.LJI     // Catch: java.lang.Throwable -> L22
                                        com.bytedance.news.common.settings.IndividualManager r1 = r0.LIZLLL()     // Catch: java.lang.Throwable -> L22
                                        if (r1 == 0) goto L2e
                                        java.lang.Class<com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings> r0 = com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings.class
                                        java.lang.Object r0 = r1.obtain(r0)     // Catch: java.lang.Throwable -> L22
                                        com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings r0 = (com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings) r0     // Catch: java.lang.Throwable -> L22
                                        if (r0 == 0) goto L2e
                                        X.0W9T r0 = r0.getAdLpSecWebSettings()     // Catch: java.lang.Throwable -> L22
                                        if (r0 == 0) goto L2e
                                        goto L30
                                    L22:
                                        r4 = move-exception
                                        java.lang.String r3 = "java/lang/Throwable"
                                        java.lang.String r2 = "1"
                                        java.lang.String r1 = "c.b.a.ad.sec.adlp.set1.AdLpSecWebSettingsHolder$Companion"
                                        java.lang.String r0 = "createAdLpSecWebSettings"
                                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                    L2e:
                                        X.0W9T r0 = X.C0W9T.LIZIZ
                                    L30:
                                        r5.g = r0
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C0W9Q.<init>(com.bytedance.webx.core.webview.WebViewContainer, java.lang.String):void");
                                }
                            };
                            C0W92 extendableContext = webViewContainer.getExtendableContext();
                            if (extendableContext != null) {
                                extendableContext.LIZ(abstractC822500W8f);
                            }
                        }
                    }
                };
            }
        };
    }
}
