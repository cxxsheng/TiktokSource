package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.CdnDeviceBandwidthSampler;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.ExpandCallback;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.IRequestInfo;
import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.net.FrescoTTNetFetcher;
import com.facebook.net.RetryHttpsException;
import com.facebook.net.RetryInterceptManager;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0zCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891320zCx implements ExpandCallback<TypedInput> {
    public HttpRequestInfo a;
    public long b = -1;
    public final /* synthetic */ C1891310zCw c;
    public final /* synthetic */ FrescoTTNetFetcher.FetcherInterceptor d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ RequestContext g;
    public final /* synthetic */ NetworkFetcher.Callback h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ Call j;
    public final /* synthetic */ FrescoTTNetFetcher k;

    @Override // com.bytedance.retrofit2.ExpandCallback
    public final void onAsyncPreRequest(RequestBuilder requestBuilder) {
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<TypedInput> call, Throwable th) {
        Exception exc;
        this.b = System.currentTimeMillis();
        if (this.i) {
            CdnDeviceBandwidthSampler.getInstance().stopSampling();
        }
        if (th instanceof Exception) {
            exc = (Exception) th;
        } else {
            exc = new Exception(th.getMessage(), th.getCause());
        }
        LIZ(null, exc);
    }

    public final void LIZ(SsResponse ssResponse, Exception exc) {
        Exception exc2;
        List<Header> listHeaders;
        HttpResponseException httpResponseException;
        if (exc == null) {
            return;
        }
        if (exc instanceof RetryInterceptManager.RetryWrapException) {
            RetryInterceptManager.RetryWrapException retryWrapException = (RetryInterceptManager.RetryWrapException) exc;
            exc2 = retryWrapException.e;
            this.c.LJI += retryWrapException.retryCount;
        } else {
            exc2 = exc;
        }
        boolean z = true;
        if (exc instanceof RetryHttpsException) {
            this.k.LIZJ(this.c, this.h, true);
            return;
        }
        synchronized (RetryInterceptManager.LIZJ()) {
        }
        if ((exc2 instanceof HttpResponseException) && (httpResponseException = (HttpResponseException) exc2) != null && httpResponseException.getStatusCode() == 304) {
            z = false;
        }
        if (exc2 instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) exc2;
            BaseHttpRequestInfo requestInfo = cronetIOException.getRequestInfo();
            if (requestInfo instanceof HttpRequestInfo) {
                this.a = (HttpRequestInfo) requestInfo;
            } else {
                HttpRequestInfo httpRequestInfo = new HttpRequestInfo();
                this.a = httpRequestInfo;
                httpRequestInfo.httpClientType = 0;
                httpRequestInfo.requestLog = cronetIOException.getRequestLog();
            }
        }
        if (z) {
            try {
                if (this.a == null) {
                    Call call = this.j;
                    if (call instanceof IRequestInfo) {
                        Object requestInfo2 = ((IRequestInfo) call).getRequestInfo();
                        if (requestInfo2 instanceof HttpRequestInfo) {
                            this.a = (HttpRequestInfo) requestInfo2;
                        }
                    }
                }
                if (this.a == null) {
                    Call call2 = this.j;
                    if ((call2 instanceof IMetricsCollect) && ssResponse != null) {
                        ((IMetricsCollect) call2).doCollect();
                        this.a = (HttpRequestInfo) ssResponse.raw().getExtraInfo();
                    }
                }
                HttpRequestInfo httpRequestInfo2 = this.a;
                String string = null;
                if (ssResponse != null) {
                    listHeaders = ssResponse.headers();
                } else {
                    listHeaders = null;
                }
                FrescoTTNetFetcher.LJII(httpRequestInfo2, listHeaders, this.g, exc2);
                HttpRequestInfo httpRequestInfo3 = this.a;
                if (httpRequestInfo3 != null) {
                    httpRequestInfo3.requestEnd = System.currentTimeMillis();
                    HttpRequestInfo httpRequestInfo4 = this.a;
                    if (httpRequestInfo4.completeReadResponse <= 0) {
                        httpRequestInfo4.completeReadResponse = this.b;
                    }
                    JSONObject jSONObject = httpRequestInfo4.extraInfo;
                    if (jSONObject != null) {
                        try {
                            jSONObject.put("ex", exc2.getMessage());
                        } catch (Throwable th) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }
                FrescoTTNetFetcher frescoTTNetFetcher = this.k;
                C1891310zCw c1891310zCw = this.c;
                HttpRequestInfo httpRequestInfo5 = this.a;
                frescoTTNetFetcher.getClass();
                if (c1891310zCw != null) {
                    try {
                        long j = c1891310zCw.LIZ;
                        long jCurrentTimeMillis = c1891310zCw.LIZJ - j;
                        if (jCurrentTimeMillis <= 0) {
                            jCurrentTimeMillis = System.currentTimeMillis() - c1891310zCw.LIZ;
                        }
                        if (StringUtils.isEmpty(null)) {
                            if (ssResponse == null) {
                                string = c1891310zCw.getUri().toString();
                            } else {
                                string = ssResponse.raw().getUrl();
                            }
                        }
                        Logger.debug();
                        FrescoTTNetFetcher.LJIIJ(c1891310zCw, false, jCurrentTimeMillis);
                        C1887030z62 c1887030z62 = new C1887030z62();
                        c1887030z62.LIZ = ssResponse;
                        c1887030z62.LIZIZ = string;
                        if (FrescoTTNetFetcher.LIZIZ != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("requestId", c1891310zCw.getId());
                            jSONObject2.put("retryCount", c1891310zCw.LJI);
                            jSONObject2.put("http_status", FrescoTTNetFetcher.LIZLLL(exc2));
                            FrescoTTNetFetcher.LIZIZ.LIZIZ(jCurrentTimeMillis, j, c1887030z62, httpRequestInfo5, exc2, jSONObject2);
                        }
                    } catch (Throwable th2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
            } catch (Throwable th3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
            }
        }
        try {
            if (this.h != null) {
                Call call3 = this.j;
                if (call3 != null && call3.isCanceled()) {
                    this.h.onCancellation();
                } else {
                    this.h.onFailure(exc2);
                }
            }
        } catch (Throwable th4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ec  */
    @Override // com.bytedance.retrofit2.ExpandCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAsyncResponse(final com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput> r17, final com.bytedance.retrofit2.SsResponse<com.bytedance.retrofit2.mime.TypedInput> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891320zCx.onAsyncResponse(com.bytedance.retrofit2.Call, com.bytedance.retrofit2.SsResponse):void");
    }

    public C1891320zCx(FrescoTTNetFetcher frescoTTNetFetcher, C1891310zCw c1891310zCw, FrescoTTNetFetcher.FetcherInterceptor fetcherInterceptor, String str, boolean z, C1891510zDG c1891510zDG, NetworkFetcher.Callback callback, boolean z2, Call call) {
        this.k = frescoTTNetFetcher;
        this.c = c1891310zCw;
        this.d = fetcherInterceptor;
        this.e = str;
        this.f = z;
        this.g = c1891510zDG;
        this.h = callback;
        this.i = z2;
        this.j = call;
    }
}
