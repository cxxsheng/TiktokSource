package X;

import android.content.Context;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.11Yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19561411Yj implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ AdDownloadModel c;
    public final /* synthetic */ AdDownloadEventConfig d;
    public final /* synthetic */ JSONObject e;
    public final /* synthetic */ AbstractC19555311Wa f;
    public final /* synthetic */ C11UU g;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
    
        r6.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0090, code lost:
    
        r2 = r0;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r10 = this;
            X.0pQZ r0 = X.C1515360pQZ.LIZ
            java.lang.String r1 = r10.a
            r0.getClass()
            java.lang.String r5 = "1"
            java.lang.String r4 = "grea1ur"
            java.lang.String r3 = "c.b.a.ad.rif.do.RifleAppDownloadBridgeUtils"
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r2 = 0
            if (r0 != 0) goto L91
            java.net.URL r8 = new java.net.URL     // Catch: java.net.MalformedURLException -> L86
            r8.<init>(r1)     // Catch: java.net.MalformedURLException -> L86
            r7 = 0
            r1 = 0
        L1b:
            int r9 = r1 + 1
            r0 = 5
            if (r1 >= r0) goto L91
            java.net.URLConnection r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(r8)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L7d
            if (r6 == 0) goto L61
            java.net.HttpURLConnection r6 = (java.net.HttpURLConnection) r6     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L7d
            r6.setInstanceFollowRedirects(r7)     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            r0 = 5000(0x1388, float:7.006E-42)
            r6.setConnectTimeout(r0)     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            r6.setReadTimeout(r0)     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(r6)     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 == r0) goto L5a
            r0 = 307(0x133, float:4.3E-43)
            if (r1 == r0) goto L4b
            r0 = 308(0x134, float:4.32E-43)
            if (r1 == r0) goto L4b
            switch(r1) {
                case 300: goto L4b;
                case 301: goto L4b;
                case 302: goto L4b;
                case 303: goto L4b;
                default: goto L46;
            }     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
        L46:
            java.lang.String r0 = r8.toString()     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            goto L79
        L4b:
            java.lang.String r0 = "Location"
            java.lang.String r1 = r6.getHeaderField(r0)     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            java.net.URL r0 = new java.net.URL     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            r0.<init>(r8, r1)     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            r6.disconnect()     // Catch: java.net.MalformedURLException -> L86
            goto L76
        L5a:
            java.lang.String r0 = r8.toString()     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L7f
            goto L79
        L5f:
            r1 = move-exception
            goto L6b
        L61:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L7d
            java.lang.String r0 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            r1.<init>(r0)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L7d
            throw r1     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L7d
        L69:
            r1 = move-exception
            r6 = r2
        L6b:
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L7f
            if (r6 == 0) goto L77
            r6.disconnect()     // Catch: java.net.MalformedURLException -> L86
            goto L77
        L76:
            r8 = r0
        L77:
            r1 = r9
            goto L1b
        L79:
            r6.disconnect()     // Catch: java.net.MalformedURLException -> L86
            goto L90
        L7d:
            r0 = move-exception
            goto L85
        L7f:
            r0 = move-exception
            if (r6 == 0) goto L85
            r6.disconnect()     // Catch: java.net.MalformedURLException -> L86
        L85:
            throw r0     // Catch: java.net.MalformedURLException -> L86
        L86:
            r1 = move-exception
            java.lang.String r0 = "java/net/MalformedURLException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L91
        L90:
            r2 = r0
        L91:
            android.os.Handler r1 = com.bytedance.ies.android.base.runtime.thread.ThreadUtils.LIZ()
            X.11Wx r0 = new X.11Wx
            r0.<init>()
            r1.post(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19561411Yj.run():void");
    }

    public RunnableC19561411Yj(C11UU c11uu, String str, Context context, AdDownloadModel adDownloadModel, AdDownloadEventConfig adDownloadEventConfig, JSONObject jSONObject, AbstractC19555311Wa abstractC19555311Wa) {
        this.g = c11uu;
        this.a = str;
        this.b = context;
        this.c = adDownloadModel;
        this.d = adDownloadEventConfig;
        this.e = jSONObject;
        this.f = abstractC19555311Wa;
    }
}
