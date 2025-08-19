package X;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.HandshakeType;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.LoadState;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.Status;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.ttnet.TTNetExceptionStorage;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.http.HttpMethod;
import okhttp3.ttnet.TTNetUtils;
import okio.BufferedSink;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177971A5o extends AbstractC2177981A5p implements WeakHandler.IHandler {
    public OkHttpClient g;
    public Request h;
    public Response i;
    public Call j;
    public volatile C1A66 k;

    @Override // X.InterfaceC2178011A5s
    public final InputStream LJ() {
        return null;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public final boolean setThrottleNetSpeed(long j) {
        return false;
    }

    @Override // X.AbstractC2177981A5p
    public final boolean LJIIIZ() {
        return this.c;
    }

    @Override // X.AbstractC2177981A5p
    public final Context LJIILLIIL() {
        return SsOkHttp3Client.LJIIIZ;
    }

    @Override // X.AbstractC2177981A5p
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC2178011A5s
    public final int LIZIZ() {
        Response response = this.i;
        if (response != null) {
            return response.code();
        }
        return 0;
    }

    @Override // X.InterfaceC2178011A5s
    public final String LIZJ() {
        Response response = this.i;
        if (response != null) {
            return response.message();
        }
        return null;
    }

    @Override // X.InterfaceC2178011A5s
    public final boolean LIZLLL() {
        return "gzip".equalsIgnoreCase(this.i.header("Content-Encoding"));
    }

    @Override // X.InterfaceC2178011A5s
    public final Map<String, List<String>> LJFF() {
        Response response = this.i;
        if (response != null) {
            return response.headers().toMultimap();
        }
        return null;
    }

    @Override // X.InterfaceC2178011A5s
    public final void LJII() throws IOException {
        Response response = this.i;
        if (response != null && response.body() != null) {
            StreamParser.safeClose(this.i.body());
        }
        Call call = this.j;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // X.InterfaceC2178011A5s
    public final long LJIIIIZZ() {
        Response response = this.i;
        if (response != null && response.body() != null) {
            return this.i.body().contentLength();
        }
        return 0L;
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public final void cancel() {
        Call call = this.j;
        if (call != null && !call.isCanceled()) {
            this.j.cancel();
            this.d = true;
            this.k.LIZ(new IOException("Biz Canceled"));
        }
    }

    @Override // X.InterfaceC2178011A5s
    public final String contentType() {
        MediaType mediaTypeContentType;
        Response response = this.i;
        if (response == null || response.body() == null || (mediaTypeContentType = this.i.body().contentType()) == null) {
            return null;
        }
        return mediaTypeContentType.toString();
    }

    @Override // X.InterfaceC2178011A5s
    public final InputStream inputStream() {
        Response response = this.i;
        if (response != null && response.body() != null) {
            return this.i.body().byteStream();
        }
        return null;
    }

    @Override // X.InterfaceC2178011A5s
    public final boolean LIZ() {
        Response response = this.i;
        if (response == null || response.cacheResponse() == null) {
            return false;
        }
        if (this.i.networkResponse() != null && this.i.code() != 304) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2177981A5p
    public final int LJIJ(IOException iOException) {
        return TTNetUtils.convertExceptionToErrorCode(iOException);
    }

    @Override // X.InterfaceC2178011A5s
    public final String LJI(String str) {
        Response response = this.i;
        if (response != null) {
            return response.header(str);
        }
        return null;
    }

    @Override // X.AbstractC2177981A5p
    public final void LJIL(Exception exc) {
        Ok3TncBridge ok3TncBridge = SsOkHttp3Client.LJIIJJI;
        if (ok3TncBridge != null) {
            ok3TncBridge.LIZ(this.h, exc);
        }
    }

    public final void LJJIJIIJI(BaseHttpRequestInfo baseHttpRequestInfo) {
        long jConstructConnectionStart = -1;
        try {
            jConstructConnectionStart = baseHttpRequestInfo.metrics.constructConnectionStart();
            this.g = SsOkHttp3Client.LJIIJ.LIZ();
        } finally {
            baseHttpRequestInfo.metrics.constructConnectionEnd(jConstructConnectionStart);
        }
    }

    @Override // X.AbstractC2177981A5p
    public final IOException LJIIL(Exception exc) {
        if (exc instanceof TTNetExceptionStorage) {
            TTNetExceptionStorage tTNetExceptionStorage = (TTNetExceptionStorage) exc;
            String url = this.a.getUrl();
            BaseHttpRequestInfo baseHttpRequestInfo = this.b;
            tTNetExceptionStorage.setInfo(false, true, url, baseHttpRequestInfo.traceCode, baseHttpRequestInfo);
            return tTNetExceptionStorage;
        }
        TTNetExceptionStorage tTNetExceptionStorage2 = new TTNetExceptionStorage(exc.getMessage(), exc);
        String url2 = this.a.getUrl();
        BaseHttpRequestInfo baseHttpRequestInfo2 = this.b;
        tTNetExceptionStorage2.setInfo(false, true, url2, baseHttpRequestInfo2.traceCode, baseHttpRequestInfo2);
        return tTNetExceptionStorage2;
    }

    @Override // X.AbstractC2177981A5p
    public final void LJIILJJIL(RetrofitMetrics retrofitMetrics) {
        boolean z;
        if (this.j != null) {
            long jExecuteConnectionStart = retrofitMetrics.executeConnectionStart();
            try {
                this.i = this.j.execute();
                C1A66 c1a66 = this.k;
                Response response = this.i;
                c1a66.getClass();
                boolean z2 = true;
                if (response.cacheResponse() != null) {
                    z = true;
                } else {
                    z = false;
                }
                c1a66.LJJIIJ = z;
                if (response.networkResponse() == null) {
                    z2 = false;
                }
                c1a66.LJJIIJZLJL = z2;
            } finally {
                retrofitMetrics.executeConnectionEnd(jExecuteConnectionStart);
            }
        }
    }

    @Override // X.AbstractC2177981A5p
    public final void LJJ(TypedInput typedInput) {
        if (!this.a.isResponseStreaming() && (typedInput instanceof TypedByteArray)) {
            this.b.metrics.postProcessBodyStart();
            try {
                StoreRegionManager.inst().LJIIIZ(this.i, this.a.getUrl(), ((TypedByteArray) typedInput).getBytes());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.Ok3SsCall", "onResponseBodyProcessed", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.b.metrics.postProcessBodyEnd();
        }
    }

    public C2177971A5o(com.bytedance.retrofit2.client.Request request) throws JSONException {
        super(request);
        try {
            BaseHttpRequestInfo baseHttpRequestInfo = this.b;
            baseHttpRequestInfo.httpClientType = 1;
            baseHttpRequestInfo.extraInfo.put("hc", "SsOkHttp3Client");
            this.b.extraInfo.put("hcv", SsOkHttp3Client.LJII);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.Ok3SsCall", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.b.fallbackReason = SsOkHttp3Client.LIZIZ;
        this.b.fallbackMessage = SsOkHttp3Client.LIZJ;
        BaseHttpRequestInfo baseHttpRequestInfo2 = this.b;
        RetrofitMetrics retrofitMetrics = baseHttpRequestInfo2.metrics;
        retrofitMetrics.fallbackReason = baseHttpRequestInfo2.fallbackReason;
        retrofitMetrics.fallbackMessage = baseHttpRequestInfo2.fallbackMessage;
        C1A3U.LJ().getClass();
        QmiHandler.setName2(new WeakHandler(C1A3U.u.getLooper(), this), "Ok3SsCall_<init>_mHandler");
        String url = this.a.getUrl();
        this.k = new C1A66(this.b, SsOkHttp3Client.LJIIIZ);
        C1A66 c1a66 = this.k;
        String method = this.a.getMethod();
        c1a66.LJJJ = url;
        c1a66.LJJIJLIJ = method;
    }

    @Override // X.AbstractC2177981A5p
    public final void LJIJJLI(BaseHttpRequestInfo baseHttpRequestInfo, InterfaceC2178011A5s interfaceC2178011A5s) {
        super.LJIJJLI(baseHttpRequestInfo, interfaceC2178011A5s);
        Ok3TncBridge ok3TncBridge = SsOkHttp3Client.LJIIJJI;
        if (ok3TncBridge != null) {
            ok3TncBridge.LIZIZ(this.h, this.i);
        }
    }

    public final String LJJIJIIJIL(String str, String str2, List<Header> list) throws Exception {
        String strRelease;
        if (!((ArrayList) C1894690zIO.LJI().LIZLLL).isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1894700zIP c1894700zIPLIZ = C1894690zIO.LJI().LIZ(new C1894720zIR(str, str2, list));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (c1894700zIPLIZ != null) {
                this.k.LJIIJ(false, jCurrentTimeMillis2 - jCurrentTimeMillis, c1894700zIPLIZ.LIZJ, this.a.getMethod(), c1894700zIPLIZ.LIZ);
                if (!str.equals(c1894700zIPLIZ.LIZ)) {
                    if (c1894700zIPLIZ.LIZ.isEmpty() && !((ArrayList) c1894700zIPLIZ.LIZIZ).isEmpty()) {
                        this.k.LJJIL = c1894700zIPLIZ.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ERR_TTNET_TRAFFIC_CONTROL_DROP");
                        if (c1894700zIPLIZ.LIZLLL == -555) {
                            strRelease = "";
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("_");
                            sb2.append(-c1894700zIPLIZ.LIZLLL);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        sb.append(strRelease);
                        sb.append(", ");
                        sb.append(c1894700zIPLIZ.LIZLLL);
                        throw new Exception(StringBuilderCache.release(sb));
                    }
                    if (UrlUtils.isValidUrl(c1894700zIPLIZ.LIZ)) {
                        return c1894700zIPLIZ.LIZ;
                    }
                    return str;
                }
                return str;
            }
            return str;
        }
        Logger.debug();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        String strLJFF = C1894690zIO.LJI().LJFF(str);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (!str.equals(strLJFF) && UrlUtils.isValidUrl(strLJFF)) {
            this.k.LJIIJ(true, jCurrentTimeMillis4 - jCurrentTimeMillis3, null, this.a.getMethod(), strLJFF);
            return strLJFF;
        }
        return str;
    }

    public final void LJJIJ(com.bytedance.retrofit2.client.Request request, BaseHttpRequestInfo baseHttpRequestInfo, Map<String, String> map) {
        final EventListener eventListenerCreate;
        String strMd5Stub;
        long jConfigureConnectionStart = baseHttpRequestInfo.metrics.configureConnectionStart();
        try {
            OkHttpClient.Builder builderNewBuilder = this.g.newBuilder();
            T t2 = baseHttpRequestInfo.reqContext;
            if (t2 != 0) {
                builderNewBuilder.followRedirects(t2.followRedirectInternal);
            }
            long connectTimeout = NetworkParams.getConnectTimeout();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builderNewBuilder.connectTimeout(connectTimeout, timeUnit);
            builderNewBuilder.readTimeout(NetworkParams.getIoTimeout(), timeUnit);
            builderNewBuilder.writeTimeout(NetworkParams.getIoTimeout(), timeUnit);
            builderNewBuilder.proxy(SsOkHttp3Client.LIZLLL);
            builderNewBuilder.enableBoe(C442610HHc.LIZJ);
            T t3 = baseHttpRequestInfo.reqContext;
            if (t3 != 0) {
                long j = t3.timeout_connect;
                if (j > 0) {
                    builderNewBuilder.connectTimeout(j, timeUnit);
                }
                long j2 = t3.timeout_write;
                if (j2 > 0) {
                    builderNewBuilder.writeTimeout(j2, timeUnit);
                }
                long j3 = t3.timeout_read;
                if (j3 > 0) {
                    builderNewBuilder.readTimeout(j3, timeUnit);
                }
                if (t3.byPassProxy) {
                    builderNewBuilder.proxy(Proxy.NO_PROXY);
                }
                InterfaceC19885612kV interfaceC19885612kV = t3.okHttpRequestClientBuilderHook;
                if (interfaceC19885612kV != null) {
                    interfaceC19885612kV.LIZ(builderNewBuilder);
                }
                this.k.LJJJJJL = t3;
            }
            String url = request.getUrl();
            String strLIZ = null;
            if (this.g.eventListenerFactory() != null) {
                OkHttpClient okHttpClient = this.g;
                Request.Builder builder = new Request.Builder();
                builder.originUrl(url);
                builder.url(url);
                eventListenerCreate = this.g.eventListenerFactory().create(okHttpClient.newCall(builder.build()));
            } else {
                eventListenerCreate = null;
            }
            final C1A66 c1a66 = this.k;
            builderNewBuilder.eventListener(new EventListener(eventListenerCreate, c1a66) { // from class: X.1A67
                public final C1A66 LIZ;
                public final EventListener LIZIZ;

                @Override // okhttp3.EventListener
                public final void callStart(Call call) {
                    super.callStart(call);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.callStart(call);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LIZ = System.currentTimeMillis();
                    c1a662.LJJIZ = Status.IO_PENDING;
                }

                @Override // okhttp3.EventListener
                public final void requestBodyStart(Call call) {
                    super.requestBodyStart(call);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.requestBodyStart(call);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJIIIIZZ = System.currentTimeMillis();
                }

                @Override // okhttp3.EventListener
                public final void requestHeadersStart(Call call) {
                    super.requestHeadersStart(call);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.requestHeadersStart(call);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJJIJL = LoadState.SENDING_REQUEST;
                    c1a662.LJI = System.currentTimeMillis();
                }

                @Override // okhttp3.EventListener
                public final void responseBodyStart(Call call) {
                    super.responseBodyStart(call);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.responseBodyStart(call);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJJIJL = LoadState.READING_RESPONSE;
                    c1a662.LJIIL = System.currentTimeMillis();
                }

                @Override // okhttp3.EventListener
                public final void responseHeadersStart(Call call) {
                    super.responseHeadersStart(call);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.responseHeadersStart(call);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJIIJ = System.currentTimeMillis();
                }

                @Override // okhttp3.EventListener
                public final void secureConnectStart(Call call) {
                    super.secureConnectStart(call);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.secureConnectStart(call);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJ = System.currentTimeMillis();
                    c1a662.LJJIJL = LoadState.SSL_HANDSHAKE;
                }

                @Override // okhttp3.EventListener
                public final void callEnd(Call call) {
                    super.callEnd(call);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.callEnd(call);
                    }
                    C1A66 c1a662 = this.LIZ;
                    if (c1a662.LJIILJJIL.compareAndSet(-1L, System.currentTimeMillis())) {
                        c1a662.LJJIJL = LoadState.IDLE;
                        c1a662.LJJIZ = Status.SUCCESS;
                        c1a662.LJIIIZ();
                    }
                }

                {
                    this.LIZIZ = eventListenerCreate;
                    this.LIZ = c1a66;
                }

                @Override // okhttp3.EventListener
                public final void callFailed(Call call, IOException iOException) {
                    super.callFailed(call, iOException);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.callFailed(call, iOException);
                    }
                    this.LIZ.LIZ(iOException);
                }

                @Override // okhttp3.EventListener
                public final void connectionReleased(Call call, Connection connection) {
                    super.connectionReleased(call, connection);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.connectionReleased(call, connection);
                    }
                }

                @Override // okhttp3.EventListener
                public final void callInSecureRedirect(Call call, JSONObject jSONObject) {
                    super.callInSecureRedirect(call, jSONObject);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.callInSecureRedirect(call, jSONObject);
                    }
                    C1A3Y c1a3y = SsOkHttp3Client.LJIIIIZZ;
                    if (c1a3y != null) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        ICronetAppProvider iCronetAppProvider = ((C1A5N) c1a3y).LIZ;
                        if (iCronetAppProvider != null) {
                            iCronetAppProvider.sendAppMonitorEvent(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "ttnet_insec_rect");
                        }
                    }
                }

                @Override // okhttp3.EventListener
                public final void dnsStart(Call call, String str) {
                    super.dnsStart(call, str);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.dnsStart(call, str);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LIZIZ = System.currentTimeMillis();
                    c1a662.LJJIJL = LoadState.RESOLVING_HOST;
                }

                @Override // okhttp3.EventListener
                public final void requestBodyEnd(Call call, long j4) {
                    super.requestBodyEnd(call, j4);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.requestBodyEnd(call, j4);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJIIIZ = System.currentTimeMillis();
                    c1a662.LJIL = j4;
                }

                @Override // okhttp3.EventListener
                public final void responseBodyEnd(Call call, long j4) {
                    super.responseBodyEnd(call, j4);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.responseBodyEnd(call, j4);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJIILIIL = System.currentTimeMillis();
                    c1a662.LJJIFFI = j4;
                }

                @Override // okhttp3.EventListener
                public final void secureConnectEnd(Call call, Handshake handshake) {
                    super.secureConnectEnd(call, handshake);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.secureConnectEnd(call, handshake);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJFF = System.currentTimeMillis();
                }

                @Override // okhttp3.EventListener
                public final void requestHeadersEnd(Call call, Request request2) {
                    super.requestHeadersEnd(call, request2);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.requestHeadersEnd(call, request2);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJII = System.currentTimeMillis();
                    if (request2 != null && c1a662.LJIILJJIL.get() == -1) {
                        c1a662.LJJ = request2.headers();
                        if (request2.url() != null) {
                            c1a662.LJJIII = request2.url().scheme();
                        }
                    }
                    c1a662.LJJIJL = LoadState.WAITING_FOR_RESPONSE;
                }

                @Override // okhttp3.EventListener
                public final void connectionAcquired(Call call, Connection connection) {
                    super.connectionAcquired(call, connection);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.connectionAcquired(call, connection);
                    }
                    C1A66 c1a662 = this.LIZ;
                    if (connection != null) {
                        if (c1a662.LJIILJJIL.get() == -1) {
                            if (connection.socket() != null && connection.socket().getInetAddress() != null && C1A66.LIZJ(connection.socket().getInetAddress()) != null) {
                                c1a662.LJJIIZ = C1A66.LIZJ(connection.socket().getInetAddress());
                            }
                            c1a662.LJJIIZI = connection.socket();
                        }
                    } else {
                        c1a662.getClass();
                    }
                    c1a662.LJIILL = System.currentTimeMillis();
                }

                @Override // okhttp3.EventListener
                public final void responseHeadersEnd(Call call, Response response) {
                    super.responseHeadersEnd(call, response);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.responseHeadersEnd(call, response);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LJIIJJI = System.currentTimeMillis();
                    if (c1a662.LJFF != -1) {
                        c1a662.LJIJI = HandshakeType.HANDSHAKE_FULL;
                    } else {
                        c1a662.LJIJI = HandshakeType.HANDSHAKE_RESUME;
                    }
                    if (response != null && c1a662.LJIILJJIL.get() == -1) {
                        c1a662.LJJI = response.code();
                        c1a662.LJJII = response.protocol();
                        if (response.handshake() != null) {
                            c1a662.LJIJJ = response.handshake().tlsVersion();
                            c1a662.LJIJJLI = response.handshake().cipherSuite();
                        }
                        if (response.isRedirect()) {
                            c1a662.LJJIJIIJIL++;
                            C1A6B c1a6b = new C1A6B();
                            c1a6b.LIZ = response.code();
                            c1a6b.LIZIZ = response.request().method();
                            String strHeader = response.header("location");
                            if (!TextUtils.isEmpty(strHeader)) {
                                try {
                                    HttpUrl httpUrlResolve = response.request().url().resolve(strHeader);
                                    if (httpUrlResolve != null && !TextUtils.isEmpty(httpUrlResolve.host())) {
                                        c1a6b.LIZJ = httpUrlResolve.toString();
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.OkHttp3RequestLog", "responseHeadersEnd", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (TextUtils.isEmpty(c1a6b.LIZJ)) {
                                    c1a6b.LIZJ = strHeader;
                                }
                            }
                            ((ArrayList) c1a662.LJJIJIL).add(c1a6b);
                        }
                        if (response.isSuccessful()) {
                            String strHeader2 = response.header("content-type");
                            if (!TextUtils.isEmpty(strHeader2)) {
                                c1a662.LJJIJIIJI = strHeader2;
                            }
                        }
                        c1a662.LJJIJ = response.headers();
                    }
                }

                @Override // okhttp3.EventListener
                public final void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
                    super.connectStart(call, inetSocketAddress, proxy);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.connectStart(call, inetSocketAddress, proxy);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LIZLLL = System.currentTimeMillis();
                    c1a662.LJJIJL = LoadState.CONNECTING;
                }

                @Override // okhttp3.EventListener
                public final void dnsEnd(Call call, String str, List<InetAddress> list) {
                    super.dnsEnd(call, str, list);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.dnsEnd(call, str, list);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LIZJ = System.currentTimeMillis();
                }

                @Override // okhttp3.EventListener
                public final void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
                    super.connectEnd(call, inetSocketAddress, proxy, protocol);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.connectEnd(call, inetSocketAddress, proxy, protocol);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    System.currentTimeMillis();
                    if (proxy != null) {
                        c1a662.LJIJ = proxy.type();
                    }
                }

                @Override // okhttp3.EventListener
                public final void dnsEnd(Call call, String str, List<InetAddress> list, String str2) {
                    super.dnsEnd(call, str, list, str2);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.dnsEnd(call, str, list);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    c1a662.LIZJ = System.currentTimeMillis();
                    c1a662.LJJJJJ = str2;
                }

                @Override // okhttp3.EventListener
                public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
                    super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
                    }
                }

                @Override // okhttp3.EventListener
                public final void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException, String str) {
                    super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException, str);
                    EventListener eventListener = this.LIZIZ;
                    if (eventListener != null) {
                        eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
                    }
                    C1A66 c1a662 = this.LIZ;
                    c1a662.getClass();
                    System.currentTimeMillis();
                    if (inetSocketAddress != null && c1a662.LJIILJJIL.get() == -1) {
                        ((ArrayList) c1a662.LJIIZILJ).add(new Pair(inetSocketAddress, Integer.valueOf(C1A66.LJI(iOException))));
                    }
                    if (TextUtils.isEmpty(c1a662.LJJJJJ) && !TextUtils.isEmpty(str)) {
                        c1a662.LJJJJJ = str;
                    }
                }
            });
            this.g = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
            ArrayList arrayList = new ArrayList();
            if (!request.isBypassDispatch()) {
                try {
                    url = LJJIJIIJIL(url, request.getMethod(), arrayList);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.Ok3SsCall", "configureOkRequest", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            long jUptimeMillis = SystemClock.uptimeMillis();
            C2177911A5i c2177911A5i = new C2177911A5i();
            if (C2177871A5e.LIZ == null) {
                synchronized (C2177871A5e.class) {
                    if (C2177871A5e.LIZ == null) {
                        C2177871A5e.LIZ = new C2177871A5e();
                    }
                }
            }
            C2177871A5e.LIZ.getClass();
            String strLIZ2 = C2177871A5e.LIZ(url, request, c2177911A5i, arrayList2);
            c2177911A5i.LJ = SystemClock.uptimeMillis() - jUptimeMillis;
            this.k.LJJJJIZL = c2177911A5i;
            boolean zIsEmpty = arrayList2.isEmpty();
            List<Header> headers = arrayList2;
            if (zIsEmpty) {
                headers = request.getHeaders();
            }
            String strLIZJ = C442610HHc.LIZJ(SsOkHttp3Client.LJIIIZ, strLIZ2, headers);
            Request.Builder builder2 = new Request.Builder();
            builder2.originUrl(strLIZJ);
            builder2.url(strLIZJ);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                builder2.addHeader(header.getName(), header.getValue());
            }
            if (Logger.debug()) {
                builder2.addHeader("fallback-reason", SsOkHttp3Client.LIZIZ(request));
            }
            if (!HttpMethod.permitsRequestBody(request.getMethod())) {
                builder2.method(request.getMethod(), null);
            } else {
                String method = request.getMethod();
                final TypedOutput body = request.getBody();
                RequestBody requestBody = request.getRequestBody();
                if (requestBody == null) {
                    if (body != null) {
                        final MediaType mediaType = MediaType.parse(body.mimeType());
                        requestBody = new RequestBody() { // from class: X.0jKd
                            @Override // okhttp3.RequestBody
                            public final MediaType contentType() {
                                return mediaType;
                            }

                            @Override // okhttp3.RequestBody
                            public final long contentLength() {
                                return body.length();
                            }

                            @Override // okhttp3.RequestBody
                            public final void writeTo(BufferedSink bufferedSink) {
                                body.writeTo(bufferedSink.outputStream());
                            }
                        };
                    } else {
                        requestBody = RequestBody.create((MediaType) null, "body=null");
                    }
                }
                builder2.method(method, requestBody);
            }
            if (request.getBody() != null && !request.isPureRequest() && (strMd5Stub = request.getBody().md5Stub()) != null) {
                builder2.addHeader("X-SS-STUB", strMd5Stub);
            }
            builder2.addHeader("Accept-Encoding", "gzip");
            for (Header header2 : headers) {
                if (!StringUtils.isEmpty(header2.getName()) && !StringUtils.isEmpty(header2.getValue())) {
                    if ("User-Agent".equals(header2.getName())) {
                        strLIZ = header2.getValue();
                    }
                    builder2.header(header2.getName(), header2.getValue());
                }
            }
            if (StringUtils.isEmpty(strLIZ)) {
                strLIZ = NetworkParams.getUserAgent();
                if (!StringUtils.isEmpty(strLIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append(" ");
                    sb.append(SsOkHttp3Client.LJII);
                    strLIZ = StringBuilderCache.release(sb);
                    builder2.header("User-Agent", strLIZ);
                }
            }
            if (StringUtils.isEmpty(strLIZ)) {
                strLIZ = SsOkHttp3Client.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    builder2.header("User-Agent", strLIZ);
                }
            }
            try {
                baseHttpRequestInfo.extraInfo.put("ua", strLIZ);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.Ok3SsCall", "configureOkRequest", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                        builder2.addHeader(key, value);
                    }
                }
            }
            Request requestBuild = builder2.build();
            this.h = requestBuild;
            this.j = this.g.newCall(requestBuild);
            try {
                baseHttpRequestInfo.url = new URL(strLIZJ);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.ht.ok3.im.Ok3SsCall", "configureOkRequest", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            RetrofitMetrics retrofitMetrics = baseHttpRequestInfo.metrics;
            retrofitMetrics.url = baseHttpRequestInfo.url;
            retrofitMetrics.configureConnectionEnd(jConfigureConnectionStart);
        } catch (Throwable th) {
            baseHttpRequestInfo.metrics.configureConnectionEnd(jConfigureConnectionStart);
            throw th;
        }
    }

    @Override // X.AbstractC2177981A5p
    public final void LJJI(String str, com.bytedance.retrofit2.client.Request request, BaseHttpRequestInfo baseHttpRequestInfo, Map<String, String> map) {
        try {
            try {
                baseHttpRequestInfo.metrics.prepareConnectionStart();
                LJJIJIIJI(baseHttpRequestInfo);
                LJJIJ(request, baseHttpRequestInfo, map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.Ok3SsCall", "prepareNetworkRequest", "java/lang/Exception", ProfileManager.VERSION);
                throw TTNetExceptionStorage.wrapIfNeeded(e, str, baseHttpRequestInfo.traceCode, baseHttpRequestInfo);
            }
        } finally {
            baseHttpRequestInfo.metrics.prepareConnectionEnd();
        }
    }
}
