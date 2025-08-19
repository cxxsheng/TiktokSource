package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.websocket.UnixSocketFactory;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;
import org.json.JSONObject;

/* renamed from: X.0JCQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JCQ {
    public static UnixSocketFactory LIZLLL;
    public volatile WebSocket LIZ;
    public final BdpAppContext LIZIZ;
    public String LIZJ;

    public static OkHttpClient LIZ() {
        if (LIZLLL == null) {
            LIZLLL = new UnixSocketFactory();
        }
        OkHttpClient.Builder builderNewBuilder = NetBus.getDebugClient().newBuilder();
        builderNewBuilder.socketFactory(LIZLLL);
        builderNewBuilder.dns(LIZLLL);
        builderNewBuilder.proxySelector(new ProxySelector() { // from class: X.0JCU
            @Override // java.net.ProxySelector
            public final List<Proxy> select(URI uri) {
                return null;
            }

            @Override // java.net.ProxySelector
            public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
                BdpLogger.e("WebViewProfiler", iOException.getMessage());
            }
        });
        return GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
    }

    public C0JCQ(BdpAppContext bdpAppContext) {
        this.LIZIZ = bdpAppContext;
    }

    public final void LIZLLL(String str) {
        BdpLogger.i("WebViewProfiler", str);
        if (this.LIZ != null) {
            this.LIZ.send(str);
        }
    }

    public final void LIZJ(JSONObject jSONObject) {
        BdpLogger.i("WebViewProfiler", jSONObject);
        if (this.LIZIZ != null) {
            String strOptString = jSONObject.optString("method");
            strOptString.getClass();
            if (!strOptString.equals("Tracing.tracingComplete")) {
                if (!strOptString.equals("Tracing.dataCollected")) {
                    ((MpTimeLineReporterService) this.LIZIZ.getService(MpTimeLineReporterService.class)).onReceiveWebViewMessage(jSONObject, this.LIZJ);
                    return;
                } else {
                    ((MpTimeLineReporterService) this.LIZIZ.getService(MpTimeLineReporterService.class)).collectWebViewTraceData(jSONObject);
                    return;
                }
            }
            ((MpTimeLineReporterService) this.LIZIZ.getService(MpTimeLineReporterService.class)).collectWebViewTraceDataCompleted(jSONObject);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x007a, code lost:
    
        r3 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r1, 0);
        r1 = r3.optString("url");
        r4 = r3.optString("id");
        com.bytedance.bdp.appbase.base.log.BdpLogger.i("WebViewProfiler", r4, r1);
        r3 = X.C0JCQ.LIZLLL;
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append("webview_devtools_remote_");
        r0.append(r10);
        r6 = r3.urlForPath(com.bytedance.memoryx.StringBuilderCache.release(r0), "devtools", "page", r4).toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final boolean r15) {
        /*
            r14 = this;
            okhttp3.OkHttpClient r5 = LIZ()
            com.tt.miniapp.websocket.UnixSocketFactory r0 = X.C0JCQ.LIZLLL
            if (r0 != 0) goto Lf
            com.tt.miniapp.websocket.UnixSocketFactory r0 = new com.tt.miniapp.websocket.UnixSocketFactory
            r0.<init>()
            X.C0JCQ.LIZLLL = r0
        Lf:
            int r10 = android.os.Process.myPid()
            com.tt.miniapp.websocket.UnixSocketFactory r3 = X.C0JCQ.LIZLLL
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "webview_devtools_remote_"
            r0.append(r2)
            r0.append(r10)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.String r0 = "json"
            okhttp3.HttpUrl r3 = r3.urlForPath(r1, r0)
            r9 = 1
            java.lang.Object[] r0 = new java.lang.Object[r9]
            r8 = 0
            r0[r8] = r3
            java.lang.String r7 = "WebViewProfiler"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r7, r0)
            okhttp3.Request$Builder r1 = new okhttp3.Request$Builder
            r1.<init>()
            r1.url(r3)
            java.lang.String r0 = "Host"
            java.lang.String r6 = ""
            r1.addHeader(r0, r6)
            okhttp3.Request r12 = r1.build()
            okhttp3.OkHttpClient r4 = LIZ()
            r3 = 0
            goto L53
        L50:
            java.lang.Thread.sleep(r0)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
        L53:
            okhttp3.Call r0 = r4.newCall(r12)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            okhttp3.Response r0 = r0.execute()     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            okhttp3.ResponseBody r0 = r0.body()     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.String r13 = r0.string()     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            r11 = 2
            java.lang.Object[] r1 = new java.lang.Object[r11]     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.String r0 = "inspect"
            r1[r8] = r0     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            r1[r9] = r13     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r7, r1)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            r1.<init>(r13)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            int r0 = r1.length()     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            if (r0 <= 0) goto Lb1
            org.json.JSONObject r3 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r1, r8)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.String r0 = "url"
            java.lang.String r1 = r3.optString(r0)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.String r0 = "id"
            java.lang.String r4 = r3.optString(r0)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.Object[] r0 = new java.lang.Object[r11]     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            r0[r8] = r4     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            r0[r9] = r1     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r7, r0)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            com.tt.miniapp.websocket.UnixSocketFactory r3 = X.C0JCQ.LIZLLL     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            r0.append(r2)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            r0.append(r10)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.String r1 = "devtools"
            java.lang.String r0 = "page"
            okhttp3.HttpUrl r0 = r3.urlForPath(r2, r1, r0, r4)     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            java.lang.String r6 = r0.toString()     // Catch: org.json.JSONException -> Lbc java.io.IOException -> Lbe java.lang.InterruptedException -> Lc0
            goto Ld3
        Lb1:
            int r3 = r3 + 1
            r0 = 10
            if (r3 >= r0) goto Ld3
            if (r3 <= 0) goto L53
            r0 = 300(0x12c, double:1.48E-321)
            goto L50
        Lbc:
            r4 = move-exception
            goto Lc1
        Lbe:
            r4 = move-exception
            goto Lc1
        Lc0:
            r4 = move-exception
        Lc1:
            java.lang.String r3 = "java/io/IOException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bd.ap.m.ren.ren1.we.web15"
            java.lang.String r0 = "glocins4ur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object[] r0 = new java.lang.Object[r9]
            r0[r8] = r4
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r7, r0)
        Ld3:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto Lda
            return
        Lda:
            okhttp3.Request$Builder r0 = new okhttp3.Request$Builder
            r0.<init>()
            r0.url(r6)
            okhttp3.Request r1 = r0.build()
            X.0JCT r0 = new X.0JCT
            r0.<init>()
            r5.newWebSocket(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0JCQ.LIZIZ(boolean):void");
    }
}
