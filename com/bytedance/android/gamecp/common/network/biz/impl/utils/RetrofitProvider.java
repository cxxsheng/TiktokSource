package com.bytedance.android.gamecp.common.network.biz.impl.utils;

import X.AbstractC19777112Ji;
import X.C12CL;
import X.C12CM;
import X.C12CP;
import X.C1477480oRT;
import X.C19777412Jl;
import X.C1EWE;
import X.C646030PFm;
import X.C780080Uc7;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.network.biz.MonitorTimeCostCallAdapterFactory;
import com.bytedance.android.gamecp.common.network.biz.MonitorTimeCostRequestConverterFactory;
import com.bytedance.android.gamecp.common.network.biz.NetworkSettingKeys;
import com.bytedance.android.gamecp.common.network.biz.impl.factory.MultiTypeRequestConverterFactory;
import com.bytedance.android.gamecp.common.network.biz.impl.interceptor.ApiRequestInterceptor;
import com.bytedance.android.gamecp.common.network.biz.impl.interceptor.ResponseInterceptor;
import com.bytedance.android.gamecp.common.network.biz.impl.utils.RetrofitProvider;
import com.bytedance.android.gamecp.common.network.networklib.PbAnnotationCallAdapterFactory;
import com.bytedance.android.gamecp.common.network.networklib.PbRequestCallAdapter;
import com.bytedance.android.gamecp.common.setting.LiveConfigSettingKeys;
import com.bytedance.android.gamecp.common.setting.LiveInitSettingKeys;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.network.NameValuePair;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class RetrofitProvider implements C12CL {
    public static /* synthetic */ Client LIZ(Client client) {
        lambda$getRetrofitInstance$1(client);
        return client;
    }

    /* renamed from: com_bytedance_android_gamecp_common_network_biz_impl_utils_RetrofitProvider_-1067120217_com_bytedance_retrofit2_Retrofit$Builder_build, reason: not valid java name */
    public static Retrofit m267xa9034d15(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(-1067120217);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    public static /* synthetic */ Client lambda$getRetrofitInstance$1(Client client) {
        return client;
    }

    private C12CM getNetworkService() {
        C12CM c12cm = (C12CM) C646030PFm.LIZ(C12CP.class);
        if (c12cm == null) {
            C12CM hostNetwork = HostProxy.getHostService().getHostNetwork();
            GameCPLogger.LIZLLL(new RuntimeException("NetworkService is error"), "NetworkService get faillure, use host network");
            return hostNetwork;
        }
        return c12cm;
    }

    public Retrofit getPreloadRetrofitInstance() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(getNetworkService().getHostDomain());
        return getRetrofitInstance(StringBuilderCache.release(sb), true);
    }

    @Override // X.C12CL
    public Retrofit getRetrofitInstance() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(getNetworkService().getHostDomain());
        return getRetrofitInstance(StringBuilderCache.release(sb), false);
    }

    public long parseNtpTime(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.ut.RetrofitProvider", "pantti", "java/lang/NumberFormatException", ProfileManager.VERSION);
            C1EWE.LIZ("RetrofitProvider", e);
            return 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.12LR] */
    public Retrofit getRetrofitInstance(String str, final boolean z) {
        final C12CM networkService = getNetworkService();
        final ?? r2 = new Client() { // from class: X.12LR
            @Override // com.bytedance.retrofit2.client.Client
            public final SsCall newSsCall(Request request) {
                return this.LIZ.lambda$getRetrofitInstance$0(z, networkService, request);
            }
        };
        C780080Uc7 c780080Uc7 = PbRequestCallAdapter.LIZJ;
        PbRequestCallAdapter.LIZJ = new C780080Uc7(NetworkSettingKeys.PB_REQUEST_SWITCHES.getValue());
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.setEndpoint(str);
        builder.client(new Client.Provider() { // from class: X.12LS
            @Override // com.bytedance.retrofit2.client.Client.Provider
            public final Client get() {
                Client client = r2;
                RetrofitProvider.LIZ(client);
                return client;
            }
        });
        builder.addCallAdapterFactory(new MonitorTimeCostCallAdapterFactory(new PbAnnotationCallAdapterFactory(RxJava2CallAdapterFactory.createAsync())));
        builder.addConverterFactory(new Converter.Factory() { // from class: X.12Lb
            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                if (type != InterfaceC2334201GIl.class) {
                    return null;
                }
                return new Converter() { // from class: X.12Lo
                    @Override // com.bytedance.retrofit2.Converter
                    public final Object convert(Object obj) {
                        TypedInput typedInput = (TypedInput) obj;
                        return new C12XG(typedInput.in(), 0, (int) typedInput.length());
                    }
                };
            }
        });
        builder.addConverterFactory(new MonitorTimeCostRequestConverterFactory(new MultiTypeRequestConverterFactory(GsonConverterFactory.create(NetworkGson.LIZ()))));
        builder.addInterceptor(ApiRequestInterceptor.LIZ());
        builder.addInterceptor(ResponseInterceptor.LIZ());
        builder.httpExecutor(new SsHttpExecutor());
        if (LiveInitSettingKeys.get_LIVE_LOGSDK_CONFIG().LIZ()) {
            builder.addInterceptor(new Interceptor() { // from class: X.0HOU
                @Override // com.bytedance.retrofit2.intercept.Interceptor
                public final SsResponse<?> intercept(Interceptor.Chain chain) throws Exception {
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    Request request = chain.request();
                    try {
                        SsResponse<?> ssResponseProceed = chain.proceed(request);
                        Intrinsics.checkNotNull(request);
                        Intrinsics.checkNotNull(ssResponseProceed);
                        LIZ(request, ssResponseProceed);
                        return ssResponseProceed;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.log5.col.ob.log30", "int", "java/lang/Exception", ProfileManager.VERSION);
                        Intrinsics.checkNotNull(request);
                        Spm.Companion.getClass();
                        Spm spmLIZ = C1614140rzt.LIZ("a100.b4000");
                        spmLIZ.result(100);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        spmLIZ.reason(message);
                        spmLIZ.addArg(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, request.getPath());
                        C928320a9j.LIZ(spmLIZ, "network");
                        throw e;
                    }
                }

                public final void LIZ(Request request, SsResponse<?> ssResponse) {
                    List<Header> listHeaders = ssResponse.headers();
                    String value = null;
                    if (listHeaders != null) {
                        for (Header header : listHeaders) {
                            if (Intrinsics.areEqual(header.getName(), "x-tt-logid")) {
                                value = header.getValue();
                            }
                        }
                        if (value != null && value.length() != 0) {
                            Spm.Companion.getClass();
                            Spm spmLIZ = C1614140rzt.LIZ("a100.b4000");
                            spmLIZ.result(ssResponse.code());
                            spmLIZ.addArg("logid", value);
                            spmLIZ.addArg("param", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            spmLIZ.addArg(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, request.getPath());
                            C928320a9j.LIZ(spmLIZ, "network");
                        }
                    }
                }
            });
        }
        if (LiveConfigSettingKeys.LIVE_NETWORK_APM_CONFIG.getValue().LJFF()) {
            builder.addInterceptor(C19777412Jl.LIZ);
        }
        if (HostProxy.getHostService().getHostContext().LJJLIIIJLLLLLLLZ()) {
            if (C1477480oRT.LIZIZ == null) {
                C1477480oRT.LIZIZ = new Interceptor() { // from class: com.bytedance.android.gamecp.common.network.biz.impl.utils.OpenPlatformSandboxUtil$1
                    @Override // com.bytedance.retrofit2.intercept.Interceptor
                    public final SsResponse intercept(Interceptor.Chain chain) {
                        if (!HostProxy.getHostService().getHostContext().isOpSandboxDevMode()) {
                            C1EWE.LIZIZ(4, "OpenPlatformSandboxUtil", "not in sandbox mode, intercept nothing");
                            return chain.proceed(chain.request());
                        }
                        Request request = chain.request();
                        String url = request.getUrl();
                        List<Header> headers = request.getHeaders();
                        String[] strArr = C1477480oRT.LIZ;
                        int length = strArr.length;
                        int i = 0;
                        while (true) {
                            String host = null;
                            if (i >= length) {
                                break;
                            }
                            if (url.contains(strArr[i])) {
                                ArrayList arrayList = new ArrayList();
                                try {
                                    host = new URI(url).getHost();
                                } catch (URISyntaxException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.ut.ope77", "ghos", "java/net/URISyntaxException", ProfileManager.VERSION);
                                    C1EWE.LIZIZ(6, "OpenPlatformSandboxUtil", "exception: " + e);
                                }
                                CookieManager manager = CookieManager.getInstance();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("https://");
                                sb.append(host);
                                String strRelease = StringBuilderCache.release(sb);
                                TokenCert tokenCertWith = TokenCert.with("bpea-sandbox");
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                arrayList.add(new Header("Cookie", CookiesManagerEntry.Companion.getCookie(manager, strRelease, tokenCertWith)));
                                arrayList.addAll(headers);
                                url = request.getUrl().replace(host, "open-sandbox.douyin.com");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("replace host, url = ");
                                sb2.append(request.getUrl());
                                C1EWE.LIZIZ(4, "OpenPlatformSandboxUtil", StringBuilderCache.release(sb2));
                                headers = arrayList;
                                break;
                            }
                            i++;
                        }
                        Request.Builder builderNewBuilder = request.newBuilder();
                        builderNewBuilder.url(url);
                        builderNewBuilder.headers(headers);
                        builderNewBuilder.method(request.getMethod(), request.getBody());
                        return chain.proceed(builderNewBuilder.build());
                    }
                };
            }
            builder.addInterceptor(C1477480oRT.LIZIZ);
        }
        return m267xa9034d15(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SsCall lambda$getRetrofitInstance$0(final boolean z, final C12CM c12cm, final Request request) {
        return new AbstractC19777112Ji() { // from class: X.12Jd
            public InterfaceC19776912Jg a;

            @Override // com.bytedance.retrofit2.client.SsCall
            public final Request getRequest() {
                return request;
            }

            @Override // com.bytedance.retrofit2.client.SsCall
            public final void cancel() {
                InterfaceC19776912Jg interfaceC19776912Jg = this.a;
                if (interfaceC19776912Jg != null) {
                    try {
                        interfaceC19776912Jg.cancel();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.ut.RetrofitProvider$1", "can1", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // com.bytedance.retrofit2.client.SsCall
            public final Response execute() {
                boolean z2;
                TypedInput typedByteArray;
                String method = request.getMethod();
                if (!"GET".equals(method) && !"POST".equals(method)) {
                    C1EWE.LIZIZ(6, "RetrofitProvider", "REQUEST NOT GET OR POST");
                    return null;
                }
                Request request2 = request;
                Intrinsics.checkNotNullParameter(request2, "request");
                Map<String, String> map = MonitorTimeCostCallAdapterFactory.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(request2.getUrl());
                sb.append(", ");
                sb.append(request2.getMethod());
                Object objRemove = ((ConcurrentHashMap) map).remove(StringBuilderCache.release(sb));
                if (objRemove != null && LiveConfigSettingKeys.LIVE_NETWORK_REQUEST_TEST_FORCE_JSON.getValue().booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ArrayList arrayList = new ArrayList();
                List<Header> headers = request.getHeaders();
                if (headers != null) {
                    for (Header header : headers) {
                        if ((NetworkSettingKeys.ENABLE_PB_REQUESTS.getValue().booleanValue() && !z2) || !TextUtils.equals(header.getName(), "response-format")) {
                            arrayList.add(new NameValuePair(header.getName(), header.getValue()));
                        }
                    }
                }
                if (z) {
                    arrayList.add(new NameValuePair("game-preload", ProfileManager.VERSION));
                }
                if (TextUtils.equals("GET", method)) {
                    this.a = c12cm.get(request.getUrl(), arrayList);
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (request.getBody() != null) {
                        request.getBody().writeTo(byteArrayOutputStream);
                    }
                    if (request.getBody() instanceof MultipartTypedOutput) {
                        this.a = c12cm.uploadFile(request.getMaxLength(), request.getUrl(), arrayList, request.getBody().mimeType(), byteArrayOutputStream.toByteArray(), request.getBody().length(), request.getBody().md5Stub());
                    } else {
                        this.a = c12cm.post(request.getUrl(), arrayList, request.getBody().mimeType(), byteArrayOutputStream.toByteArray());
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                final C19776412Jb c19776412JbExecute = this.a.execute();
                if (objRemove != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    HashMap map2 = new HashMap(4);
                    map2.put(Scene.SCENE_SERVICE, objRemove);
                    map2.put("duration", String.valueOf(jCurrentTimeMillis2));
                    C19552811Vb.LJI("network_request_receiving_time_cost", new String[0], map2);
                }
                ArrayList arrayList2 = new ArrayList();
                List<NameValuePair> list = c19776412JbExecute.LIZJ;
                if (list != null) {
                    for (NameValuePair nameValuePair : list) {
                        arrayList2.add(new Header(nameValuePair.getName(), nameValuePair.getValue()));
                        if ("Webcast-Ntp-T2".equalsIgnoreCase(nameValuePair.getName())) {
                            this.e.parseNtpTime(nameValuePair.getValue());
                        } else if ("Webcast-Ntp-T3".equalsIgnoreCase(nameValuePair.getName())) {
                            this.e.parseNtpTime(nameValuePair.getValue());
                        }
                    }
                }
                if (request.isResponseStreaming()) {
                    typedByteArray = new TypedInput() { // from class: X.12Jc
                        @Override // com.bytedance.retrofit2.mime.TypedInput
                        public final long length() {
                            return c19776412JbExecute.LJ.length;
                        }

                        @Override // com.bytedance.retrofit2.mime.TypedInput
                        public final String mimeType() {
                            return c19776412JbExecute.LIZLLL;
                        }

                        @Override // com.bytedance.retrofit2.mime.TypedInput
                        public final InputStream in() {
                            return new ByteArrayInputStream(c19776412JbExecute.LJ);
                        }
                    };
                } else {
                    typedByteArray = new TypedByteArray(c19776412JbExecute.LIZLLL, c19776412JbExecute.LJ, new String[0]);
                }
                return new Response(c19776412JbExecute.LIZ, c19776412JbExecute.LIZIZ, c19776412JbExecute.LJI, arrayList2, typedByteArray);
            }
        };
    }
}
