package com.bytedance.android.live.network.impl;

import X.AbstractC212611182c;
import X.C07WH;
import X.C1485980ofB;
import X.C1486000ofD;
import X.C1486020ofF;
import X.C1DG2;
import X.C1DGE;
import X.C21248617yr;
import X.InterfaceC1430280nDL;
import X.InterfaceC1479160oUB;
import X.InterfaceC21248817yt;
import X.InterfaceC444310HNq;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.core.launch.SDKLauncher;
import com.bytedance.android.live.initialize.LiveWTO;
import com.bytedance.android.live.network.ICommonParamsInterceptor;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.impl.interceptor.ResponseInterceptor;
import com.bytedance.android.live.network.impl.utils.NetworkGson;
import com.bytedance.android.live.network.impl.utils.NinePatchUtil;
import com.bytedance.android.live.network.impl.utils.RetrofitProvider;
import com.bytedance.android.live.network.impl.utils.UplinkGson;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.LiveSdkInitHelper;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IHostNetworkForSaas;
import com.bytedance.android.livesdk.config.LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class NetWorkService implements INetworkService {
    public Runnable ensureProtoDecodersInjectedRunnable;
    public Runnable feedProtoInjectedRunnable;
    public ICommonParamsInterceptor mCommonParamsInterceptor;
    public IHostNetwork mIHostNetwork;
    public final Map<Class, IProtoDecoder> protoDecoderMap = new ConcurrentHashMap();

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetworkForSaas
    public final /* synthetic */ List getBdTicketParams(String str, String str2) {
        return IHostNetworkForSaas.CC.$default$getBdTicketParams(this, str, str2);
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public String getHostDomain() {
        return this.mIHostNetwork.getHostDomain();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InterfaceC1479160oUB getRetrofitInstanceV2() {
        return this.mIHostNetwork.getRetrofitInstanceV2();
    }

    @Override // com.bytedance.android.live.network.api.IMiddlewareNetworkService
    public Gson provideNetworkGson() {
        return NetworkGson.INSTANCE.getInstance();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public Map<String, String> getCommonParams() {
        Map<String, String> commonParams = this.mIHostNetwork.getCommonParams();
        ICommonParamsInterceptor iCommonParamsInterceptor = this.mCommonParamsInterceptor;
        if (iCommonParamsInterceptor != null) {
            iCommonParamsInterceptor.putCommonParams(commonParams);
        }
        return commonParams;
    }

    @Override // com.bytedance.android.live.network.api.IMiddlewareNetworkService
    public Gson provideUploadLinkGson() {
        Object value = UplinkGson.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    private void initModelX() {
        C21248617yr.LIZJ = new InterfaceC21248817yt() { // from class: X.0ofE
            @Override // X.InterfaceC21248817yt
            public final void error(String str) {
            }
        };
        C1486020ofF c1486020ofF = C21248617yr.LIZLLL;
        Boolean value = NetworkSettingKeys.OPT_FLEX_MODEL_REFLECTIVE_DATA_NODE_TO_JSON_OBJECT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c1486020ofF.LIZ = value.booleanValue();
    }

    @Override // com.bytedance.android.live.network.api.INetworkService
    public void ensureFeedProtoInjected(Runnable runnable) {
        this.feedProtoInjectedRunnable = runnable;
    }

    @Override // com.bytedance.android.live.network.api.INetworkService
    public void setEnsureProtoDecodersInjected(Runnable runnable) {
        this.ensureProtoDecodersInjectedRunnable = runnable;
    }

    public static class FlexDecoderImpl<T> implements IProtoDecoder<T> {
        public final Class<T> type;

        public FlexDecoderImpl(Class<T> cls) {
            this.type = cls;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader protoReader) {
            return (T) C21248617yr.LIZIZ(protoReader, this.type);
        }
    }

    public static class ModelXDecoderImpl<T> implements IProtoDecoder<T> {
        public final Constructor<T> constructor;

        public ModelXDecoderImpl(Constructor<T> constructor) {
            this.constructor = constructor;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader protoReader) {
            return this.constructor.newInstance(protoReader);
        }
    }

    public static class ModelXDecoderImplV2<T> implements IProtoDecoder<T> {
        public final Class<T> type;

        public ModelXDecoderImplV2(Class<T> cls) {
            this.type = cls;
        }

        @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
        public T decode(ProtoReader protoReader) {
            return (T) C21248617yr.LIZIZ(protoReader, this.type);
        }
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.live.network.api.IMiddlewareNetworkService
    public void injectProtoDecoders(Map<Class, IProtoDecoder> map) {
        this.protoDecoderMap.putAll(map);
    }

    private <T> ModelXDecoderImplV2<T> loadModelXDecoderV2(Class<T> cls) {
        ModelXDecoderImplV2<T> modelXDecoderImplV2 = new ModelXDecoderImplV2<>(cls);
        this.protoDecoderMap.put(cls, modelXDecoderImplV2);
        return modelXDecoderImplV2;
    }

    @Override // com.bytedance.android.live.network.api.IMiddlewareNetworkService
    public <T> IProtoDecoder<T> getProtoDecoder(Class<T> cls) {
        IProtoDecoder<T> protoDecoder = getProtoDecoder(cls, false);
        if (protoDecoder != null) {
            return protoDecoder;
        }
        return null;
    }

    @Override // com.bytedance.android.live.network.api.INetworkService
    public void putCommonParams(Map<String, String> map) {
        new C1485980ofB().putCommonParams(map);
    }

    private <T> FlexDecoderImpl<T> tryLoadFlexModelDecoder(Class<T> cls) {
        if (!FlexModel.class.isAssignableFrom(cls)) {
            return null;
        }
        FlexDecoderImpl<T> flexDecoderImpl = new FlexDecoderImpl<>(cls);
        this.protoDecoderMap.put(cls, flexDecoderImpl);
        return flexDecoderImpl;
    }

    public NetWorkService(IHostNetwork iHostNetwork) {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.getClass();
        if (LiveInitAssistant.LJII.LIZIZ) {
            initNetWork(iHostNetwork);
        } else {
            if ((!liveInitAssistant.optimizeConfig().LIZ() || ServiceManager.LIZ(INetworkService.class) != null) && ServiceManager.getService(INetworkService.class) != null) {
                return;
            }
            initNetWork(iHostNetwork);
        }
    }

    private void initNetWork(IHostNetwork iHostNetwork) {
        LiveClient.setRetrofitProvider(new RetrofitProvider());
        this.mIHostNetwork = iHostNetwork;
        this.mCommonParamsInterceptor = new C1485980ofB();
        initModelX();
        ServiceManager.registerService(IHostNetwork.class, this);
        ServiceManager.registerService(INetworkService.class, this);
        ServiceManager.registerService(IMiddlewareNetworkService.class, this);
    }

    private <T> ModelXDecoderImpl<T> tryLoadModelXProtobufConstructor(Class<T> cls) {
        if (C07WH.class.isAssignableFrom(cls)) {
            try {
                ModelXDecoderImpl<T> modelXDecoderImpl = new ModelXDecoderImpl<>(cls.getConstructor(ProtoReader.class));
                this.protoDecoderMap.put(cls, modelXDecoderImpl);
                return modelXDecoderImpl;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.NetWorkService", "trlomodxpro15con32", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list) {
        ICommonParamsInterceptor iCommonParamsInterceptor = this.mCommonParamsInterceptor;
        if (iCommonParamsInterceptor != null) {
            ICommonParamsInterceptor.HttpRequest httpRequestIntercept = this.mCommonParamsInterceptor.intercept(new ICommonParamsInterceptor.HttpRequest(iCommonParamsInterceptor.interceptForRoom(true, str, "", null), list));
            return this.mIHostNetwork.get(httpRequestIntercept.getUrl(), httpRequestIntercept.getHeaders());
        }
        return this.mIHostNetwork.get(str, list);
    }

    private <T> IProtoDecoder<T> getProtoDecoder(Class<T> cls, boolean z) {
        Runnable runnable;
        LiveWTO liveWTO = LiveWTO.INSTANCE;
        liveWTO.ensureTaskReady(29);
        liveWTO.ensureTaskReady(7);
        if (LiveSdkInitHelper.isEnableLauncherOpt()) {
            LiveInitAssistant.INSTANCE.getClass();
            if (!LiveInitAssistant.LJII.LIZIZ) {
                SDKLauncher sDKLauncher = C1486000ofD.LIZ;
                if (!sDKLauncher.LJI) {
                    synchronized (sDKLauncher) {
                        if (!sDKLauncher.LJI) {
                            if (sDKLauncher.LJ == null) {
                                sDKLauncher.LJ = sDKLauncher.LIZ();
                            }
                            sDKLauncher.LIZLLL();
                            if (!sDKLauncher.LJI) {
                                sDKLauncher.LIZJ();
                            }
                        }
                    }
                }
            }
            Runnable runnable2 = this.ensureProtoDecodersInjectedRunnable;
            if ((LiveSdkInitHelper.isInjectWithServiceInit() || LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT.INSTANCE.getValue().booleanValue()) && runnable2 != null) {
                runnable2.run();
                this.ensureProtoDecodersInjectedRunnable = null;
            }
        }
        if (LiveSdkInitHelper.isEnableFeedOpt() && (runnable = this.feedProtoInjectedRunnable) != null) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZ("ttlive_init", "feedProtoInjectedRunnable: run");
            runnable.run();
            this.feedProtoInjectedRunnable = null;
        }
        IProtoDecoder<T> iProtoDecoder = this.protoDecoderMap.get(cls);
        if (iProtoDecoder != null && (!z || !(iProtoDecoder instanceof FlexDecoderImpl))) {
            return iProtoDecoder;
        }
        if (C21248617yr.LIZ(cls)) {
            return loadModelXDecoderV2(cls);
        }
        ModelXDecoderImpl<T> modelXDecoderImplTryLoadModelXProtobufConstructor = tryLoadModelXProtobufConstructor(cls);
        if (modelXDecoderImplTryLoadModelXProtobufConstructor != null) {
            return modelXDecoderImplTryLoadModelXProtobufConstructor;
        }
        if (z) {
            return null;
        }
        return tryLoadFlexModelDecoder(cls);
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InterfaceC1430280nDL<HttpResponse> get(String str, List<NameValuePair> list, Boolean bool) {
        return this.mIHostNetwork.get(str, list, bool);
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.live.network.api.IMiddlewareNetworkService
    public void loadNinePatchDrawable(IImageModel iImageModel, View view, boolean z, Runnable runnable) {
        NinePatchUtil.LIZ(iImageModel, view, z, runnable);
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr) {
        ICommonParamsInterceptor iCommonParamsInterceptor = this.mCommonParamsInterceptor;
        if (iCommonParamsInterceptor != null) {
            ICommonParamsInterceptor.HttpRequest httpRequestIntercept = this.mCommonParamsInterceptor.intercept(new ICommonParamsInterceptor.HttpRequest(iCommonParamsInterceptor.interceptForRoom(false, str, str2, bArr), list));
            return this.mIHostNetwork.post(httpRequestIntercept.getUrl(), httpRequestIntercept.getHeaders(), str2, bArr);
        }
        return this.mIHostNetwork.post(str, list, str2, bArr);
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InterfaceC1430280nDL<HttpResponse> post(String str, List<NameValuePair> list, String str2, byte[] bArr, Boolean bool) {
        return this.mIHostNetwork.post(str, list, str2, bArr, bool);
    }

    @Override // com.bytedance.android.live.network.api.IMiddlewareNetworkService
    public void interceptResponseBody(String str, Object obj, String str2, String str3, String str4) {
        if (ResponseInterceptor.LIZ() != null) {
            ResponseInterceptor.LIZ().LJ(str, obj, str2, str3, str4, null);
        }
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InterfaceC1430280nDL<HttpResponse> downloadFile(boolean z, int i, String str, List<NameValuePair> list, Object obj) {
        ICommonParamsInterceptor iCommonParamsInterceptor = this.mCommonParamsInterceptor;
        if (iCommonParamsInterceptor != null) {
            ICommonParamsInterceptor.HttpRequest httpRequestIntercept = iCommonParamsInterceptor.intercept(new ICommonParamsInterceptor.HttpRequest(str, list));
            return this.mIHostNetwork.downloadFile(z, i, httpRequestIntercept.getUrl(), httpRequestIntercept.getHeaders(), obj);
        }
        return this.mIHostNetwork.downloadFile(z, i, str, list, obj);
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public InterfaceC1430280nDL<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<NameValuePair> list, Object obj) {
        ICommonParamsInterceptor iCommonParamsInterceptor = this.mCommonParamsInterceptor;
        if (iCommonParamsInterceptor != null) {
            ICommonParamsInterceptor.HttpRequest httpRequestIntercept = iCommonParamsInterceptor.intercept(new ICommonParamsInterceptor.HttpRequest(str, list));
            return this.mIHostNetwork.downloadFileStreaming(z, i, httpRequestIntercept.getUrl(), httpRequestIntercept.getHeaders(), obj);
        }
        return this.mIHostNetwork.downloadFileStreaming(z, i, str, list, obj);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InterfaceC1430280nDL<HttpResponse> uploadLargeFile(int i, String str, List<NameValuePair> list, File file, InterfaceC444310HNq interfaceC444310HNq) {
        ICommonParamsInterceptor iCommonParamsInterceptor = this.mCommonParamsInterceptor;
        if (iCommonParamsInterceptor != null) {
            ICommonParamsInterceptor.HttpRequest httpRequestIntercept = iCommonParamsInterceptor.intercept(new ICommonParamsInterceptor.HttpRequest(str, list));
            return this.mIHostNetwork.uploadLargeFile(i, httpRequestIntercept.getUrl(), httpRequestIntercept.getHeaders(), file, interfaceC444310HNq);
        }
        return this.mIHostNetwork.uploadLargeFile(i, str, list, file, interfaceC444310HNq);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork, com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork
    public C1DGE registerWsChannel(Context context, String str, Map<String, String> map, Map<String, String> map2, C1DG2 c1dg2, int i, String str2) {
        return this.mIHostNetwork.registerWsChannel(context, str, map, map2, c1dg2, i, str2);
    }

    @Override // com.bytedance.android.live.network.api.INetworkService, com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InterfaceC1430280nDL<HttpResponse> uploadFile(int i, String str, List<NameValuePair> list, String str2, byte[] bArr, long j, String str3) {
        ICommonParamsInterceptor iCommonParamsInterceptor = this.mCommonParamsInterceptor;
        if (iCommonParamsInterceptor != null) {
            ICommonParamsInterceptor.HttpRequest httpRequestIntercept = iCommonParamsInterceptor.intercept(new ICommonParamsInterceptor.HttpRequest(str, list));
            return this.mIHostNetwork.uploadFile(i, httpRequestIntercept.getUrl(), httpRequestIntercept.getHeaders(), str2, bArr, j, str3);
        }
        return this.mIHostNetwork.uploadFile(i, str, list, str2, bArr, j, str3);
    }
}
