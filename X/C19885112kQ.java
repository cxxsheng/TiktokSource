package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.mime.ByteArrayRequestBody;
import com.bytedance.bdp.appbase.network.mime.FormUrlEncodedRequestBody;
import com.bytedance.bdp.service.plug.network.ttnet.BdpTTNetHelper;
import com.bytedance.bdp.service.plug.network.ttnet.BdpTTNetRetrofitApi;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostNetCallback;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpHostResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19885112kQ implements IBdpHostNetCall {
    public static final C19885512kU Companion = new Object() { // from class: X.12kU
    };
    public static final String TAG = "BdpTTNetRetrofitCall";
    public final BdpHostRequest mBdpRequest;
    public Call<?> mCall;
    public BaseHttpRequestInfo<?> mRequestInfo;
    public SsResponse<?> mSSResponse;
    public Throwable mThrowable;

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public BdpHostRequest getRequest() {
        return this.mBdpRequest;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public void cancel() {
        Call<?> call = this.mCall;
        if (call != null) {
            call.cancel();
        }
    }

    private final TypedOutput generateDefaultRequestBody() {
        return new TypedByteArray(null, new byte[0], new String[0]);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public BdpNetworkMetric collectMetric() {
        Object extraInfo;
        RetrofitMetrics metrics;
        Request request;
        Response responseRaw;
        Call<?> call = this.mCall;
        if (call instanceof IMetricsCollect) {
            ((IMetricsCollect) call).doCollect();
        }
        SsResponse<?> ssResponse = this.mSSResponse;
        if (ssResponse == null || (responseRaw = ssResponse.raw()) == null || (extraInfo = responseRaw.getExtraInfo()) == null) {
            extraInfo = this.mRequestInfo;
        }
        if (extraInfo instanceof BaseHttpRequestInfo) {
            BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo;
            if (call != null && (request = call.request()) != null) {
                metrics = request.getMetrics();
            } else {
                metrics = null;
            }
            return BdpTTNetHelper.LIZLLL(baseHttpRequestInfo, metrics);
        }
        return new BdpNetworkMetric();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public BdpHostResponse execute() {
        Class<?> cls;
        Call<?> call = this.mCall;
        if (call != null) {
            try {
                SsResponse<?> ssResponse = call.execute();
                Intrinsics.checkNotNullExpressionValue(ssResponse, "ssResponse");
                return wrapBdpHostResponse(ssResponse);
            } catch (CronetIOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.n.ttn.bdp17", "exe", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(e.getClass());
                sb.append(": ");
                sb.append(e.getMessage());
                sb.append(", ");
                sb.append(e.getStatusCode());
                String strRelease = StringBuilderCache.release(sb);
                this.mRequestInfo = e.getRequestInfo();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestLog: ");
                sb2.append(e.getRequestLog());
                BdpLogger.splitE(TAG, StringBuilderCache.release(sb2));
                return new BdpHostResponse(e.getStatusCode(), strRelease, this.mBdpRequest.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, e);
            } catch (HttpResponseException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.se.plu1.n.ttn.bdp17", "exe", "com/bytedance/frameworks/baselib/network/http/exception/HttpResponseException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(e2.getClass());
                sb3.append(": ");
                sb3.append(e2.getMessage());
                sb3.append(", ");
                sb3.append(e2.getStatusCode());
                return new BdpHostResponse(e2.getStatusCode(), StringBuilderCache.release(sb3), this.mBdpRequest.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, e2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bd.se.plu1.n.ttn.bdp17", "exe", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(e3.getClass());
                sb4.append(": ");
                sb4.append(e3.getMessage());
                sb4.append(", ");
                sb4.append(-1);
                return new BdpHostResponse(-1, StringBuilderCache.release(sb4), this.mBdpRequest.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, e3);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        Throwable th = this.mThrowable;
        String message = null;
        if (th != null) {
            cls = th.getClass();
        } else {
            cls = null;
        }
        sb5.append(cls);
        sb5.append(": ");
        Throwable th2 = this.mThrowable;
        if (th2 != null) {
            message = th2.getMessage();
        }
        sb5.append(message);
        sb5.append(", -1");
        return new BdpHostResponse(-1, StringBuilderCache.release(sb5), this.mBdpRequest.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, this.mThrowable);
    }

    public BdpTTNetRetrofitApi generateTTNetApi(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        return (BdpTTNetRetrofitApi) RetrofitUtils.createSsService(baseUrl, BdpTTNetRetrofitApi.class);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public void enqueue(final BdpHostNetCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Call<?> call = this.mCall;
        if (call == null) {
            callback.onHostResponse(wrapErrorBdpHostResponse(-1, new IllegalStateException("call is null")));
            return;
        }
        try {
            call.enqueue(new Callback<Object>() { // from class: X.12kS
                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<Object> call2, SsResponse<Object> response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    callback.onHostResponse(this.wrapBdpHostResponse(response));
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<Object> call2, Throwable t2) {
                    BdpHostResponse bdpHostResponseWrapErrorBdpHostResponse;
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    BdpHostNetCallback bdpHostNetCallback = callback;
                    if (t2 instanceof HttpResponseException) {
                        bdpHostResponseWrapErrorBdpHostResponse = this.wrapErrorBdpHostResponse(((HttpResponseException) t2).getStatusCode(), t2);
                    } else if (t2 instanceof CronetIOException) {
                        CronetIOException cronetIOException = (CronetIOException) t2;
                        this.mRequestInfo = cronetIOException.getRequestInfo();
                        BdpLogger.splitE(C19885112kQ.TAG, cronetIOException.getRequestLog());
                        bdpHostResponseWrapErrorBdpHostResponse = this.wrapErrorBdpHostResponse(cronetIOException.getStatusCode(), t2);
                    } else {
                        bdpHostResponseWrapErrorBdpHostResponse = this.wrapErrorBdpHostResponse(-1, t2);
                    }
                    bdpHostNetCallback.onHostResponse(bdpHostResponseWrapErrorBdpHostResponse);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.n.ttn.bdp17", "enq", "java/lang/Throwable", ProfileManager.VERSION);
            callback.onHostResponse(wrapErrorBdpHostResponse(-1, th));
        }
    }

    private final TypedOutput generateEncryptRequestBody(BdpRequestBody bdpRequestBody) {
        if (bdpRequestBody instanceof ByteArrayRequestBody) {
            String strContentType = bdpRequestBody.contentType();
            ByteArrayRequestBody byteArrayRequestBody = (ByteArrayRequestBody) bdpRequestBody;
            return new TypedByteArray(strContentType, byteArrayRequestBody.LIZ, byteArrayRequestBody.LIZIZ);
        }
        if (bdpRequestBody instanceof FormUrlEncodedRequestBody) {
            return new TypedByteArray(bdpRequestBody.contentType(), ((FormUrlEncodedRequestBody) bdpRequestBody).LIZ.toByteArray(), bdpRequestBody.fileName());
        }
        return new C19885712kW(this.mBdpRequest.getAddHostMd5Stub(), bdpRequestBody);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> BdpHostResponse wrapBdpHostResponse(SsResponse<T> ssResponse) {
        Object objErrorBody;
        boolean z;
        BdpResponseBody bdpResponseBody;
        this.mSSResponse = ssResponse;
        BdpNetHeaders bdpNetHeadersLIZ = BdpTTNetHelper.LIZ(ssResponse.headers());
        if (ssResponse.isSuccessful()) {
            objErrorBody = ssResponse.body();
        } else {
            objErrorBody = ssResponse.errorBody();
        }
        try {
            Object extraInfo = ssResponse.raw().getExtraInfo();
            Intrinsics.checkNotNull(extraInfo, "null cannot be cast to non-null type com.bytedance.ttnet.http.HttpRequestInfo");
            z = ((HttpRequestInfo) extraInfo).fromCache;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.n.ttn.bdp17", "wrapBdpHostResponse", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrapBdpHostResponse get cache error: ");
            sb.append(e.getMessage());
            BdpLogger.splitE(TAG, StringBuilderCache.release(sb));
            z = false;
        }
        if (objErrorBody instanceof TypedInput) {
            TypedInput typedInput = (TypedInput) objErrorBody;
            String strMimeType = typedInput.mimeType();
            Intrinsics.checkNotNullExpressionValue(strMimeType, "ssResponseBody.mimeType()");
            long length = typedInput.length();
            InputStream inputStreamIn = typedInput.in();
            Intrinsics.checkNotNullExpressionValue(inputStreamIn, "ssResponseBody.`in`()");
            bdpResponseBody = new BdpResponseBody(strMimeType, length, inputStreamIn);
        } else {
            bdpResponseBody = null;
        }
        int iCode = ssResponse.code();
        String reason = ssResponse.raw().getReason();
        Intrinsics.checkNotNullExpressionValue(reason, "ssResponse.raw().reason");
        String url = ssResponse.raw().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "ssResponse.raw().url");
        BdpHostResponse bdpHostResponse = new BdpHostResponse(iCode, reason, url, bdpNetHeadersLIZ, bdpResponseBody, null);
        bdpHostResponse.setFromCache(z);
        return bdpHostResponse;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac A[Catch: all -> 0x01f4, TryCatch #0 {all -> 0x01f4, blocks: (B:3:0x000e, B:12:0x0026, B:15:0x0064, B:17:0x006c, B:18:0x0076, B:20:0x007e, B:22:0x0087, B:23:0x008b, B:25:0x0096, B:27:0x00a0, B:29:0x00a6, B:32:0x00b0, B:37:0x00cc, B:39:0x00d4, B:82:0x01e1, B:40:0x00dd, B:43:0x00e5, B:44:0x00f4, B:46:0x00fa, B:47:0x0109, B:49:0x010f, B:50:0x011e, B:51:0x012d, B:54:0x0137, B:55:0x0140, B:56:0x0149, B:58:0x0151, B:59:0x0160, B:62:0x016a, B:63:0x0172, B:65:0x0178, B:66:0x0180, B:68:0x0186, B:69:0x018e, B:70:0x0196, B:72:0x019e, B:73:0x01a6, B:75:0x01ae, B:76:0x01bc, B:78:0x01c4, B:79:0x01d2, B:81:0x01da, B:84:0x01e4, B:85:0x01eb, B:33:0x00b9, B:31:0x00ac, B:86:0x01ec, B:87:0x01f3, B:11:0x0022), top: B:91:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C19885112kQ(com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest r17) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19885112kQ.<init>(com.bytedance.bdp.serviceapi.defaults.network.BdpHostRequest):void");
    }

    public final BdpHostResponse wrapErrorBdpHostResponse(int i, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(th.getClass());
        sb.append(": ");
        sb.append(th.getMessage());
        sb.append(", ");
        sb.append(i);
        return new BdpHostResponse(i, StringBuilderCache.release(sb), this.mBdpRequest.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, th);
    }
}
