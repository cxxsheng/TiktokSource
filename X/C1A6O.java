package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A6O, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A6O implements EventListener.Factory {
    public final EventListener.Factory LIZ;

    public C1A6O(EventListener.Factory factory) {
        this.LIZ = factory;
    }

    @Override // okhttp3.EventListener.Factory
    public final EventListener create(Call call) {
        final EventListener eventListenerCreate;
        EventListener.Factory factory = this.LIZ;
        if (factory != null) {
            eventListenerCreate = factory.create(call);
        } else {
            eventListenerCreate = null;
        }
        return new EventListener(eventListenerCreate) { // from class: X.1A6G
            public final EventListener LIZ;
            public String LIZJ;
            public long LJ;
            public long LJFF;
            public long LJI;
            public long LJII;
            public long LJIIIIZZ;
            public long LJIIIZ;
            public long LJIIJ;
            public long LJIIJJI;
            public JSONObject LJIIL;
            public JSONObject LJIILIIL;
            public boolean LIZLLL = true;
            public final C1A6H LIZIZ = new C1A6H();

            public static String LIZ(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(1827238539);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String hostAddress = inetAddress.getHostAddress();
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
                return hostAddress;
            }

            public final void LIZLLL() throws JSONException {
                C1A6H c1a6h;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (!this.LIZLLL || (c1a6h = this.LIZIZ) == null) {
                    return;
                }
                c1a6h.LJ.LIZIZ = System.currentTimeMillis() - this.LIZIZ.LJ.LIZ;
                try {
                    JSONObject jSONObject = new JSONObject(this.LIZIZ.toString());
                    jSONObject.put("timing_totalSendBytes", this.LIZIZ.LIZLLL.LIZIZ);
                    jSONObject.put("timing_totalReceivedBytes", this.LIZIZ.LIZLLL.LIZJ);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("request_log", jSONObject);
                    jSONObject2.put("net_consume_type", "okhttp");
                    JSONObject jSONObject3 = this.LJIIL;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
                    if (jSONObject3 == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    }
                    jSONObject2.put("requestHeader", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    JSONObject jSONObject4 = this.LJIILIIL;
                    if (jSONObject4 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                    }
                    jSONObject2.put("responseHeader", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    C1A6H c1a6h2 = this.LIZIZ;
                    C1A6N c1a6n = c1a6h2.LJ;
                    AsyncEventManager.getInstance().post(new RunnableC1285190jRK(c1a6n.LIZIZ, c1a6n.LIZ, this.LIZJ, c1a6h2.LIZJ.LIZ, c1a6h2.LIZLLL.LIZ, jSONObject2));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.okhttp3.OkHttpEventListener", "rec", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            {
                this.LIZ = eventListenerCreate;
            }

            @Override // okhttp3.EventListener
            public final void callEnd(Call call2) throws JSONException {
                super.callEnd(call2);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.callEnd(call2);
                }
                LIZLLL();
            }

            @Override // okhttp3.EventListener
            public final void requestBodyStart(Call call2) {
                super.requestBodyStart(call2);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.requestBodyStart(call2);
                }
            }

            @Override // okhttp3.EventListener
            public final void callStart(Call call2) {
                super.callStart(call2);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.callStart(call2);
                }
                if (this.LIZLLL) {
                    this.LIZIZ.LJ.LIZ = System.currentTimeMillis();
                }
            }

            @Override // okhttp3.EventListener
            public final void requestHeadersStart(Call call2) {
                super.requestHeadersStart(call2);
                if (this.LIZLLL) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.LJIIIIZZ = jCurrentTimeMillis;
                    this.LIZIZ.LJ.LIZJ = jCurrentTimeMillis;
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.requestHeadersStart(call2);
                }
            }

            @Override // okhttp3.EventListener
            public final void responseBodyStart(Call call2) {
                super.responseBodyStart(call2);
                if (this.LIZLLL) {
                    this.LJIIJJI = System.currentTimeMillis();
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.responseBodyStart(call2);
                }
            }

            public static JSONObject LIZJ(Headers headers) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                if (headers != null) {
                    try {
                        for (String str : headers.names()) {
                            try {
                                jSONObject.put(str, headers.get(str));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.okhttp3.OkHttpEventListener", "getHeaders", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.apm.agent.instrumentation.okhttp3.OkHttpEventListener", "getHeaders", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                return jSONObject;
            }

            @Override // okhttp3.EventListener
            public final void responseHeadersStart(Call call2) {
                long jCurrentTimeMillis;
                long j;
                super.responseHeadersStart(call2);
                if (this.LIZLLL) {
                    this.LJIIJ = System.currentTimeMillis();
                    if (this.LJIIIZ != 0) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j = this.LJIIIZ;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j = this.LJ;
                    }
                    C1A6H c1a6h = this.LIZIZ;
                    c1a6h.LJFF.LJ = (int) (jCurrentTimeMillis - j);
                    c1a6h.LJ.LIZLLL = System.currentTimeMillis();
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.responseHeadersStart(call2);
                }
            }

            @Override // okhttp3.EventListener
            public final void secureConnectStart(Call call2) {
                super.secureConnectStart(call2);
                if (this.LIZLLL) {
                    this.LIZIZ.LJFF.LIZIZ = (int) (System.currentTimeMillis() - this.LJI);
                    this.LJII = System.currentTimeMillis();
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.secureConnectStart(call2);
                }
            }

            public final void LIZIZ(Response response) throws NumberFormatException {
                int i;
                int i2;
                int i3;
                for (String str : response.headers("server-timing")) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    ((ArrayList) this.LIZIZ.LJII.LJ).add(str);
                    for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                        if (!TextUtils.isEmpty(str2) && str2.contains(";")) {
                            String[] strArrSplit = str2.split(";");
                            if (strArrSplit.length >= 2) {
                                String strReplace = strArrSplit[0].replace(" ", "");
                                boolean z = true;
                                String strReplace2 = strArrSplit[1].replace(" ", "");
                                if (!TextUtils.isEmpty(strReplace)) {
                                    strReplace.getClass();
                                    switch (strReplace) {
                                        case "origin":
                                            if (!TextUtils.isEmpty(strReplace2)) {
                                                String[] strArrSplit2 = strReplace2.split("=");
                                                if (strArrSplit2.length >= 2) {
                                                    C1A6I c1a6i = this.LIZIZ.LJFF;
                                                    if (!TextUtils.isEmpty(strArrSplit2[1])) {
                                                        i3 = Integer.parseInt(strArrSplit2[1]);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                    c1a6i.LJIIIZ = i3;
                                                    break;
                                                }
                                            }
                                            break;
                                        case "cdn-cache":
                                            if (!TextUtils.isEmpty(strReplace2)) {
                                                String[] strArrSplit3 = strReplace2.split("=");
                                                if (strArrSplit3.length >= 2) {
                                                    C1A6I c1a6i2 = this.LIZIZ.LJFF;
                                                    if (TextUtils.isEmpty(strArrSplit3[1]) || !strArrSplit3[1].equalsIgnoreCase("hit")) {
                                                        z = false;
                                                    }
                                                    c1a6i2.LJII = z;
                                                    break;
                                                }
                                            }
                                            break;
                                        case "edge":
                                            if (!TextUtils.isEmpty(strReplace2)) {
                                                String[] strArrSplit4 = strReplace2.split("=");
                                                if (strArrSplit4.length >= 2) {
                                                    C1A6I c1a6i3 = this.LIZIZ.LJFF;
                                                    if (!TextUtils.isEmpty(strArrSplit4[1])) {
                                                        i2 = Integer.parseInt(strArrSplit4[1]);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                    c1a6i3.LJIIIIZZ = i2;
                                                    break;
                                                }
                                            }
                                            break;
                                        case "inner":
                                            if (!TextUtils.isEmpty(strReplace2)) {
                                                String[] strArrSplit5 = strReplace2.split("=");
                                                if (strArrSplit5.length >= 2) {
                                                    C1A6I c1a6i4 = this.LIZIZ.LJFF;
                                                    if (!TextUtils.isEmpty(strArrSplit5[1])) {
                                                        i = Integer.parseInt(strArrSplit5[1]);
                                                    } else {
                                                        i = 0;
                                                    }
                                                    c1a6i4.LJIIJ = i;
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                    }
                }
                C1A6I c1a6i5 = this.LIZIZ.LJFF;
                int i4 = c1a6i5.LJ - c1a6i5.LJIIIIZZ;
                int i5 = c1a6i5.LJIIIZ;
                int i6 = i4 - i5;
                if (i6 > 0) {
                    c1a6i5.LJIIJJI = i6;
                }
                int i7 = i5 - c1a6i5.LJIIJ;
                if (i7 > 0) {
                    c1a6i5.LJIIIZ = i7;
                }
            }

            @Override // okhttp3.EventListener
            public final void callFailed(Call call2, IOException iOException) throws JSONException {
                super.callFailed(call2, iOException);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.callFailed(call2, iOException);
                }
                LIZLLL();
            }

            @Override // okhttp3.EventListener
            public final void connectionReleased(Call call2, Connection connection) {
                super.connectionReleased(call2, connection);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.connectionReleased(call2, connection);
                }
            }

            @Override // okhttp3.EventListener
            public final void dnsStart(Call call2, String str) {
                super.dnsStart(call2, str);
                if (this.LIZLLL) {
                    this.LJFF = System.currentTimeMillis();
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.dnsStart(call2, str);
                }
            }

            @Override // okhttp3.EventListener
            public final void secureConnectEnd(Call call2, Handshake handshake) {
                super.secureConnectEnd(call2, handshake);
                if (this.LIZLLL) {
                    this.LIZIZ.LJFF.LIZJ = (int) (System.currentTimeMillis() - this.LJII);
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.secureConnectEnd(call2, handshake);
                }
            }

            @Override // okhttp3.EventListener
            public final void connectionAcquired(Call call2, Connection connection) {
                super.connectionAcquired(call2, connection);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.connectionAcquired(call2, connection);
                }
                if (this.LIZLLL) {
                    if (this.LJFF == 0) {
                        this.LIZIZ.LIZJ.LIZLLL = true;
                    } else {
                        this.LIZIZ.LIZJ.LIZLLL = false;
                    }
                }
            }

            @Override // okhttp3.EventListener
            public final void requestBodyEnd(Call call2, long j) {
                super.requestBodyEnd(call2, j);
                if (this.LIZLLL) {
                    this.LJIIIZ = System.currentTimeMillis();
                    this.LIZIZ.LJFF.LIZLLL = (int) (System.currentTimeMillis() - this.LJIIIIZZ);
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.requestBodyEnd(call2, j);
                }
                if (this.LIZLLL) {
                    this.LIZIZ.LIZLLL.LIZIZ += j;
                }
            }

            @Override // okhttp3.EventListener
            public final void responseBodyEnd(Call call2, long j) {
                super.responseBodyEnd(call2, j);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.responseBodyEnd(call2, j);
                }
                if (this.LIZLLL) {
                    C1A6H c1a6h = this.LIZIZ;
                    c1a6h.LIZLLL.LIZJ += j;
                    c1a6h.LJFF.LJI = (int) (System.currentTimeMillis() - this.LJIIJJI);
                }
            }

            @Override // okhttp3.EventListener
            public final void requestHeadersEnd(Call call2, Request request) {
                super.requestHeadersEnd(call2, request);
                if (this.LIZLLL) {
                    this.LJ = System.currentTimeMillis();
                    this.LIZIZ.LJFF.LIZLLL = (int) (System.currentTimeMillis() - this.LJIIIIZZ);
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.requestHeadersEnd(call2, request);
                }
                request.header("User-Agent");
                if (this.LIZLLL) {
                    this.LIZIZ.LIZLLL.LIZIZ += request.headers().byteCount();
                    this.LIZJ = request.url().toString();
                    this.LJIIL = LIZJ(request.headers());
                }
            }

            @Override // okhttp3.EventListener
            public final void responseHeadersEnd(Call call2, Response response) {
                super.responseHeadersEnd(call2, response);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.responseHeadersEnd(call2, response);
                }
                if (this.LIZLLL) {
                    this.LIZIZ.LJFF.LJFF = (int) (System.currentTimeMillis() - this.LJIIJ);
                    this.LIZIZ.LIZLLL.LIZ = response.code();
                    this.LIZIZ.LIZLLL.LIZJ += response.headers().byteCount();
                    this.LIZIZ.LIZLLL.LJ = NetUtils.isNetworkAvailable(ApmContext.getContext());
                    this.LIZIZ.LJII.LIZ = response.header("x-tt-trace-id", "");
                    this.LIZIZ.LJII.LIZIZ = response.header("x-tt-trace-host", "");
                    this.LIZIZ.LJII.LIZJ = response.header("x-tt-trace-tag", "");
                    this.LIZIZ.LJII.LIZLLL = response.header("x-tt-content-encoding", "");
                    try {
                        LIZIZ(response);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.okhttp3.OkHttpEventListener", "responseHeadersEnd", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    this.LJIILIIL = LIZJ(response.headers());
                }
            }

            @Override // okhttp3.EventListener
            public final void connectStart(Call call2, InetSocketAddress inetSocketAddress, Proxy proxy) {
                super.connectStart(call2, inetSocketAddress, proxy);
                if (this.LIZLLL) {
                    this.LJI = System.currentTimeMillis();
                }
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.connectStart(call2, inetSocketAddress, proxy);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
            @Override // okhttp3.EventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void dnsEnd(okhttp3.Call r15, java.lang.String r16, java.util.List<java.net.InetAddress> r17) {
                /*
                    r14 = this;
                    r5 = r17
                    r1 = r16
                    super.dnsEnd(r15, r1, r5)
                    okhttp3.EventListener r0 = r14.LIZ
                    if (r0 == 0) goto Le
                    r0.dnsEnd(r15, r1, r5)
                Le:
                    boolean r0 = r14.LIZLLL
                    if (r0 == 0) goto La7
                    X.1A6H r0 = r14.LIZIZ
                    X.1A6I r4 = r0.LJFF
                    long r2 = java.lang.System.currentTimeMillis()
                    long r0 = r14.LJFF
                    long r2 = r2 - r0
                    int r0 = (int) r2
                    r4.LIZ = r0
                    if (r5 == 0) goto La7
                    int r0 = r5.size()
                    if (r0 <= 0) goto La7
                    java.util.Iterator r4 = r5.iterator()
                L2c:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto La7
                    java.lang.Object r9 = r4.next()
                    java.net.InetAddress r9 = (java.net.InetAddress) r9
                    X.1A6P r0 = new X.1A6P
                    r0.<init>()
                    r3 = 102400(0x19000, float:1.43493E-40)
                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9)
                    if (r1 != 0) goto La2
                    r2 = 0
                    java.lang.Object[] r10 = new java.lang.Object[r2]
                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r9, r10)
                    if (r1 != 0) goto La2
                    com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r5.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r1 = "()Ljava/lang/String;"
                    r12.<init>(r2, r1)
                    r1 = 1949553903(0x7433d4ef, float:5.6990963E31)
                    r12.setHashTokenValue(r1)
                    r1 = 1
                    r12.psm = r1
                    r6 = 102400(0x19000, float:1.43493E-40)
                    java.lang.String r7 = "java/net/InetAddress"
                    java.lang.String r8 = "getHostAddress"
                    java.lang.String r11 = "java.lang.String"
                    com.bytedance.helios.statichook.api.Result r2 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                    boolean r1 = r2.isIntercept()
                    if (r1 == 0) goto L95
                    java.lang.String r7 = "java/net/InetAddress"
                    java.lang.String r8 = "getHostAddress"
                    java.lang.Object r11 = r2.getReturnValue()
                    r13 = 0
                    r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
                    java.lang.Object r11 = r2.getReturnValue()
                    java.lang.String r11 = (java.lang.String) r11
                L89:
                    r0.LIZ = r11
                    X.1A6H r1 = r14.LIZIZ
                    java.util.List<X.1A6P> r1 = r1.LIZIZ
                    java.util.ArrayList r1 = (java.util.ArrayList) r1
                    r1.add(r0)
                    goto L2c
                L95:
                    java.lang.String r11 = r9.getHostAddress()
                    java.lang.String r7 = "java/net/InetAddress"
                    java.lang.String r8 = "getHostAddress"
                    r13 = 1
                    r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
                    goto L89
                La2:
                    java.lang.String r11 = r9.getHostAddress()
                    goto L89
                La7:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1A6G.dnsEnd(okhttp3.Call, java.lang.String, java.util.List):void");
            }

            @Override // okhttp3.EventListener
            public final void connectEnd(Call call2, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
                boolean z;
                super.connectEnd(call2, inetSocketAddress, proxy, protocol);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.connectEnd(call2, inetSocketAddress, proxy, protocol);
                }
                if (this.LIZLLL) {
                    C1A6L c1a6l = this.LIZIZ.LIZLLL;
                    if (proxy.address() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1a6l.LIZLLL = z;
                    if (inetSocketAddress != null && inetSocketAddress.getAddress() != null) {
                        C1A6M c1a6m = this.LIZIZ.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LIZ(inetSocketAddress.getAddress()));
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(inetSocketAddress.getPort());
                        c1a6m.LIZ = StringBuilderCache.release(sb);
                        this.LIZIZ.LIZJ.LIZIZ = LIZ(inetSocketAddress.getAddress());
                        C1A6M c1a6m2 = this.LIZIZ.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(inetSocketAddress.getPort());
                        sb2.append("");
                        c1a6m2.LIZJ = StringBuilderCache.release(sb2);
                    }
                }
            }

            @Override // okhttp3.EventListener
            public final void connectFailed(Call call2, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
                super.connectFailed(call2, inetSocketAddress, proxy, protocol, iOException);
                EventListener eventListener = this.LIZ;
                if (eventListener != null) {
                    eventListener.connectFailed(call2, inetSocketAddress, proxy, protocol, iOException);
                }
            }
        };
    }
}
