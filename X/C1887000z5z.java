package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.net.FrescoTTNetFetcher;
import com.facebook.net.RetryInterceptManager;
import com.optimize.statistics.FrescoMonitor;
import com.optimize.statistics.IMonitorHookV2;
import com.optimize.statistics.ImageTraceListener;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0z5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887000z5z extends BaseRequestListener {
    public static final ExecutorService LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0z61
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new TransmitThread(runnable, "fresco-trace-monitor");
        }
    });
    public final ConcurrentHashMap<String, C1886960z5v> LIZ;
    public final C1887010z60 LIZIZ;

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public void onProducerEvent(String str, String str2, String str3) {
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map) {
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final boolean requiresExtraMap(String str) {
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0z60, X.0zD8] */
    public C1887000z5z() {
        ?? r1 = new InterfaceC1891430zD8() { // from class: X.0z60
            @Override // X.InterfaceC1891430zD8
            public final void LIZ(long j, long j2, C1887030z62 c1887030z62, HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
                LIZJ(j, j2, c1887030z62, httpRequestInfo, null, jSONObject);
            }

            @Override // X.InterfaceC1891430zD8
            public final void LIZIZ(long j, long j2, C1887030z62 c1887030z62, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject) throws JSONException {
                LIZJ(j, j2, c1887030z62, httpRequestInfo, th, jSONObject);
            }

            public final void LIZJ(long j, long j2, C1887030z62 c1887030z62, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject) throws JSONException {
                int iIntValue;
                long jLongValue;
                String str;
                Object objRemove = jSONObject.remove("requestId");
                Object objRemove2 = jSONObject.remove("retryCount");
                Object objRemove3 = jSONObject.remove("queue_time");
                Object objRemove4 = jSONObject.remove("fetch_time");
                Object objRemove5 = jSONObject.remove("netClientType");
                String str2 = c1887030z62.LIZIZ;
                Iterator it = ((ArrayList) FrescoMonitor.LIZ).iterator();
                while (it.hasNext()) {
                    ImageTraceListener imageTraceListener = (ImageTraceListener) it.next();
                    if (imageTraceListener != null) {
                        str = str2;
                        imageTraceListener.imageNetCallBack(j, j2, str2, httpRequestInfo, th, jSONObject);
                    } else {
                        str = str2;
                    }
                    str2 = str;
                }
                try {
                    if (objRemove instanceof String) {
                        String str3 = (String) objRemove;
                        if (TextUtils.isEmpty(str3)) {
                            return;
                        }
                        if (objRemove2 instanceof Integer) {
                            iIntValue = ((Integer) objRemove2).intValue();
                        } else {
                            iIntValue = -1;
                        }
                        long jLongValue2 = -1;
                        if (objRemove3 instanceof Long) {
                            jLongValue = ((Long) objRemove3).longValue();
                        } else {
                            jLongValue = -1;
                        }
                        if (objRemove4 instanceof Long) {
                            jLongValue2 = ((Long) objRemove4).longValue();
                        }
                        try {
                            C1886960z5v c1886960z5v = this.LIZ.LIZ.get(str3);
                            if (c1886960z5v == null) {
                                return;
                            }
                            JSONObject jSONObject2 = c1886960z5v.LIZJ;
                            jSONObject2.put("is_request_network", true);
                            jSONObject2.put("http_status", jSONObject.optInt("http_status", 0));
                            jSONObject2.put("retry_count", iIntValue);
                            jSONObject2.put("queue_duration", jLongValue);
                            jSONObject2.put("download_duration", jLongValue2);
                            if ((objRemove5 instanceof String) && !TextUtils.isEmpty((String) objRemove5)) {
                                jSONObject2.put("netClientType", objRemove5);
                            }
                            C1887000z5z.LJFF(httpRequestInfo, jSONObject2);
                            C1887000z5z.LJI(c1887030z62, jSONObject2);
                        } catch (Exception e) {
                            e = e;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        };
        this.LIZIZ = r1;
        this.LIZ = new ConcurrentHashMap<>();
        FrescoTTNetFetcher.LIZIZ = r1;
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestCancellation(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ.submit(new Runnable() { // from class: X.0z5s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1887000z5z c1887000z5z = this.c;
                String str2 = str;
                long j = jCurrentTimeMillis;
                C1886960z5v c1886960z5vRemove = c1887000z5z.LIZ.remove(str2);
                if (c1886960z5vRemove != null) {
                    if (FrescoMonitor.LJII) {
                        ALogService.dSafely("Fresco", String.format(null, "time %d: onRequestCancellation: {requestId: %s, elapsedTime: %d ms}", Long.valueOf(j), str2, Long.valueOf(C1887000z5z.LIZIZ(j, Long.valueOf(c1886960z5vRemove.LIZ)))));
                    }
                    JSONObject jSONObject = c1886960z5vRemove.LIZJ;
                    try {
                        jSONObject.put("load_status", "cancel");
                        jSONObject.put("duration", C1887000z5z.LIZIZ(j, Long.valueOf(c1886960z5vRemove.LIZ)));
                        jSONObject.put("timestamp", Long.valueOf(c1886960z5vRemove.LIZ));
                        synchronized (RetryInterceptManager.LIZJ()) {
                        }
                        jSONObject.put("retry_open", 0);
                    } catch (JSONException e) {
                        FLog.e("FrescoTraceListener", e, "", new Object[0]);
                    }
                    C1887000z5z.LIZLLL(null, str2, c1886960z5vRemove.LIZLLL, jSONObject, false, jSONObject.optBoolean("is_request_network", false), true);
                    C1887000z5z.LJIIIIZZ(jSONObject);
                }
            }
        });
    }

    public static boolean LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.contains("Canceled") && !str.contains("canceled")) {
            return false;
        }
        return true;
    }

    public static JSONObject LIZJ(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
            if (jSONObjectOptJSONObject == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("headers", jSONObject2);
                return jSONObject2;
            }
            return jSONObjectOptJSONObject;
        } catch (JSONException e) {
            FLog.e("FrescoTraceListener", "construct headers error", e.getMessage());
            return null;
        }
    }

    public static Pair LJII(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("x");
        if (strArrSplit.length != 2) {
            return null;
        }
        try {
            return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[0])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static void LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = null;
            String strOptString = jSONObject.optString("uri", null);
            String strOptString2 = jSONObject.optString("biz_tag", null);
            if (!TextUtils.isEmpty(strOptString)) {
                Uri uri = Uri.parse(strOptString);
                if (strOptString2 == null) {
                    String queryParameter = uri.getQueryParameter("biz_tag");
                    if (TextUtils.isEmpty(queryParameter)) {
                        queryParameter = uri.getQueryParameter("from");
                    }
                    if (queryParameter != null) {
                        jSONObject.put("biz_tag", queryParameter);
                    }
                }
                String queryParameter2 = uri.getQueryParameter("imagex_flight_id");
                String queryParameter3 = uri.getQueryParameter("imagex_vid");
                if (!TextUtils.isEmpty(queryParameter2) || !TextUtils.isEmpty(queryParameter3)) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObjectOptJSONObject);
                        }
                        jSONObject2 = jSONObjectOptJSONObject;
                    } catch (JSONException e) {
                        FLog.e("FrescoTraceListener", "construct extra error", e.getMessage());
                    }
                    jSONObject2.put("imagex_flight_id", queryParameter2);
                    jSONObject2.put("imagex_vid", queryParameter3);
                }
            }
        } catch (JSONException e2) {
            FLog.e("FrescoTraceListener", "uriQueryParamToExtra error", e2.getMessage());
        }
    }

    public static long LIZIZ(long j, Long l) {
        if (l != null) {
            return j - l.longValue();
        }
        return -1L;
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerStart(String str, String str2) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1886960z5v c1886960z5v = this.LIZ.get(str);
        if (c1886960z5v == null) {
            return;
        }
        ((HashMap) c1886960z5v.LIZIZ).put(O.C(str, str2), Long.valueOf(jCurrentTimeMillis));
        JSONObject jSONObject = c1886960z5v.LIZJ;
        if (jSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image_monitor_data");
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put(str2, new JSONObject());
                }
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJI(C1887030z62 c1887030z62, JSONObject jSONObject) throws JSONException {
        String value;
        String value2;
        try {
            SsResponse ssResponse = c1887030z62.LIZ;
            String str = "";
            if (ssResponse != null) {
                Header firstHeader = ssResponse.raw().getFirstHeader("Nw-Session-Trace");
                Header firstHeader2 = c1887030z62.LIZ.raw().getFirstHeader("x-net-info.remoteaddr");
                if (firstHeader == null) {
                    value2 = "";
                } else {
                    value2 = c1887030z62.LIZ.raw().getFirstHeader("Nw-Session-Trace").getValue();
                }
                value = firstHeader2 != null ? c1887030z62.LIZ.raw().getFirstHeader("x-net-info.remoteaddr").getValue() : "";
            } else {
                Map<String, String> map = c1887030z62.LIZJ;
                if (map == null) {
                    value = "";
                    value2 = "";
                } else {
                    value2 = map.get("Nw-Session-Trace");
                }
            }
            if (value2 == null) {
                value2 = "";
            }
            jSONObject.put("nw-session-trace", value2);
            if (value != null) {
                str = value;
            }
            jSONObject.put("server_ip", str);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJFF(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
        if (httpRequestInfo != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("requestStart", httpRequestInfo.requestStart);
                jSONObject2.put("responseBack", httpRequestInfo.responseBack);
                jSONObject2.put("completeReadResponse", httpRequestInfo.completeReadResponse);
                jSONObject2.put("requestEnd", httpRequestInfo.requestEnd);
                jSONObject2.put("recycleCount", httpRequestInfo.recycleCount);
                if (httpRequestInfo.httpClientType == 0) {
                    jSONObject2.put("timing_dns", httpRequestInfo.dnsTime);
                    jSONObject2.put("timing_connect", httpRequestInfo.connectTime);
                    jSONObject2.put("timing_ssl", httpRequestInfo.sslTime);
                    jSONObject2.put("timing_send", httpRequestInfo.sendTime);
                    jSONObject2.put("timing_wait", httpRequestInfo.ttfbMs);
                    jSONObject2.put("timing_receive", httpRequestInfo.receiveTime);
                    jSONObject2.put("timing_total", httpRequestInfo.totalTime);
                    jSONObject2.put("timing_isSocketReused", httpRequestInfo.isSocketReused);
                    jSONObject2.put("timing_totalSendBytes", httpRequestInfo.sentByteCount);
                    jSONObject2.put("timing_totalReceivedBytes", httpRequestInfo.receivedByteCount);
                    jSONObject2.put("timing_remoteIP", httpRequestInfo.remoteIp);
                    jSONObject2.put("request_log", httpRequestInfo.requestLog);
                }
                JSONObject jSONObject3 = httpRequestInfo.extraInfo;
                if (jSONObject3 != null) {
                    jSONObject2.put("req_info", jSONObject3);
                }
                jSONObject2.put("download", httpRequestInfo.downloadFile);
                jSONObject.put("net_timing_detail", jSONObject2);
                if (HttpClient.isCronetClientEnable()) {
                    jSONObject.put("netClientType", "CronetClient");
                } else {
                    jSONObject.put("netClientType", "TTOkhttp3Client");
                }
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener
    public final void onRequestIntermediateResult(final ImageRequest imageRequest, final String str, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ.submit(new Runnable(imageRequest, str, z, jCurrentTimeMillis) { // from class: X.0z5u
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a;
            public final /* synthetic */ long b;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1887000z5z c1887000z5z = this.c;
                String str2 = this.a;
                long j = this.b;
                C1886960z5v c1886960z5v = c1887000z5z.LIZ.get(str2);
                if (c1886960z5v != null && c1886960z5v.LJ) {
                    c1886960z5v.LJ = false;
                    JSONObject jSONObject = c1886960z5v.LIZJ;
                    if (jSONObject != null) {
                        try {
                            jSONObject.put("first_intermediate_result", C1887000z5z.LIZIZ(j, Long.valueOf(c1886960z5v.LIZ)));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }

            {
                this.a = str;
                this.b = jCurrentTimeMillis;
            }
        });
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestSuccess(final ImageRequest imageRequest, final String str, boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ.submit(new Runnable() { // from class: X.0z5r
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:105:0x02fb  */
            /* JADX WARN: Removed duplicated region for block: B:109:0x0323  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x032b  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x0345  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x034a  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0376  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x03b4  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x03e8  */
            /* JADX WARN: Removed duplicated region for block: B:164:0x03ee  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x03f1  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x047d  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x04d3  */
            /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:93:0x0291  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 1239
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1886920z5r.run():void");
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUltimateProducerReached(java.lang.String r5, java.lang.String r6, boolean r7) throws org.json.JSONException {
        /*
            r4 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0z5v> r0 = r4.LIZ
            java.lang.Object r0 = r0.get(r5)
            X.0z5v r0 = (X.C1886960z5v) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            org.json.JSONObject r1 = r0.LIZJ
            if (r1 != 0) goto L10
            return
        L10:
            java.lang.String r0 = "image_monitor_data"
            org.json.JSONObject r2 = r1.optJSONObject(r0)     // Catch: org.json.JSONException -> L6f
            if (r2 == 0) goto L73
            java.lang.String r1 = "image_origin"
            r6.getClass()     // Catch: org.json.JSONException -> L6f
            int r0 = r6.hashCode()
            r3 = 1
            switch(r0) {
                case -1914072202: goto L27;
                case -1307634203: goto L30;
                case -1224383234: goto L3a;
                case 656304759: goto L43;
                case 957714404: goto L4d;
                case 1023071510: goto L56;
                case 2109593398: goto L60;
                default: goto L25;
            }
        L25:
            r3 = 7
            goto L6b
        L27:
            java.lang.String r0 = "BitmapMemoryCacheGetProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L6a
            goto L25
        L30:
            java.lang.String r0 = "EncodedMemoryCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L25
            r3 = 4
            goto L6b
        L3a:
            java.lang.String r0 = "NetworkFetchProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L6b
            goto L25
        L43:
            java.lang.String r0 = "DiskCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L25
            r3 = 3
            goto L6b
        L4d:
            java.lang.String r0 = "BitmapMemoryCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L6a
            goto L25
        L56:
            java.lang.String r0 = "PostprocessedBitmapMemoryCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L25
            r3 = 6
            goto L6b
        L60:
            java.lang.String r0 = "PartialDiskCacheProducer"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L25
            r3 = 2
            goto L6b
        L6a:
            r3 = 5
        L6b:
            r2.put(r1, r3)     // Catch: org.json.JSONException -> L6f
            return
        L6f:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1887000z5z.onUltimateProducerReached(java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onProducerFinishWithSuccess(java.lang.String r49, java.lang.String r50, java.util.Map<java.lang.String, java.lang.String> r51) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1109
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1887000z5z.onProducerFinishWithSuccess(java.lang.String, java.lang.String, java.util.Map):void");
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestFailure(final ImageRequest imageRequest, final String str, final Throwable th, boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ.submit(new Runnable() { // from class: X.0z5w
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:102:0x021a  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x021f  */
            /* JADX WARN: Removed duplicated region for block: B:111:0x022c  */
            /* JADX WARN: Removed duplicated region for block: B:118:0x0279  */
            /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01c3  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01ed  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x01f6 A[Catch: JSONException -> 0x021c, TryCatch #1 {JSONException -> 0x021c, blocks: (B:96:0x01ee, B:98:0x01f6), top: B:124:0x01ee }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 641
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1886970z5w.run():void");
            }
        });
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("FrescoMonitor#onRequestStart");
        }
        C1886960z5v c1886960z5v = new C1886960z5v();
        c1886960z5v.LIZ = jCurrentTimeMillis;
        c1886960z5v.LIZLLL = obj;
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            if (FrescoMonitor.LJI) {
                try {
                    jSONObject.put("image_monitor_data", new JSONObject());
                } catch (JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            c1886960z5v.LIZJ = jSONObject;
        }
        this.LIZ.put(str, c1886960z5v);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
    public final void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map) throws JSONException, NumberFormatException {
        JSONObject jSONObject;
        long j;
        long j2;
        long j3;
        Map<String, String> map2 = map;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1886960z5v c1886960z5v = this.LIZ.get(str);
        if (c1886960z5v == null || (jSONObject = c1886960z5v.LIZJ) == null) {
            return;
        }
        Map<String, String> map3 = map2;
        if (map2 == null) {
            HashMap map4 = new HashMap();
            map4.put("image_size", GeckoXAdapter.INVALID_BUCKET_ID);
            map4.put("queue_time", GeckoXAdapter.INVALID_BUCKET_ID);
            map4.put("fetch_time", GeckoXAdapter.INVALID_BUCKET_ID);
            map3 = map4;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image_monitor_data");
        if ("NetworkFetchProducer".equals(str2)) {
            try {
                jSONObject.put("fail_phase", "download");
                jSONObject.put("download_duration", -1);
                String str3 = map3.get("content_length");
                String str4 = map3.get("image_size");
                String str5 = map3.get("queue_time");
                if (!TextUtils.isEmpty(str3)) {
                    j = Long.parseLong(str3);
                } else {
                    j = -1;
                }
                if (!TextUtils.isEmpty(str4)) {
                    j2 = Long.parseLong(str4);
                } else {
                    j2 = -1;
                }
                if (!TextUtils.isEmpty(str5)) {
                    j3 = Long.parseLong(str5);
                } else {
                    j3 = -1;
                }
                jSONObject.put("file_size", j2);
                jSONObject.put("content_length", j);
                jSONObject.put("queue_duration", j3);
            } catch (NumberFormatException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (JSONException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } else if ("DecodeProducer".equals(str2)) {
            try {
                jSONObject.put("fail_phase", "decode");
                jSONObject.put("download_duration", Long.parseLong(map3.get("fetch_time")));
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put("decode_queue_duration", Long.parseLong(map3.get("queueTime")));
                }
                jSONObject.put("heic_sys_first", map3.get("heic_sys_first"));
                jSONObject.put("heic_custom_decoder", map3.get("heic_custom_decoder"));
            } catch (NumberFormatException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            } catch (JSONException e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
        }
        HashMap map5 = (HashMap) c1886960z5v.LIZIZ;
        if (map5.isEmpty()) {
            return;
        }
        Long l = (Long) map5.remove(O.C(str, str2));
        if (FrescoMonitor.LJII) {
            String string = th.toString();
            String str6 = String.format(null, "time %d: onProducerFinishWithFailure: {requestId: %s, stage: %s, elapsedTime: %d ms, extraMap: %s, throwable: %s}", Long.valueOf(jCurrentTimeMillis), str, str2, Long.valueOf(LIZIZ(jCurrentTimeMillis, l)), map3, string);
            if (LJ(string)) {
                ALogService.LIZ("Fresco", str6);
            } else {
                ALogService.LIZIZ("Fresco", str6, th);
            }
            FLog.e("Fresco", str6, th);
        }
        if (jSONObjectOptJSONObject != null) {
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str2);
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.put("producer_start", l.longValue() - Long.valueOf(c1886960z5v.LIZ).longValue());
                    jSONObjectOptJSONObject2.put("producer_end", jCurrentTimeMillis - c1886960z5v.LIZ);
                }
            } catch (JSONException e5) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
        }
    }

    public static boolean LIZLLL(ImageRequest imageRequest, String str, Object obj, JSONObject jSONObject, boolean z, boolean z2, boolean z3) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject2.put(next, jSONObject.opt(next));
            } catch (JSONException unused) {
            }
        }
        List<IMonitorHookV2> list = FrescoMonitor.LJ;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Pair<Boolean, Map<String, Object>> pairOnMonitorCompleted = ((IMonitorHookV2) it.next()).onMonitorCompleted(imageRequest, obj, str, jSONObject2, z, z3);
                if (pairOnMonitorCompleted != null) {
                    if (!z2) {
                        z2 = ((Boolean) pairOnMonitorCompleted.first).booleanValue();
                    }
                    Map map = (Map) pairOnMonitorCompleted.second;
                    if (map != null) {
                        try {
                            for (String str2 : map.keySet()) {
                                jSONObject.put(str2, map.get(str2));
                            }
                        } catch (JSONException unused2) {
                        }
                    }
                }
            }
        }
        return z2;
    }
}
