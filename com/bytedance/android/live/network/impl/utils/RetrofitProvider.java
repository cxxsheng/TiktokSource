package com.bytedance.android.live.network.impl.utils;

import X.AbstractC1277600jF5;
import X.C0HOT;
import X.C12MW;
import X.C19784212Mb;
import X.C19784312Mc;
import X.C1GKH;
import X.C279330AqO;
import X.C461690Hwq;
import X.InterfaceC1479160oUB;
import com.GlobalProxyLancet;
import com.bytedance.android.live.IRetrofitProvider;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.MonitorTimeCostCallAdapterFactory;
import com.bytedance.android.live.network.MonitorTimeCostCallAdapterFactoryV2;
import com.bytedance.android.live.network.MonitorTimeCostRequestConverterFactory;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.live.network.PbAdapterConfig;
import com.bytedance.android.live.network.PbAnnotationCallAdapterFactory;
import com.bytedance.android.live.network.PbAnnotationCallAdapterFactoryV2;
import com.bytedance.android.live.network.PbByteArraySourceConverterFactory;
import com.bytedance.android.live.network.PbRequestCallAdapter;
import com.bytedance.android.live.network.PbRequestCallAdapterV2;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.chunk.LiveNetXChunkConverterFactory;
import com.bytedance.android.live.network.chunk.LiveNetXChunkInterceptor;
import com.bytedance.android.live.network.impl.factory.MultiTypeRequestConverterFactory;
import com.bytedance.android.live.network.impl.interceptor.ApiRequestInterceptor;
import com.bytedance.android.live.network.impl.interceptor.CoreAPIRetryInterceptor;
import com.bytedance.android.live.network.impl.interceptor.DelegateInterceptor;
import com.bytedance.android.live.network.impl.interceptor.LinkRequestInterceptor;
import com.bytedance.android.live.network.impl.interceptor.ResponseInterceptor;
import com.bytedance.android.live.network.impl.utils.RetrofitProvider;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.INTERACT_REQUEST_MONITOR_CONFIG;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes35.dex */
public class RetrofitProvider implements IRetrofitProvider {
    public static /* synthetic */ Client LIZ(Client client) {
        lambda$getRetrofitInstance$1(client);
        return client;
    }

    public static Retrofit com_bytedance_android_live_network_impl_utils_RetrofitProvider_1118226648_com_bytedance_retrofit2_Retrofit$Builder_build(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(1118226648);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    public static /* synthetic */ Client lambda$getRetrofitInstance$1(Client client) {
        return client;
    }

    public List<Interceptor> getCustomInterceptors() {
        return null;
    }

    public static List<CallAdapter.Factory> getLiveCallAdapters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MonitorTimeCostCallAdapterFactoryV2(new PbAnnotationCallAdapterFactoryV2(RxJava2CallAdapterFactory.createAsync())));
        return arrayList;
    }

    public static List<Converter.Factory> getLiveConverters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MonitorTimeCostRequestConverterFactory(new MultiTypeRequestConverterFactory(GsonConverterFactory.create(NetworkGson.INSTANCE.getInstance()))));
        arrayList.add(new PbByteArraySourceConverterFactory());
        return arrayList;
    }

    @Override // com.bytedance.android.live.IRetrofitProvider
    public Retrofit getRetrofitInstance() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(((INetworkService) ServiceManager.getService(INetworkService.class)).getHostDomain());
        return getRetrofitInstance(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.IRetrofitProvider
    public InterfaceC1479160oUB getRetrofitInstanceV2() {
        PbRequestCallAdapterV2.Companion.setSettingConfig(new PbAdapterConfig(NetworkSettingKeys.PB_REQUEST_SWITCHES.getValue(), 2, NetworkSettingKeys.PB_REQUEST_STRATEGY.getValue().booleanValue()));
        return ((IHostNetwork) ServiceManager.getService(IHostNetwork.class)).getRetrofitInstanceV2();
    }

    public static List<Interceptor> getLiveInterceptors() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ApiRequestInterceptor.LIZ());
        arrayList.add(ResponseInterceptor.LIZ());
        C1GKH _live_logsdk_config = LiveInitSettingKeys.get_LIVE_LOGSDK_CONFIG();
        if (_live_logsdk_config.LIZJ()) {
            arrayList.add(new C0HOT(_live_logsdk_config.LIZLLL()));
        }
        if (C19784212Mb.LIZ.getValue().isEnable()) {
            arrayList.add(C12MW.LIZ);
        }
        if (INTERACT_REQUEST_MONITOR_CONFIG.INSTANCE.getValue().getEnable()) {
            arrayList.add(new LinkRequestInterceptor());
        }
        Interceptor interceptorLIZ = C461690Hwq.LIZ();
        if (interceptorLIZ != null) {
            arrayList.add(interceptorLIZ);
        }
        List<Interceptor> customInterceptors = new RetrofitProvider().getCustomInterceptors();
        if (customInterceptors != null) {
            Iterator it = new ArrayList(customInterceptors).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    arrayList.add(next);
                }
            }
        }
        arrayList.add(new DelegateInterceptor());
        return arrayList;
    }

    public Retrofit getRetrofitInstance(String str) {
        return getRetrofitInstance(str, true);
    }

    private void appendRealtimeSignalInterceptor(Retrofit.Builder builder) {
        IUserRealtimeSignalFeature iUserRealtimeSignalFeature;
        SettingKey<C19784312Mc> settingKey = LiveConfigSettingKeys.LIVE_REAL_TIME_SIGNAL_CONFIG_SETTING_KEY;
        if (settingKey.getValue().LIZIZ() && (iUserRealtimeSignalFeature = (IUserRealtimeSignalFeature) ServiceManager.getService(IUserRealtimeSignalFeature.class)) != null) {
            builder.addInterceptor(iUserRealtimeSignalFeature.getFeedApiInterceptor());
            if (settingKey.getValue().LIZ()) {
                builder.addInterceptor(iUserRealtimeSignalFeature.getDislikeInterceptor());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SsCall lambda$getRetrofitInstance$0(final IHostNetwork iHostNetwork, final Request request) {
        return new AbstractC1277600jF5() { // from class: X.12Mf
            public InterfaceC1430280nDL a;

            @Override // com.bytedance.retrofit2.client.SsCall
            public final Request getRequest() {
                return request;
            }

            @Override // com.bytedance.retrofit2.client.SsCall
            public final void cancel() {
                InterfaceC1430280nDL interfaceC1430280nDL = this.a;
                if (interfaceC1430280nDL != null) {
                    try {
                        interfaceC1430280nDL.cancel();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.ut.RetrofitProvider$1", "can1", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x02e1  */
            /* JADX WARN: Removed duplicated region for block: B:103:0x02f4  */
            /* JADX WARN: Removed duplicated region for block: B:104:0x0330  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x0379  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x038f  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0127  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0153  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x01a1  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x0297  */
            @Override // com.bytedance.retrofit2.client.SsCall
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.retrofit2.client.Response execute() throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 938
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19784612Mf.execute():com.bytedance.retrofit2.client.Response");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.12MX] */
    public Retrofit getRetrofitInstance(String str, boolean z) {
        Interceptor sandboxInterceptor;
        final IHostNetwork iHostNetwork = (IHostNetwork) ServiceManager.getService(INetworkService.class);
        final ?? r5 = new Client() { // from class: X.12MX
            @Override // com.bytedance.retrofit2.client.Client
            public final SsCall newSsCall(Request request) {
                return this.LIZ.lambda$getRetrofitInstance$0(iHostNetwork, request);
            }
        };
        PbRequestCallAdapter.Companion.setSettingConfig(new PbAdapterConfig(NetworkSettingKeys.PB_REQUEST_SWITCHES.getValue(), 2, NetworkSettingKeys.PB_REQUEST_STRATEGY.getValue().booleanValue()));
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.setEndpoint(str);
        builder.client(new Client.Provider() { // from class: X.12MY
            @Override // com.bytedance.retrofit2.client.Client.Provider
            public final Client get() {
                Client client = r5;
                RetrofitProvider.LIZ(client);
                return client;
            }
        });
        builder.addCallAdapterFactory(new MonitorTimeCostCallAdapterFactory(new PbAnnotationCallAdapterFactory(RxJava2CallAdapterFactory.createAsync())));
        builder.addConverterFactory(new PbByteArraySourceConverterFactory());
        builder.addConverterFactory(new MonitorTimeCostRequestConverterFactory(new LiveNetXChunkConverterFactory(new MultiTypeRequestConverterFactory(GsonConverterFactory.create(NetworkGson.INSTANCE.getInstance())))));
        if (z) {
            builder.addInterceptor(ApiRequestInterceptor.LIZ());
        }
        builder.addInterceptor(ResponseInterceptor.LIZ());
        builder.httpExecutor(new SsHttpExecutor());
        C1GKH _live_logsdk_config = LiveInitSettingKeys.get_LIVE_LOGSDK_CONFIG();
        if (_live_logsdk_config.LIZJ()) {
            builder.addInterceptor(new C0HOT(_live_logsdk_config.LIZLLL()));
        }
        if (C19784212Mb.LIZ.getValue().isEnable()) {
            builder.addInterceptor(C12MW.LIZ);
        }
        if (C279330AqO.LIZ.getValue().getEnableRetry()) {
            builder.addInterceptor(CoreAPIRetryInterceptor.a);
        }
        builder.addInterceptor(new LiveNetXChunkInterceptor());
        if (INTERACT_REQUEST_MONITOR_CONFIG.INSTANCE.getValue().getEnable()) {
            builder.addInterceptor(new LinkRequestInterceptor());
        }
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null && iHostContext.hasSandboxRecord() && (sandboxInterceptor = iHostContext.getSandboxInterceptor()) != null) {
            builder.addInterceptor(sandboxInterceptor);
        }
        List<Interceptor> customInterceptors = getCustomInterceptors();
        if (customInterceptors != null) {
            Iterator it = new ArrayList(customInterceptors).iterator();
            while (it.hasNext()) {
                Interceptor interceptor = (Interceptor) it.next();
                if (interceptor != null) {
                    builder.addInterceptor(interceptor);
                }
            }
        }
        return com_bytedance_android_live_network_impl_utils_RetrofitProvider_1118226648_com_bytedance_retrofit2_Retrofit$Builder_build(builder);
    }
}
