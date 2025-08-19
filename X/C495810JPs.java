package X;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapphost.AppBrandLogger;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495810JPs {
    public static volatile String LJFF;
    public final BdpAppContext LIZ;
    public final WebView LIZIZ;
    public final InterfaceC495880JPz LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;

    public final boolean LIZIZ() {
        this.LIZIZ.getContext().getApplicationContext();
        if (C485420Iu1.LIZIZ(1, GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.ENABLE_WEBVIEW_IFRAME_CHECK) != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "url"
            r8 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7 = r12
            java.util.List<java.lang.String> r0 = r7.LJ
            r6 = 2
            r4 = 0
            r3 = 0
            if (r0 == 0) goto L2a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L15:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r4, r6, r3)
            if (r0 == 0) goto L15
            if (r1 != 0) goto Ld6
        L2a:
            java.util.List<java.lang.String> r0 = r7.LIZLLL
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto Ld6
            java.lang.String r2 = com.minigame.merge.miniapp.util.WebviewSchemaUtil.getSchema(r8)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
            java.lang.Class<com.minigame.merge.miniapp.util.WebviewSchemaUtil> r0 = com.minigame.merge.miniapp.util.WebviewSchemaUtil.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.util.WebviewSchemaUtil r0 = (com.minigame.merge.miniapp.util.WebviewSchemaUtil) r0
            java.lang.String r9 = "webview_schema"
            boolean r0 = r0.isWhiteList(r9, r2)
            r5 = 1
            if (r0 == 0) goto L68
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
            java.lang.Class<com.minigame.merge.miniapp.util.WebviewSchemaUtil> r0 = com.minigame.merge.miniapp.util.WebviewSchemaUtil.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.util.WebviewSchemaUtil r0 = (com.minigame.merge.miniapp.util.WebviewSchemaUtil) r0
            boolean r0 = r0.openSchema(r2, r8)
            if (r0 != 0) goto L67
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "open scheme error"
            r1[r4] = r0
            r1[r5] = r8
            java.lang.String r0 = "WebViewDomainInterceptor"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r1)
        L67:
            return r5
        L68:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
            java.lang.Class<com.minigame.merge.miniapp.util.WebviewSchemaUtil> r0 = com.minigame.merge.miniapp.util.WebviewSchemaUtil.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.util.WebviewSchemaUtil r0 = (com.minigame.merge.miniapp.util.WebviewSchemaUtil) r0
            boolean r0 = r0.isDefaultSchema(r2)
            r10 = r14
            if (r0 != 0) goto La6
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.LIZ
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getAppId()
            java.lang.String r0 = "tt8535f3881a1ffba5"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L9c
            java.lang.String r0 = "tbopen"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 != 0) goto L9b
            java.lang.String r0 = "tmall"
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L9c
        L9b:
            return r5
        L9c:
            kotlin.jvm.internal.ALambdaS6S2110000_11 r6 = new kotlin.jvm.internal.ALambdaS6S2110000_11
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMain(r6)
            return r5
        La6:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService> r0 = com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService r0 = (com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService) r0
            java.lang.String r9 = "webview"
            boolean r0 = r0.isSafeDomain(r9, r8)
            if (r0 != 0) goto Ld6
            kotlin.jvm.internal.ALambdaS6S2110000_11 r6 = new kotlin.jvm.internal.ALambdaS6S2110000_11
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMain(r6)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZ
            X.0IaP r2 = new X.0IaP
            java.lang.String r0 = "mp_webview_invalid_domain"
            r2.<init>(r0, r1, r3, r3)
            com.bytedance.bdp.appbase.base.event.BdpAppEvent$Builder r1 = r2.LIZ
            java.lang.String r0 = "host"
            r1.kv(r0, r8)
            r2.LIZ()
            return r5
        Ld6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C495810JPs.LIZ(java.lang.String, boolean):boolean");
    }

    public C495810JPs(BdpAppContext appContext, WebView webView, C495860JPx listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = appContext;
        this.LIZIZ = webView;
        this.LIZJ = listener;
        this.LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"about:blank", "about:srcdoc"});
        if (LIZIZ()) {
            webView.addJavascriptInterface(new Object() { // from class: X.0JPu
                @JavascriptInterface
                public final void checkIFrameSrc(String str) {
                    if (str != null) {
                        C495810JPs c495810JPs = this.LIZ;
                        c495810JPs.getClass();
                        try {
                            JSONArray jSONArray = new JSONArray(str);
                            int length = jSONArray.length();
                            if (length >= 1) {
                                int i = 0;
                                do {
                                    String url = jSONArray.optString(i);
                                    if (!TextUtils.isEmpty(url)) {
                                        Intrinsics.checkNotNullExpressionValue(url, "url");
                                        c495810JPs.LIZ(url, true);
                                    }
                                    i++;
                                } while (i < length);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.web64", "res5subfrasr", "org/json/JSONException", ProfileManager.VERSION);
                            AppBrandLogger.e("WebViewDomainInterceptor", e);
                        }
                    }
                }
            }, "ttWebBridge");
        }
        appContext.getApplicationContext();
        this.LJ = C485420Iu1.LJFF(GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.WEBVIEW_URL_IGNORE_LIST);
    }
}
