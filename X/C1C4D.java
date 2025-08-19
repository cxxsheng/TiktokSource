package X;

import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpNetCallback;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.IBdpNetCall;
import com.bytedance.bdp.appbase.network.client.BdpOkClient;
import com.bytedance.bdp.appbase.network.dns.BdpDnsManager;
import com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener;
import com.bytedance.bdp.bdpbase.core.BdpNetOptAb;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.RealResponseBody;
import okio.BufferedSink;
import okio.GzipSource;
import okio.Okio;

/* renamed from: X.1C4D, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C4D implements IBdpNetCall {
    public final BdpNetRequest LIZ;
    public final BdpNetworkMetric LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public BdpNetResponse LJ;
    public final Call LJFF;
    public volatile boolean LJI;

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final BdpNetRequest getRequest() {
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final void cancel() {
        BdpLogger.i("BdpOkCallWrapper", "cancel");
        this.LIZLLL = true;
        this.LJFF.cancel();
    }

    public final void LIZ() {
        if (this.LIZ.getReportMonitor() && this.LJ != null && !this.LJI) {
            this.LJI = true;
            BdpLogger.i("BdpOkCallWrapper", "bdpNetMonitor");
            BdpNetworkEventHelper bdpNetworkEventHelper = BdpNetworkEventHelper.INSTANCE;
            BdpNetRequest bdpNetRequest = this.LIZ;
            BdpNetResponse bdpNetResponse = this.LJ;
            Intrinsics.checkNotNull(bdpNetResponse);
            bdpNetworkEventHelper.mpNetMonitor(bdpNetRequest, bdpNetResponse, this.LIZLLL);
        }
    }

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final BdpNetResponse execute() {
        if (this.LIZJ) {
            return BdpRequestHelper.INSTANCE.buildNativeErrorResponse(this.LIZ.getUrl(), -201, "call has requested", this.LIZ.getRequestLibType());
        }
        this.LIZJ = true;
        try {
            Response okhttpResponse = this.LJFF.execute();
            Intrinsics.checkNotNullExpressionValue(okhttpResponse, "okhttpResponse");
            return LIZIZ(okhttpResponse);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.n.wr.bdp59", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZJ(th);
        }
    }

    public final BdpNetResponse LIZJ(Throwable th) {
        int iBuildNativeErrorCode = BdpRequestHelper.INSTANCE.buildNativeErrorCode(th);
        String message = th.getMessage();
        if (message == null) {
            message = "unknown";
        }
        String string = this.LJFF.request().url().toString();
        Intrinsics.checkNotNullExpressionValue(string, "mOkCall.request().url().toString()");
        BdpNetResponse bdpNetResponse = new BdpNetResponse(iBuildNativeErrorCode, message, string, BdpNetHeaders.Companion.getEmpty(), null, th, this.LIZ.getRequestLibType(), this.LIZIZ, this.LIZ.getExtraInfo());
        this.LJ = bdpNetResponse;
        LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request: ");
        sb.append(this.LIZ);
        sb.append(", response: ");
        sb.append(bdpNetResponse);
        sb.append(", errorStack: ");
        sb.append(Log.getStackTraceString(th));
        BdpLogger.splitE("BdpOkCallWrapper", StringBuilderCache.release(sb));
        return bdpNetResponse;
    }

    @Override // com.bytedance.bdp.appbase.network.IBdpNetCall
    public final void enqueue(final BdpNetCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZJ) {
            callback.onResponse(BdpRequestHelper.INSTANCE.buildNativeErrorResponse(this.LIZ.getUrl(), -201, "call has requested", this.LIZ.getRequestLibType()));
            return;
        }
        this.LIZJ = true;
        try {
            this.LJFF.enqueue(new Callback() { // from class: X.1C4F
                @Override // okhttp3.Callback
                public final void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    callback.onResponse(this.LIZJ(e));
                }

                @Override // okhttp3.Callback
                public final void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    callback.onResponse(this.LIZIZ(response));
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.n.wr.bdp59", "enq", "java/lang/Throwable", ProfileManager.VERSION);
            callback.onResponse(LIZJ(th));
        }
    }

    public final BdpNetResponse LIZIZ(Response response) {
        BdpResponseBody bdpResponseBody;
        BdpNetHeaders bdpNetHeadersBuild;
        ResponseBody responseBodyBody;
        if (response != null && (responseBodyBody = response.body()) != null) {
            String strValueOf = String.valueOf(responseBodyBody.contentType());
            long jContentLength = responseBodyBody.contentLength();
            InputStream inputStreamByteStream = responseBodyBody.byteStream();
            Intrinsics.checkNotNullExpressionValue(inputStreamByteStream, "it.byteStream()");
            bdpResponseBody = new BdpResponseBody(strValueOf, jContentLength, inputStreamByteStream);
        } else {
            bdpResponseBody = null;
        }
        boolean z = C481430Ina.LIZ;
        Headers headers = response.headers();
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        if (headers == null) {
            bdpNetHeadersBuild = builder.build();
        } else {
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                String name = headers.name(i);
                String value = headers.value(i);
                Intrinsics.checkNotNullExpressionValue(name, "name");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                builder.addHeader(name, value);
            }
            bdpNetHeadersBuild = builder.build();
        }
        int iCode = response.code();
        String strMessage = response.message();
        Intrinsics.checkNotNullExpressionValue(strMessage, "okhttpResponse.message()");
        String string = response.request().url().toString();
        Intrinsics.checkNotNullExpressionValue(string, "okhttpResponse.request().url().toString()");
        BdpNetResponse bdpNetResponse = new BdpNetResponse(iCode, strMessage, string, bdpNetHeadersBuild, bdpResponseBody, null, this.LIZ.getRequestLibType(), this.LIZIZ, this.LIZ.getExtraInfo());
        this.LJ = bdpNetResponse;
        if (bdpNetResponse.isSuccessful()) {
            BdpLogger.i("BdpOkCallWrapper", "request", this.LIZ, "response", bdpNetResponse);
            return bdpNetResponse;
        }
        BdpLogger.e("BdpOkCallWrapper", "request", this.LIZ, "response", bdpNetResponse);
        return bdpNetResponse;
    }

    public C1C4D(Context mContext, BdpNetRequest mBdpRequest) {
        boolean z;
        Boolean fromWebView;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mBdpRequest, "mBdpRequest");
        this.LIZ = mBdpRequest;
        final BdpNetworkMetric bdpNetworkMetric = new BdpNetworkMetric();
        this.LIZIZ = bdpNetworkMetric;
        if (BdpNetOptAb.INSTANCE.isPreConnImgHostByOkhttp() && (fromWebView = mBdpRequest.getFromWebView()) != null && fromWebView.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        OkHttpClient.Builder builderNewBuilder = BdpOkClient.getClient(mBdpRequest.getUrl()).newBuilder();
        long connectTimeOut = mBdpRequest.getConnectTimeOut();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.connectTimeout(connectTimeOut, timeUnit);
        builderNewBuilder.readTimeout(mBdpRequest.getReadTimeOut(), timeUnit);
        builderNewBuilder.writeTimeout(mBdpRequest.getWriteTimeOut(), timeUnit);
        builderNewBuilder.addInterceptor(new Interceptor() { // from class: X.0jbv
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Request request = chain.request();
                Response responseProceed = chain.proceed(request);
                Response.Builder builderNewBuilder2 = responseProceed.newBuilder();
                builderNewBuilder2.request(request);
                if ("gzip".equalsIgnoreCase(responseProceed.header("Content-Encoding")) && HttpHeaders.hasBody(responseProceed)) {
                    GzipSource gzipSource = new GzipSource(responseProceed.body().source());
                    Headers.Builder builderNewBuilder3 = responseProceed.headers().newBuilder();
                    builderNewBuilder3.removeAll("Content-Encoding");
                    builderNewBuilder3.removeAll("Content-Length");
                    builderNewBuilder2.headers(builderNewBuilder3.build());
                    builderNewBuilder2.body(new RealResponseBody(responseProceed.header("Content-Type"), -1L, Okio.buffer(gzipSource)));
                }
                return builderNewBuilder2.build();
            }
        });
        if (mBdpRequest.getEnableHttp2()) {
            builderNewBuilder.protocols(CollectionsKt__CollectionsKt.arrayListOf(Protocol.HTTP_1_1, Protocol.HTTP_2));
        } else {
            builderNewBuilder.protocols(CollectionsKt__CollectionsKt.arrayListOf(Protocol.HTTP_1_1));
        }
        if (mBdpRequest.getHttpDns()) {
            builderNewBuilder.dns(BdpDnsManager.INSTANCE);
        }
        if (z) {
            builderNewBuilder.cache(BdpOkClient.INSTANCE.getWebViewCacheConfig());
        } else {
            String cacheAppId = mBdpRequest.getCacheAppId();
            if (cacheAppId != null && cacheAppId.length() > 0) {
                builderNewBuilder.cache(new Cache(BdpRequestHelper.INSTANCE.getHttpCacheDir(mContext, cacheAppId), 10485760L));
            }
        }
        builderNewBuilder.eventListener(new BdpOkMetricListener(bdpNetworkMetric) { // from class: X.1C4G
            @Override // com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener, okhttp3.EventListener
            public final void callEnd(Call call) {
                super.callEnd(call);
                this.LIZ.LIZ();
            }

            @Override // com.bytedance.bdp.appbase.network.wrapper.BdpOkMetricListener, okhttp3.EventListener
            public final void callFailed(Call call, IOException iOException) {
                super.callFailed(call, iOException);
                this.LIZ.LIZ();
            }
        });
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
        boolean z2 = C481430Ina.LIZ;
        String method = mBdpRequest.getMethod();
        final BdpRequestBody requestBody = mBdpRequest.getRequestBody();
        Intrinsics.checkNotNullParameter(method, "method");
        RequestBody requestBodyCreate = null;
        if (HttpMethod.permitsRequestBody(method)) {
            if (requestBody == null) {
                if (HttpMethod.requiresRequestBody(method)) {
                    requestBodyCreate = RequestBody.create((MediaType) null, new byte[0]);
                }
            } else {
                requestBodyCreate = new RequestBody(requestBody) { // from class: X.12kX
                    public final BdpRequestBody LIZ;

                    @Override // okhttp3.RequestBody
                    public final long contentLength() {
                        return this.LIZ.length();
                    }

                    @Override // okhttp3.RequestBody
                    public final MediaType contentType() {
                        return MediaType.parse(this.LIZ.contentType());
                    }

                    {
                        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
                        this.LIZ = requestBody;
                    }

                    @Override // okhttp3.RequestBody
                    public final void writeTo(BufferedSink sink) {
                        Intrinsics.checkNotNullParameter(sink, "sink");
                        this.LIZ.writeTo(sink.outputStream());
                    }
                };
            }
        }
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder(mBdpRequest.getHeaders());
        if (mBdpRequest.getAddBdpCommonParams()) {
            for (Map.Entry<String, String> entry : BdpRequestHelper.INSTANCE.getBdpCommonParams(mBdpRequest.getAppInfo()).entrySet()) {
                builder.replaceHeader(entry.getKey(), entry.getValue());
            }
        }
        Request.Builder builder2 = new Request.Builder();
        builder2.url(this.LIZ.getUrl());
        boolean z3 = C481430Ina.LIZ;
        BdpNetHeaders bdpHeaders = builder.build();
        Intrinsics.checkNotNullParameter(bdpHeaders, "bdpHeaders");
        Headers.Builder builder3 = new Headers.Builder();
        for (BdpNetHeaders.Header header : bdpHeaders.getHeaderList()) {
            if (C481430Ina.LIZ) {
                builder3.addUnsafeNonAscii(header.getName(), header.getValue());
            } else {
                builder3.add(header.getName(), header.getValue());
            }
        }
        Headers headersBuild = builder3.build();
        Intrinsics.checkNotNullExpressionValue(headersBuild, "builder.build()");
        builder2.headers(headersBuild);
        builder2.method(this.LIZ.getMethod(), requestBodyCreate);
        String cacheAppId2 = this.LIZ.getCacheAppId();
        if (cacheAppId2 != null && cacheAppId2.length() > 0) {
            builder2.cacheControl(new CacheControl.Builder().build());
        }
        Call callNewCall = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newCall(builder2.build());
        Intrinsics.checkNotNullExpressionValue(callNewCall, "newClient.newCall(okRequestBuilder.build())");
        this.LJFF = callNewCall;
    }
}
