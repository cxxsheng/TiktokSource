package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IHostNetworkForSaas;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkSource;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.livehostimpl.network.AppendPbRequestHandler;
import com.ss.android.ugc.aweme.live.livehostimpl.network.ExceptionInterceptor;
import com.ss.android.ugc.aweme.live.livehostimpl.settings.LiveAPIAbilitySettings;
import com.ss.android.ugc.aweme.live.livehostimpl.settings.LiveMultiNetworkSettings;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.ttlive.ILiveApi;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19883012k5 implements IHostNetwork {
    public static final String b;
    public final ILiveApi a;

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public final InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetworkForSaas
    public final /* synthetic */ List getBdTicketParams(String str, String str2) {
        return IHostNetworkForSaas.CC.$default$getBdTicketParams(this, str, str2);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public final String getHostDomain() {
        return ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getLiveDomain();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        LiveHostOuterService.LJ().LIZIZ();
        sb.append("aweme.snssdk.com");
        b = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public final Map<String, String> getCommonParams() {
        String str;
        HashMap map = new HashMap();
        NetUtil.putCommonParams(map, false);
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_android_pad", str);
        return map;
    }

    public C19883012k5() {
        ArrayList arrayList = new ArrayList();
        Interceptor interceptorCreateBstInterceptor = EcomBcmTracker.createBstInterceptor();
        if (interceptorCreateBstInterceptor != null) {
            arrayList.add(interceptorCreateBstInterceptor);
        }
        this.a = (ILiveApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(b, arrayList).create(ILiveApi.class);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public final InterfaceC1479160oUB getRetrofitInstanceV2() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getLiveDomain());
        IBuilder iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb));
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            final InterfaceC1292360jct liveNetConfigService = liveService.getLiveNetConfigService();
            List<CallAdapter.Factory> liveCallAdapters = liveService.getLiveCallAdapters();
            if (liveCallAdapters != null && liveCallAdapters.size() > 0) {
                Iterator<CallAdapter.Factory> it = liveCallAdapters.iterator();
                while (it.hasNext()) {
                    iBuilderCreateBuilder.addPreferCallAdapterFactory(it.next());
                }
            }
            List<Converter.Factory> liveConverters = liveService.getLiveConverters();
            if (liveConverters != null && liveConverters.size() > 0) {
                Iterator<Converter.Factory> it2 = liveConverters.iterator();
                while (it2.hasNext()) {
                    iBuilderCreateBuilder.addConverterFactory(it2.next());
                }
            }
            List<Interceptor> liveInterceptors = liveService.getLiveInterceptors();
            iBuilderCreateBuilder.addInterceptor(new ExceptionInterceptor());
            if (liveInterceptors != null && liveInterceptors.size() > 0) {
                iBuilderCreateBuilder.addInterceptors(liveInterceptors);
            }
            NetworkPartnerGroup partnerGroup = iBuilderCreateBuilder.getPartnerGroup();
            partnerGroup.LIZ(AppendPbRequestHandler.LIZ);
            partnerGroup.LIZ(new InterfaceC1292240jch(liveNetConfigService) { // from class: X.0jcr
                public final InterfaceC1292360jct LIZ;

                @Override // X.InterfaceC1292220jcf
                public final String LJIIIIZZ() {
                    return C894903Uy.LIZ(this);
                }

                {
                    this.LIZ = liveNetConfigService;
                }

                @Override // X.InterfaceC1292240jch
                public final void LIZ(MutableRequest request, NetworkChain chain) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(chain, "chain");
                }

                @Override // X.InterfaceC1292240jch
                public final SsResponse<?> LJFF(MutableRequest request, NetworkChain chain) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    if (this.LIZ != null) {
                        Map<String, String> mapInterceptV2 = C1292350jcs.LIZIZ.interceptV2();
                        Intrinsics.checkNotNullExpressionValue(mapInterceptV2, "interceptV2(...)");
                        for (Map.Entry<String, String> entry : mapInterceptV2.entrySet()) {
                            request.LIZIZ.LJI.LIZLLL(entry.getKey(), entry.getValue());
                        }
                    }
                    return null;
                }
            });
        }
        return new C1479150oUA(iBuilderCreateBuilder.build());
    }

    public static Map<String, String> LIZIZ(List<NameValuePair> list) {
        HashMap map = new HashMap();
        if (list != null) {
            for (NameValuePair nameValuePair : list) {
                map.put(nameValuePair.getName(), nameValuePair.getValue());
            }
        }
        return map;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list) {
        Map<String, String> mapLIZIZ = LIZIZ(list);
        HashMap map = (HashMap) mapLIZIZ;
        if ("enable".equals(map.get("x-nx-chunk"))) {
            try {
                if (SettingsManager.getInstance().getBooleanValue("live_xchunk_host_config", false)) {
                    final Call<NetXChunkSource> callXchunk = this.a.xchunk(str, mapLIZIZ);
                    return new InterfaceC1430280nDL<HttpResponse>(callXchunk) { // from class: X.12Kd
                        public final Call<NetXChunkSource> LIZ;

                        @Override // X.InterfaceC1430280nDL
                        public final void cancel() {
                            this.LIZ.cancel();
                        }

                        @Override // X.InterfaceC1430280nDL
                        public final HttpResponse LIZ() throws Exception {
                            InputStream inputStreamIn;
                            String reason;
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("use xchunk for request:");
                                sb.append(this.LIZ.request().getPath());
                                C1EWF.LIZIZ(3, "LiveHostNetwork", StringBuilderCache.release(sb));
                                SsResponse<NetXChunkSource> ssResponseExecute = this.LIZ.execute();
                                NetXChunkSource netXChunkSourceBody = ssResponseExecute.body();
                                Field declaredField = NetXChunkSource.class.getDeclaredField("c");
                                declaredField.setAccessible(true);
                                TypedInput typedInput = (TypedInput) declaredField.get(netXChunkSourceBody);
                                if (typedInput != null) {
                                    inputStreamIn = typedInput.in();
                                } else {
                                    inputStreamIn = null;
                                }
                                String url = "";
                                if (ssResponseExecute.raw() != null) {
                                    reason = ssResponseExecute.raw().getReason();
                                    url = ssResponseExecute.raw().getUrl();
                                } else {
                                    reason = "no reason";
                                }
                                List<Header> listHeaders = ssResponseExecute.headers();
                                ArrayList arrayList = new ArrayList();
                                for (Header header : listHeaders) {
                                    arrayList.add(new NameValuePair(header.getName(), header.getValue()));
                                }
                                HttpResponse httpResponse = new HttpResponse();
                                httpResponse.setUrl(url);
                                httpResponse.setStatusCode(ssResponseExecute.code());
                                httpResponse.setReason(reason);
                                httpResponse.setHeaders(arrayList);
                                httpResponse.LJFF = inputStreamIn;
                                if (typedInput != null) {
                                    httpResponse.setMimeType(typedInput.mimeType());
                                }
                                if (LiveAPIAbilitySettings.LIZ().LIZ() && LiveAPIAbilitySettings.LIZ().LIZIZ() && ssResponseExecute.raw() != null) {
                                    httpResponse.LJII = ssResponseExecute.raw().getExtraInfo();
                                }
                                return httpResponse;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv594", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                C1EWF.LIZJ("LiveHostNetwork", null, e);
                                if (e instanceof CronetIOException) {
                                    CronetIOException cronetIOException = (CronetIOException) e;
                                    try {
                                        if (!SettingsManager.getInstance().getBooleanValue("live_rxjavak_onerror_config", true)) {
                                            throw new NetworkErrorException(cronetIOException.getStatusCode(), cronetIOException.getMessage());
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.set1.liv558", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    throw new NetworkErrorException(cronetIOException.getStatusCode(), cronetIOException.getMessage(), cronetIOException.getMessage(), cronetIOException);
                                }
                                if (e instanceof IOException) {
                                    throw e;
                                }
                                throw new IOException(e);
                            }
                        }

                        {
                            this.LIZ = callXchunk;
                        }
                    };
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.set1.liv557", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return new C19779112Kc(this.a.get(str, mapLIZIZ), true);
        }
        if (LiveAPIAbilitySettings.LIZ().LIZ() && ((LiveAPIAbilitySettings.LIZ().LJ() || LiveMultiNetworkSettings.LIZ()) && ("enable".equals(map.get("live-multi-path")) || "enable".equals(map.get("live-api-priority"))))) {
            RequestContext requestContext = new RequestContext();
            if ("enable".equals(map.get("live-multi-path")) && LiveMultiNetworkSettings.LIZIZ()) {
                requestContext.request_flag |= 536870912;
            }
            if ("enable".equals(map.get("live-api-priority")) && LiveAPIAbilitySettings.LIZ().LIZ() && LiveAPIAbilitySettings.LIZ().LJ()) {
                return new C19779112Kc(this.a.getHighestPriority(str, mapLIZIZ, requestContext), false);
            }
            return new C19779112Kc(this.a.get(str, mapLIZIZ, requestContext), false);
        }
        return new C19779112Kc(this.a.get(str, mapLIZIZ), false);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list, Boolean bool) {
        return new C19779112Kc(this.a.get(str, LIZIZ(list), bool), false);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr) {
        Map<String, String> mapLIZIZ = LIZIZ(list);
        if (LiveAPIAbilitySettings.LIZ().LIZ() && (LiveAPIAbilitySettings.LIZ().LJ() || LiveMultiNetworkSettings.LIZ())) {
            HashMap map = (HashMap) mapLIZIZ;
            if ("enable".equals(map.get("live-multi-path")) || "enable".equals(map.get("live-api-priority"))) {
                RequestContext requestContext = new RequestContext();
                if ("enable".equals(map.get("live-multi-path")) && LiveMultiNetworkSettings.LIZIZ()) {
                    requestContext.request_flag |= 536870912;
                }
                if ("enable".equals(map.get("live-api-priority")) && LiveAPIAbilitySettings.LIZ().LIZ() && LiveAPIAbilitySettings.LIZ().LJ()) {
                    return new C19779112Kc(this.a.postHighestPriority(str, new TypedByteArray(str2, bArr, new String[0]), mapLIZIZ, requestContext), false);
                }
                return new C19779112Kc(this.a.post(str, new TypedByteArray(str2, bArr, new String[0]), mapLIZIZ, requestContext), false);
            }
        }
        return new C19779112Kc(this.a.post(str, new TypedByteArray(str2, bArr, new String[0]), mapLIZIZ), false);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> downloadFile(boolean z, int i, String str, List<NameValuePair> list, Object obj) {
        return new C19779112Kc(this.a.downloadFile(z, i, str, LIZIZ(list), obj), false);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<NameValuePair> list, Object obj) {
        return new C19779112Kc(this.a.downloadFile(z, i, str, LIZIZ(list), obj), true);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr, Boolean bool) {
        return new C19779112Kc(this.a.post(str, new TypedByteArray(str2, bArr, new String[0]), LIZIZ(list), bool), false);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> uploadLargeFile(int i, String str, List<NameValuePair> list, final File file, final InterfaceC444310HNq interfaceC444310HNq) {
        final MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", new TypedFile(file) { // from class: X.0HNp
            @Override // com.bytedance.retrofit2.mime.TypedFile, com.bytedance.retrofit2.mime.TypedOutput
            public final void writeTo(OutputStream outputStream) throws IOException {
                byte[] bArr = new byte[4096];
                FileInputStream fileInputStream = new FileInputStream(super.file());
                long length = length();
                long j = 0;
                while (true) {
                    try {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 != -1) {
                            j += i2;
                            InterfaceC444310HNq interfaceC444310HNq2 = interfaceC444310HNq;
                            if (interfaceC444310HNq2 != null) {
                                interfaceC444310HNq2.onProgress(j, length);
                            }
                            outputStream.write(bArr, 0, i2);
                        } else {
                            return;
                        }
                    } finally {
                        fileInputStream.close();
                    }
                }
            }
        });
        return new C19779112Kc(this.a.postMultiPart(i, str, LIZIZ(list), new TypedOutput() { // from class: X.0nyE
            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String fileName() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String md5Stub() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final long length() {
                return multipartTypedOutput.length();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                return multipartTypedOutput.mimeType();
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final void writeTo(OutputStream outputStream) {
                multipartTypedOutput.writeTo(outputStream);
            }
        }), false);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public final InterfaceC1430280nDL<HttpResponse> uploadFile(int i, String str, List<NameValuePair> list, final String str2, final byte[] bArr, final long j, final String str3) {
        return new C19779112Kc(this.a.postMultiPart(i, str, LIZIZ(list), new TypedOutput() { // from class: X.12k6
            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String fileName() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final long length() {
                return j;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final String md5Stub() {
                return str3;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
            public final String mimeType() {
                return str2;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public final void writeTo(OutputStream outputStream) throws IOException {
                outputStream.write(bArr);
            }
        }), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1DGE registerWsChannel(android.content.Context r18, java.lang.String r19, java.util.Map<java.lang.String, java.lang.String> r20, java.util.Map<java.lang.String, java.lang.String> r21, final X.C1DG2 r22, final int r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19883012k5.registerWsChannel(android.content.Context, java.lang.String, java.util.Map, java.util.Map, X.1DG2, int, java.lang.String):X.1DGE");
    }
}
