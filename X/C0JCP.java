package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.websocket.UnixSocketFactory;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JCP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JCP extends C0JCN {
    public static UnixSocketFactory LJIIIIZZ;
    public NativeNestWebView LJFF;
    public int LJI;
    public JSONObject LJII;

    @Override // X.C0JCN
    public final void LJI() {
        this.LJFF.onInspectReady();
    }

    @Override // X.C0JCN
    public final OkHttpClient LIZLLL() {
        if (LJIIIIZZ == null) {
            LJIIIIZZ = new UnixSocketFactory();
        }
        OkHttpClient.Builder builderNewBuilder = NetBus.getDebugClient().newBuilder();
        builderNewBuilder.socketFactory(LJIIIIZZ);
        builderNewBuilder.dns(LJIIIIZZ);
        builderNewBuilder.proxySelector(new ProxySelector() { // from class: X.0JCV
            @Override // java.net.ProxySelector
            public final List<Proxy> select(URI uri) {
                return null;
            }

            @Override // java.net.ProxySelector
            public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
                BdpLogger.e("WebViewRenderViewDebugger", iOException.getMessage());
            }
        });
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
    }

    @Override // X.C0JCN
    public final String LJ() throws InterruptedException {
        if (this.LJFF == null) {
            return "";
        }
        if (LJIIIIZZ == null) {
            LJIIIIZZ = new UnixSocketFactory();
        }
        int iMyPid = Process.myPid();
        UnixSocketFactory unixSocketFactory = LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webview_devtools_remote_");
        sb.append(iMyPid);
        HttpUrl httpUrlUrlForPath = unixSocketFactory.urlForPath(StringBuilderCache.release(sb), "json");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("WebViewRenderViewDebugger", httpUrlUrlForPath);
        }
        Request.Builder builder = new Request.Builder();
        builder.url(httpUrlUrlForPath);
        builder.addHeader("Host", "");
        Request requestBuild = builder.build();
        OkHttpClient okHttpClientLIZLLL = LIZLLL();
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(300L);
                String strString = okHttpClientLIZLLL.newCall(requestBuild).execute().body().string();
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("WebViewRenderViewDebugger", "inspect", strString);
                }
                JSONArray jSONArray = new JSONArray(strString);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                    String strOptString = jSONObject.optString("url");
                    String strOptString2 = jSONObject.optString("id");
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("WebViewRenderViewDebugger", strOptString2, strOptString);
                    }
                    if (strOptString.contains(this.LJFF.getPageFrameUrl())) {
                        UnixSocketFactory unixSocketFactory2 = LJIIIIZZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("webview_devtools_remote_");
                        sb2.append(iMyPid);
                        return unixSocketFactory2.urlForPath(StringBuilderCache.release(sb2), "devtools", "page", strOptString2).toString();
                    }
                }
            } catch (IOException | InterruptedException | JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ren.ren1.we.web13", "glocins4ur", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("WebViewRenderViewDebugger", e);
            }
        }
        return "";
    }

    public C0JCP(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // X.C0JCN
    public final void LJII(JSONObject jSONObject) throws JSONException {
        final JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null) {
            if (this.LJI != jSONObject.optInt("id", -1)) {
                super.LJII(jSONObject);
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("model")) != null) {
                BdpPool.runOnMain(new Runnable() { // from class: X.0IiK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJFF.getElementsLayout().highlightNode(this.b.LJII, jSONObjectOptJSONObject);
                    }
                });
            }
            this.LJI = 0;
        }
    }

    public final JSONObject LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", this.LJI).put("method", "DOM.getBoxModel").put("params", new JSONObject().put("nodeId", jSONObject.optInt("nodeId")));
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ren.ren1.we.web13", "bureboxmod", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    @Override // X.C0JCN, X.InterfaceC472760IZb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r7) throws org.json.JSONException {
        /*
            r6 = this;
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> La1
            r5.<init>(r7)     // Catch: org.json.JSONException -> La1
            java.lang.String r0 = "method"
            java.lang.String r3 = r5.optString(r0)     // Catch: org.json.JSONException -> La1
            java.lang.String r0 = "params"
            org.json.JSONObject r4 = r5.optJSONObject(r0)     // Catch: org.json.JSONException -> La1
            int r1 = r3.hashCode()     // Catch: org.json.JSONException -> La1
            r0 = -910648236(0xffffffffc9b89c54, float:-1512330.5)
            r2 = 1
            if (r1 == r0) goto L29
            r0 = 1061631896(0x3f473798, float:0.77819204)
            if (r1 != r0) goto L33
            java.lang.String r0 = "Overlay.highlightNode"
            boolean r0 = r3.equals(r0)     // Catch: org.json.JSONException -> La1
            if (r0 == 0) goto L33
            goto L35
        L29:
            java.lang.String r0 = "Overlay.hideHighlight"
            boolean r0 = r3.equals(r0)     // Catch: org.json.JSONException -> La1
            if (r0 == 0) goto L33
            r0 = 1
            goto L36
        L33:
            r0 = -1
            goto L36
        L35:
            r0 = 0
        L36:
            java.lang.String r3 = "result"
            java.lang.String r1 = "id"
            if (r0 == 0) goto L6c
            if (r0 == r2) goto L42
            super.LIZIZ(r7)     // Catch: org.json.JSONException -> La1
            return
        L42:
            X.0IiJ r0 = new X.0IiJ     // Catch: org.json.JSONException -> La1
            r0.<init>()     // Catch: org.json.JSONException -> La1
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMain(r0)     // Catch: org.json.JSONException -> La1
            int r0 = r5.optInt(r1)     // Catch: org.json.JSONException -> La1
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> La1
            r2.<init>()     // Catch: org.json.JSONException -> La1
            r2.put(r1, r0)     // Catch: org.json.JSONException -> La1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> La1
            r0.<init>()     // Catch: org.json.JSONException -> La1
            r2.put(r3, r0)     // Catch: org.json.JSONException -> La1
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.LIZ     // Catch: org.json.JSONException -> La1
            java.lang.Class<com.tt.miniapp.debug.remote.RemoteDebugManager> r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)     // Catch: org.json.JSONException -> La1
            com.tt.miniapp.debug.remote.RemoteDebugManager r0 = (com.tt.miniapp.debug.remote.RemoteDebugManager) r0     // Catch: org.json.JSONException -> La1
            r0.sendToWebViewDevTool(r2)     // Catch: org.json.JSONException -> La1
            return
        L6c:
            int r0 = r5.optInt(r1)     // Catch: org.json.JSONException -> La1
            r6.LJI = r0     // Catch: org.json.JSONException -> La1
            r6.LJII = r4     // Catch: org.json.JSONException -> La1
            if (r4 == 0) goto L81
            org.json.JSONObject r0 = r6.LJIIIIZZ(r4)     // Catch: org.json.JSONException -> La1
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> La1
            super.LIZIZ(r0)     // Catch: org.json.JSONException -> La1
        L81:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> La1
            r2.<init>()     // Catch: org.json.JSONException -> La1
            int r0 = r6.LJI     // Catch: org.json.JSONException -> La1
            r2.put(r1, r0)     // Catch: org.json.JSONException -> La1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> La1
            r0.<init>()     // Catch: org.json.JSONException -> La1
            r2.put(r3, r0)     // Catch: org.json.JSONException -> La1
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.LIZ     // Catch: org.json.JSONException -> La1
            java.lang.Class<com.tt.miniapp.debug.remote.RemoteDebugManager> r0 = com.tt.miniapp.debug.remote.RemoteDebugManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)     // Catch: org.json.JSONException -> La1
            com.tt.miniapp.debug.remote.RemoteDebugManager r0 = (com.tt.miniapp.debug.remote.RemoteDebugManager) r0     // Catch: org.json.JSONException -> La1
            r0.sendToWebViewDevTool(r2)     // Catch: org.json.JSONException -> La1
            return
        La1:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bd.ap.m.ren.ren1.we.web13"
            java.lang.String r0 = "sendeme"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0JCP.LIZIZ(java.lang.String):void");
    }
}
