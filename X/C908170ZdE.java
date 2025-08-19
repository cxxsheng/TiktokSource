package X;

import android.content.Context;
import com.bytedance.android.live.core.utils.rxutils.StreamDataUtil;
import com.bytedance.android.livesdkapi.host.HostDataKey;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import com.bytedance.applog.AppLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.android.ManifestData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908170ZdE extends DefaultPlayerBaseHostService {
    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String appName() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String appRegion() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int audienceCount() {
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String currentUserId() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final float deviceScore() {
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final long dnsDelayLoadTime(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final C0ZNX getColorWeakModelEffectInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, Double> getCpuRateAndSpeed(Context appContext, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int getDalvikPss(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String getGeckoRootDirPath() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, Long> getPssInfo(boolean z, boolean z2) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T getSettingsValueForKey(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int loadLibrary(String shortName) {
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T onGetConfig(T t2) {
        return t2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void postRxBusEvent(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void reportDataToDiagnoseDataManager(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String tobLicenseDir() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void traceLog(C907920Zcp traceLogData) {
        Intrinsics.checkNotNullParameter(traceLogData, "traceLogData");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void updateSetting() {
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean isLocalTest() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final ILivePlayerALogger alog() {
        return new ILivePlayerALogger() { // from class: X.0a5M
            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void d(String tag, String str) {
                InterfaceC925620a5N aLogService;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null && (aLogService = interfaceC925600a5L.getALogService()) != null) {
                    aLogService.d(tag, str);
                }
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void e(String tag, String str) {
                InterfaceC925620a5N aLogService;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null && (aLogService = interfaceC925600a5L.getALogService()) != null) {
                    aLogService.e(tag, str);
                }
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void i(String tag, String str) {
                InterfaceC925620a5N aLogService;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null && (aLogService = interfaceC925600a5L.getALogService()) != null) {
                    aLogService.i(tag, str);
                }
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
            public final void w(String tag, String str) {
                InterfaceC925620a5N aLogService;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null && (aLogService = interfaceC925600a5L.getALogService()) != null) {
                    aLogService.w(tag, str);
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int appId() {
        return DeviceRegisterManager.getAppId();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String channel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Context context() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T extends C07W2> HashMap<Class<T>, T> getBusiness() {
        return new HashMap<>();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final ILivePlayerNetwork livePlayerNetwork() {
        return new ILivePlayerNetwork() { // from class: X.0a5Q
            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
            public final String apiHost() {
                return "aweme.snssdk.com";
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
            public final ILivePlayerApi createLivePlayerAPI() {
                InterfaceC925660a5R networkService;
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null && (networkService = interfaceC925600a5L.getNetworkService()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(Live.getLiveDomain());
                    ILivePlayerApi iLivePlayerApi = (ILivePlayerApi) networkService.LIZ(ILivePlayerApi.class, StringBuilderCache.release(sb));
                    if (iLivePlayerApi != null) {
                        return iLivePlayerApi;
                    }
                }
                IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append(Live.getLiveDomain());
                Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb2)).create(ILivePlayerApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                return (ILivePlayerApi) objCreate;
            }

            @Override // com.bytedance.android.livesdkapi.host.ILivePlayerNetwork
            public final <T> T createAPIByClass(Class<T> cls) {
                InterfaceC925660a5R networkService;
                Intrinsics.checkNotNullParameter(cls, "cls");
                Lazy lazy = ServiceCache.LIZ;
                InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
                if (interfaceC925600a5L != null && (networkService = interfaceC925600a5L.getNetworkService()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(Live.getLiveDomain());
                    T t2 = (T) networkService.LIZ(cls, StringBuilderCache.release(sb));
                    if (t2 != null) {
                        return t2;
                    }
                }
                IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append(Live.getLiveDomain());
                return (T) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb2)).create(cls);
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, String> nqeParams() {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String appLogServerDeviceID() {
        String did = AppLog.getDid();
        if (did == null) {
            return "";
        }
        return did;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor] */
    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final LivePlayerHostFlavor hostFlavor() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = LivePlayerHostFlavor.DOU_YIN;
        }
        return (LivePlayerHostFlavor) callScope.getCallResult().value;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int updateVersionCode() {
        try {
            return ManifestData.getInt(context(), "UPDATE_VERSION_CODE");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.im.pla10.liv702", "updateVersionCode", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Object getHostData(HostDataKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new Object();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final JSONObject getStreamDataJsonObject(String streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        boolean z = C172500ee.LIZ;
        if (C172500ee.LIZ) {
            return StreamDataUtil.INSTANCE.getStreamDataObject(streamData);
        }
        return super.getStreamDataJsonObject(streamData);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void slardarLog(String tag, JSONObject info) {
        InterfaceC936920aNb liveMonitorService;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && (liveMonitorService = interfaceC925600a5L.getLiveMonitorService()) != null) {
            liveMonitorService.monitorCommonLog(tag, info);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService, com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void teaLog(String eventName, Map<String, String> params) {
        C04O2 liveAppLogService;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && (liveAppLogService = interfaceC925600a5L.getLiveAppLogService()) != null) {
            if (!TypeIntrinsics.isMutableMap(params)) {
                params = null;
            }
            liveAppLogService.logV3(eventName, params);
        }
    }
}
