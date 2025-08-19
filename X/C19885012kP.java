package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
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
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19885012kP implements IBdpHostNetCall {
    public final BdpHostRequest LIZ;
    public final Call<?> LIZIZ;
    public final Throwable LIZJ;
    public SsResponse<?> LIZLLL;
    public BaseHttpRequestInfo<?> LJ;

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public final BdpHostRequest getRequest() {
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public final void cancel() {
        Call<?> call = this.LIZIZ;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public final BdpNetworkMetric collectMetric() {
        Object extraInfo;
        RetrofitMetrics metrics;
        Request request;
        Response responseRaw;
        Call<?> call = this.LIZIZ;
        if (call instanceof IMetricsCollect) {
            ((IMetricsCollect) call).doCollect();
        }
        SsResponse<?> ssResponse = this.LIZLLL;
        if (ssResponse == null || (responseRaw = ssResponse.raw()) == null || (extraInfo = responseRaw.getExtraInfo()) == null) {
            extraInfo = this.LJ;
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
    public final BdpHostResponse execute() {
        Class<?> cls;
        Call<?> call = this.LIZIZ;
        if (call != null) {
            try {
                SsResponse<?> ssResponse = call.execute();
                Intrinsics.checkNotNullExpressionValue(ssResponse, "ssResponse");
                return LIZ(ssResponse);
            } catch (CronetIOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.n.ttn.bdp15", "exe", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(e.getClass());
                sb.append(": ");
                sb.append(e.getMessage());
                sb.append(", ");
                sb.append(e.getStatusCode());
                String strRelease = StringBuilderCache.release(sb);
                this.LJ = e.getRequestInfo();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestLog: ");
                sb2.append(e.getRequestLog());
                BdpLogger.splitE("BdpTTNetRawCall", StringBuilderCache.release(sb2));
                return new BdpHostResponse(e.getStatusCode(), strRelease, this.LIZ.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, e);
            } catch (HttpResponseException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.se.plu1.n.ttn.bdp15", "exe", "com/bytedance/frameworks/baselib/network/http/exception/HttpResponseException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(e2.getClass());
                sb3.append(": ");
                sb3.append(e2.getMessage());
                sb3.append(", ");
                sb3.append(e2.getStatusCode());
                return new BdpHostResponse(e2.getStatusCode(), StringBuilderCache.release(sb3), this.LIZ.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, e2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bd.se.plu1.n.ttn.bdp15", "exe", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(e3.getClass());
                sb4.append(": ");
                sb4.append(e3.getMessage());
                sb4.append(", ");
                sb4.append(-1);
                return new BdpHostResponse(-1, StringBuilderCache.release(sb4), this.LIZ.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, e3);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        Throwable th = this.LIZJ;
        String message = null;
        if (th != null) {
            cls = th.getClass();
        } else {
            cls = null;
        }
        sb5.append(cls);
        sb5.append(": ");
        Throwable th2 = this.LIZJ;
        if (th2 != null) {
            message = th2.getMessage();
        }
        sb5.append(message);
        sb5.append(", -1");
        return new BdpHostResponse(-1, StringBuilderCache.release(sb5), this.LIZ.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, this.LIZJ);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.IBdpHostNetCall
    public final void enqueue(final BdpHostNetCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Call<?> call = this.LIZIZ;
        if (call == null) {
            callback.onHostResponse(LIZIZ(-1, new IllegalStateException("call is null")));
            return;
        }
        try {
            call.enqueue(new Callback<Object>() { // from class: X.12kR
                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<Object> call2, SsResponse<Object> response) {
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    callback.onHostResponse(this.LIZ(response));
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<Object> call2, Throwable t2) {
                    BdpHostResponse bdpHostResponseLIZIZ;
                    Intrinsics.checkNotNullParameter(call2, "call");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    BdpHostNetCallback bdpHostNetCallback = callback;
                    if (t2 instanceof HttpResponseException) {
                        bdpHostResponseLIZIZ = this.LIZIZ(((HttpResponseException) t2).getStatusCode(), t2);
                    } else if (t2 instanceof CronetIOException) {
                        CronetIOException cronetIOException = (CronetIOException) t2;
                        this.LJ = cronetIOException.getRequestInfo();
                        BdpLogger.splitE("BdpTTNetRawCall", cronetIOException.getRequestLog());
                        bdpHostResponseLIZIZ = this.LIZIZ(cronetIOException.getStatusCode(), t2);
                    } else {
                        bdpHostResponseLIZIZ = this.LIZIZ(-1, t2);
                    }
                    bdpHostNetCallback.onHostResponse(bdpHostResponseLIZIZ);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.n.ttn.bdp15", "enq", "java/lang/Throwable", ProfileManager.VERSION);
            callback.onHostResponse(LIZIZ(-1, th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> BdpHostResponse LIZ(SsResponse<T> ssResponse) {
        Object objErrorBody;
        BdpResponseBody bdpResponseBody;
        this.LIZLLL = ssResponse;
        BdpNetHeaders bdpNetHeadersLIZ = BdpTTNetHelper.LIZ(ssResponse.headers());
        if (ssResponse.isSuccessful()) {
            objErrorBody = ssResponse.body();
        } else {
            objErrorBody = ssResponse.errorBody();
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
        return new BdpHostResponse(iCode, reason, url, bdpNetHeadersLIZ, bdpResponseBody, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C19885012kP(BdpHostRequest mBdpRequest) {
        String method;
        Object objCreate;
        TypedOutput typedByteArray;
        Call<?> callDelete;
        Intrinsics.checkNotNullParameter(mBdpRequest, "mBdpRequest");
        this.LIZ = mBdpRequest;
        try {
            if (mBdpRequest.getMethod().length() > 0) {
                method = mBdpRequest.getMethod();
            } else {
                method = "GET";
            }
            List<Header> listLIZJ = BdpTTNetHelper.LIZJ(mBdpRequest.getHeaders());
            HashMap map = new HashMap();
            String baseUrl = BdpTTNetHelper.LJI(mBdpRequest.getUri());
            String url = mBdpRequest.getUrl();
            RequestContext requestContext = new RequestContext();
            requestContext.timeout_connect = mBdpRequest.getConnectTimeOut();
            requestContext.timeout_read = mBdpRequest.getReadTimeOut();
            requestContext.timeout_write = mBdpRequest.getWriteTimeOut();
            requestContext.force_handle_response = true;
            requestContext.isCustomizedCookie = true;
            JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_ttnet_config");
            if (miniAppSettings != null && miniAppSettings.optBoolean("increase_post_body_buffer_size", false)) {
                requestContext.output_stream_buffer_size = 1048576;
            }
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            synchronized (C12LU.class) {
                Retrofit retrofitLJ = C12LU.LJ(baseUrl);
                if (retrofitLJ != null) {
                    objCreate = retrofitLJ.create(BdpTTNetRetrofitApi.class);
                } else {
                    objCreate = null;
                }
            }
            BdpTTNetRetrofitApi bdpTTNetRetrofitApi = (BdpTTNetRetrofitApi) objCreate;
            if (bdpTTNetRetrofitApi != null) {
                boolean responseStreaming = mBdpRequest.getResponseStreaming();
                BdpRequestBody requestBody = mBdpRequest.getRequestBody();
                if (requestBody != null) {
                    typedByteArray = new C19885712kW(false, requestBody);
                } else {
                    typedByteArray = new TypedByteArray(null, new byte[0], new String[0]);
                }
                String priority = mBdpRequest.getPriority();
                switch (method.hashCode()) {
                    case -531492226:
                        if (method.equals("OPTIONS")) {
                            callDelete = bdpTTNetRetrofitApi.options(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                            break;
                        }
                        throw new RuntimeException("call need method");
                    case 70454:
                        if (method.equals("GET")) {
                            if (responseStreaming) {
                                callDelete = bdpTTNetRetrofitApi.getStream(UserPublishActiveness.INVALID_VALUE, url, map, listLIZJ, requestContext, false);
                                break;
                            } else if (Intrinsics.areEqual(priority, "high")) {
                                callDelete = bdpTTNetRetrofitApi.getWithHigh(UserPublishActiveness.INVALID_VALUE, url, map, listLIZJ, requestContext, false);
                                break;
                            } else if (Intrinsics.areEqual(priority, "low")) {
                                callDelete = bdpTTNetRetrofitApi.getWithLow(UserPublishActiveness.INVALID_VALUE, url, map, listLIZJ, requestContext, false);
                                break;
                            } else {
                                callDelete = bdpTTNetRetrofitApi.get(UserPublishActiveness.INVALID_VALUE, url, map, listLIZJ, requestContext, false);
                                break;
                            }
                        }
                        throw new RuntimeException("call need method");
                    case 79599:
                        if (method.equals("PUT")) {
                            if (responseStreaming) {
                                callDelete = bdpTTNetRetrofitApi.putStream(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                                break;
                            } else {
                                callDelete = bdpTTNetRetrofitApi.put(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                                break;
                            }
                        }
                        throw new RuntimeException("call need method");
                    case 2213344:
                        if (method.equals("HEAD")) {
                            callDelete = bdpTTNetRetrofitApi.head(UserPublishActiveness.INVALID_VALUE, url, map, listLIZJ, requestContext, false);
                            break;
                        }
                        throw new RuntimeException("call need method");
                    case 2461856:
                        if (method.equals("POST")) {
                            if (responseStreaming) {
                                callDelete = bdpTTNetRetrofitApi.postStream(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                                break;
                            } else if (Intrinsics.areEqual(priority, "high")) {
                                callDelete = bdpTTNetRetrofitApi.postWithHigh(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                                break;
                            } else if (Intrinsics.areEqual(priority, "low")) {
                                callDelete = bdpTTNetRetrofitApi.postWithLow(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                                break;
                            } else {
                                callDelete = bdpTTNetRetrofitApi.post(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                                break;
                            }
                        }
                        throw new RuntimeException("call need method");
                    case 75900968:
                        if (method.equals("PATCH")) {
                            callDelete = bdpTTNetRetrofitApi.patch(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                            break;
                        }
                        throw new RuntimeException("call need method");
                    case 80083237:
                        if (method.equals("TRACE")) {
                            callDelete = bdpTTNetRetrofitApi.trace(UserPublishActiveness.INVALID_VALUE, url, map, listLIZJ, requestContext, false);
                            break;
                        }
                        throw new RuntimeException("call need method");
                    case 1669334218:
                        if (method.equals("CONNECT")) {
                            callDelete = bdpTTNetRetrofitApi.connect(UserPublishActiveness.INVALID_VALUE, url, map, listLIZJ, requestContext, false);
                            break;
                        }
                        throw new RuntimeException("call need method");
                    case 2012838315:
                        if (method.equals("DELETE")) {
                            callDelete = bdpTTNetRetrofitApi.delete(UserPublishActiveness.INVALID_VALUE, url, map, typedByteArray, listLIZJ, requestContext, false);
                            break;
                        }
                        throw new RuntimeException("call need method");
                    default:
                        throw new RuntimeException("call need method");
                }
                this.LIZIZ = callDelete;
                return;
            }
            throw new RuntimeException("generateTTNetApi Failed");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.n.ttn.bdp15", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZJ = th;
        }
    }

    public final BdpHostResponse LIZIZ(int i, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(th.getClass());
        sb.append(": ");
        sb.append(th.getMessage());
        sb.append(", ");
        sb.append(i);
        return new BdpHostResponse(i, StringBuilderCache.release(sb), this.LIZ.getUrl(), BdpNetHeaders.Companion.getEmpty(), null, th);
    }
}
