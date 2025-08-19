package com.bytedance.android.live.platformplayer.init;

import X.C04O6;
import X.C04O9;
import X.C04QF;
import X.C04YG;
import X.C07V2;
import X.C07W1;
import X.C07W2;
import X.C0QJF;
import X.C0UID;
import X.C0ZNX;
import X.C0ZZ9;
import X.C1135404Pl;
import X.C1486130ofQ;
import X.C1536950pzO;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1HMV;
import X.C2237351Cao;
import X.C277910Ao6;
import X.C277980AoD;
import X.C280530AsK;
import X.C440130H7o;
import X.C442780HHt;
import X.C8154030j;
import X.C902630ZMk;
import X.C904910ZVe;
import X.C906540Zab;
import X.C907650ZcO;
import X.C907920Zcp;
import X.C908210ZdI;
import X.C908230ZdK;
import X.C908310ZdS;
import X.C908340ZdV;
import X.C914880Zo3;
import X.C915110ZoQ;
import X.C929660aBt;
import X.C929670aBu;
import X.C936220aMT;
import X.C936910aNa;
import X.C936980aNh;
import X.C937180aO1;
import X.C937190aO2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC908260ZdN;
import X.InterfaceC919900Zw9;
import X.InterfaceC940870aTy;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.rxutils.StreamDataUtil;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.ENABLE_LIVE_IO;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.host.HostDataKey;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor;
import com.bytedance.android.livesdkapi.model.PlayerApplogConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.model.SettingsExtraInfo;
import com.bytedance.android.livesdkapi.performance.IPowerPerfManager;
import com.bytedance.android.livesdkapi.service.IDiagnoseDataManager;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.common.applog.AppLog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerHostServiceImpl implements ILivePlayerHostService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(393));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(392));

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String appName() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String appRegion() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T getConfig(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String tobLicenseDir() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void updateSetting() {
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final float deviceScore() {
        return DeviceScoreHelper.getScore(false);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean isFoldScreen() {
        return FoldScreenUtils.LJFF();
    }

    public final LivePlayerBaseHostService LIZ() {
        return (LivePlayerBaseHostService) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int appId() {
        LIZ().getClass();
        return AppLog.getAppId();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String appLogServerDeviceID() {
        LIZ().getClass();
        String serverDeviceId = AppLog.getServerDeviceId();
        if (serverDeviceId == null) {
            return "";
        }
        return serverDeviceId;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void doJatoBigCore() {
        IPowerPerfManager iPowerPerfManager = (IPowerPerfManager) ServiceManager.getService(IPowerPerfManager.class);
        if (iPowerPerfManager != null) {
            iPowerPerfManager.doJatoBigCore();
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void doJatoRestCore() {
        IPowerPerfManager iPowerPerfManager = (IPowerPerfManager) ServiceManager.getService(IPowerPerfManager.class);
        if (iPowerPerfManager != null) {
            iPowerPerfManager.doJatoRestCore();
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean isLocalTest() {
        LIZ().getClass();
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean isPad() {
        LIZ().getClass();
        return PadConfigUtils.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final ILivePlayerNetwork livePlayerNetwork() {
        return (C908340ZdV) LIZ().LIZJ.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final ILivePlayerALogger alog() {
        C915110ZoQ c915110ZoQ = C915110ZoQ.LIZ;
        if (!C915110ZoQ.LIZLLL.LIZ()) {
            return (C936220aMT) LIZ().LIZIZ.getValue();
        }
        return c915110ZoQ;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String channel() {
        LIZ().getClass();
        String channel = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
        return channel;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Context context() {
        Context context;
        LIZ().getClass();
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (context = iMiddleWareHostContext.context()) != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String currentUserId() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        LIZ().getClass();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            return "";
        }
        return currentUserIdStr;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean enableLiveIO() {
        LIZ().getClass();
        Integer value = ENABLE_LIVE_IO.INSTANCE.getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final C0ZNX getColorWeakModelEffectInfo() {
        LIZ().getClass();
        IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
        if (iMiddlewareHostAction != null) {
            return iMiddlewareHostAction.getColorWeakModelEffectInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean isFreeFlow() {
        InterfaceC940870aTy interfaceC940870aTyConfig;
        C1HMV c1hmvLJJLIIIJLLLLLLLZ;
        LIZ().getClass();
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (interfaceC940870aTyConfig = c1486130ofQ.config()) != null && (c1hmvLJJLIIIJLLLLLLLZ = interfaceC940870aTyConfig.LJJLIIIJLLLLLLLZ()) != null) {
            return c1hmvLJJLIIIJLLLLLLLZ.LIZIZ();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, String> nqeParams() {
        Map<String, String> nQEParams;
        LIZ().getClass();
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp == null || (nQEParams = iMiddlewareHostApp.getNQEParams()) == null) {
            return new HashMap();
        }
        return nQEParams;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int updateVersionCode() {
        LIZ().getClass();
        return ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUpdateVersionCode();
    }

    public LivePlayerHostServiceImpl() {
        new HashMap();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int audienceCount() {
        InterfaceC1591810rPs roomDataContext;
        DataCenter dataCenter;
        Integer num;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (dataCenter = roomDataContext.getDataCenter()) != null && (num = (Integer) dataCenter.get("data_member_count")) != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T extends C07W2> HashMap<Class<T>, T> getBusiness() {
        if (C1135404Pl.LIZ.getValue().getFixPaidLifeCycleError()) {
            HashMap<Class<T>, T> map = new HashMap<>();
            map.put(C07V2.class, new C07W1());
            return map;
        }
        HashMap<Class<T>, T> map2 = new HashMap<>();
        map2.put(C07V2.class, new C07W1());
        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type java.util.HashMap<java.lang.Class<T of com.bytedance.android.live.platformplayer.init.LivePlayerHostServiceImpl.getBusiness>, T of com.bytedance.android.live.platformplayer.init.LivePlayerHostServiceImpl.getBusiness>");
        return map2;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String getGeckoRootDirPath() {
        Object objCreateFailure;
        try {
            objCreateFailure = LIZIZ(C1536950pzO.LIZJ());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.ini.liv702", "ggecroodirpat", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = LIZIZ("");
        }
        return (String) objCreateFailure;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.bytedance.android.livesdkapi.model.LivePlayerHostFlavor] */
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final LivePlayerHostFlavor hostFlavor() {
        LIZ().getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = LivePlayerHostFlavor.DOU_YIN;
        }
        return (LivePlayerHostFlavor) callScope.getCallResult().value;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final boolean shouldResetVrEnable() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        List<? extends IVSCameraInfo> cameraInfos;
        IBaseStreamUrl streamUrl;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (room = roomDataContext.getRoom()) == null || (value = room.getValue()) == null || !RoomKt.LIZ(value)) {
            return false;
        }
        IBaseStreamUrl streamUrl2 = value.getStreamUrl();
        if (streamUrl2 != null && streamUrl2.getVrType() == 1) {
            return true;
        }
        IBaseStreamUrl streamUrl3 = value.getStreamUrl();
        if (streamUrl3 != null && streamUrl3.getVrType() == 2) {
            return true;
        }
        IEpisodeExtraInfo episodeComponentData = value.getEpisodeComponentData();
        if (episodeComponentData == null || (cameraInfos = episodeComponentData.getCameraInfos()) == null) {
            return false;
        }
        for (Object obj : cameraInfos) {
            IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) obj;
            IBaseStreamUrl streamUrl4 = iVSCameraInfo.getStreamUrl();
            if ((streamUrl4 != null && streamUrl4.getVrType() == 1) || ((streamUrl = iVSCameraInfo.getStreamUrl()) != null && streamUrl.getVrType() == 2)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void doJatoBoostCpu(long j) {
        IPowerPerfManager iPowerPerfManager = (IPowerPerfManager) ServiceManager.getService(IPowerPerfManager.class);
        if (iPowerPerfManager != null) {
            iPowerPerfManager.doJatoBoostCpu(j);
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final JSONObject getStreamDataJsonObject(String streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        return StreamDataUtil.INSTANCE.getStreamDataObject(streamData);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void postRxBusEvent(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        RxBus.LIZJ().LIZ(any);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final JSONObject readSeiJsonCache(String seiJsonString) {
        Intrinsics.checkNotNullParameter(seiJsonString, "seiJsonString");
        return LiveSeiUtil.INSTANCE.readSeiCache(seiJsonString);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int loadLibrary(String shortName) {
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        InterfaceC908260ZdN interfaceC908260ZdN = (InterfaceC908260ZdN) ServiceManager.getService(InterfaceC908260ZdN.class);
        if (interfaceC908260ZdN != null) {
            return interfaceC908260ZdN.loadLibrary(shortName);
        }
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final long dnsDelayLoadTime(String apiName) {
        Long delayTimeDirect;
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        LIZ().getClass();
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (delayTimeDirect = iMiddlewareHostApp.getDelayTimeDirect(apiName)) != null) {
            return delayTimeDirect.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final int getDalvikPss(Context context) {
        Long l;
        Intrinsics.checkNotNullParameter(context, "context");
        C908310ZdS c908310ZdS = (C908310ZdS) this.LIZ.getValue();
        c908310ZdS.getClass();
        Map<String, Long> mapLIZ = c908310ZdS.LIZ(false, false);
        if (mapLIZ == null || (l = mapLIZ.get("mem_pss_dalvik")) == null) {
            return 0;
        }
        return (int) l.longValue();
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Object getHostData(HostDataKey key) throws NumberFormatException {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        if (C0UID.LIZ[key.ordinal()] == 1) {
            Map<String, String> nQEParams = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getNQEParams();
            if (nQEParams != null && (str = nQEParams.get("net_effective_connection_type")) != null) {
                i = Integer.parseInt(str);
            } else {
                i = -1;
            }
            return Integer.valueOf(i);
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (r4 == null) goto L10;
     */
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getEffectModelFilePath(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "modelName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0ZdL r0 = X.C908240ZdL.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0ZdM r0 = (X.C908250ZdM) r0
            boolean r1 = r0.LIZIZ()
            r0 = 0
            if (r1 == 0) goto L2d
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0ZdO> r1 = com.bytedance.android.livesdk.player.effect.LivePlayerEffectModelProvider.LIZJ
            java.lang.Object r4 = r1.get(r6)
            X.0ZdO r4 = (X.C908270ZdO) r4
            if (r4 == 0) goto L22
            int r1 = r4.LIZ
            if (r1 != 0) goto L2e
        L22:
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r6)
            java.lang.String r1 = "getModel"
            com.bytedance.android.livesdk.player.effect.LivePlayerEffectModelProvider.LIZ(r1, r2)
            if (r4 != 0) goto L2e
        L2d:
            return r0
        L2e:
            kotlin.Pair r3 = new kotlin.Pair
            int r1 = r4.LIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.String r1 = r4.LIZIZ
            r3.<init>(r2, r1)
            java.lang.Object r1 = r3.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != 0) goto L48
            return r0
        L48:
            java.lang.Object r0 = r3.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.init.LivePlayerHostServiceImpl.getEffectModelFilePath(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void reportDataToDiagnoseDataManager(JSONObject data) throws JSONException {
        IDiagnoseDataManager iDiagnoseDataManager;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!new SSettingKey<Boolean>() { // from class: X.0OkL
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && (iDiagnoseDataManager = (IDiagnoseDataManager) ServiceManager.getService(IDiagnoseDataManager.class)) != null && iDiagnoseDataManager.isInit()) {
            String strOptString = data.optString("event_key");
            if (TextUtils.equals(strOptString, "playing") || TextUtils.equals(strOptString, "render_stall") || TextUtils.equals(strOptString, "stall")) {
                data.put("diagnoseDataType", 2);
                iDiagnoseDataManager.addDiagnoseData(data);
            }
        }
    }

    public final String LIZIZ(String str) {
        Context context;
        Context applicationContext;
        String strRelease = str;
        LIZ().getClass();
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (context = iMiddleWareHostContext.context()) != null && (applicationContext = context.getApplicationContext()) != null) {
            if (strRelease.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath());
                sb.append(File.separator);
                sb.append("offlineX/");
                strRelease = StringBuilderCache.release(sb);
            }
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, separator, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(separator);
                strRelease = StringBuilderCache.release(sb2);
            }
            String packageName = applicationContext.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strRelease, packageName, 0, false, 6, (Object) null);
            if (iIndexOf$default >= 1) {
                if (iIndexOf$default < strRelease.length()) {
                    String strSubstring = strRelease.substring(iIndexOf$default - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
                return strRelease;
            }
            if (strRelease != null) {
                return strRelease;
            }
            return "";
        }
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void traceLog(C907920Zcp traceLogData) {
        String strOptString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(traceLogData, "traceLogData");
        LIZ().getClass();
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(traceLogData.LIZ, traceLogData.LIZIZ);
        c929660aBtLIZ.LJ = "webcast_client_ttliveplayer";
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        IMiddleWareHostContext iMiddleWareHostContext = null;
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null && C280530AsK.LIZIZ(currentUserIdStr)) {
            c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
        }
        String str = traceLogData.LIZJ;
        if (str.length() > 0) {
            c929660aBtLIZ.LJI = str;
        }
        Map<String, Object> map = traceLogData.LIZLLL;
        if (map != null) {
            c929660aBtLIZ.LJIIJJI = map;
        }
        C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
        JSONObject jSONObject = traceLogData.LJ;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            for (String str2 : new SSettingKey<List<? extends String>>() { // from class: X.0ZYw
                {
                    CollectionsKt__CollectionsKt.mutableListOf("stream_format", "stream_type", "resolution", "create_scene", "use_scene", "decode_type", "exception_type", "exception_reason", "live_player_is_mute", "network_type", "render_view_type", "app_is_background", "codec", "decode_type", "is_share_player", "mixed_audio_trigger", "error_code", "app_update_version_code");
                    CollectionsKt__CollectionsKt.mutableListOf("stream_format", "stream_type", "resolution", "create_scene", "use_scene", "decode_type", "exception_type", "exception_reason", "live_player_is_mute", "network_type", "render_view_type", "app_is_background", "codec", "decode_type", "is_share_player", "mixed_audio_trigger", "error_code", "app_update_version_code");
                }
            }.getValue()) {
                Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
                String str3 = str2;
                String str4 = "unknown";
                if (jSONObject != null && (strOptString = jSONObject.optString(str3, "unknown")) != null) {
                    str4 = strOptString;
                }
                jSONObject2.put(str3, str4);
            }
            IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext2 != null) {
                jSONObject2.put("appid", String.valueOf(iMiddleWareHostContext2.appId()));
                jSONObject2.put("os", "Android");
                iMiddleWareHostContext = iMiddleWareHostContext2;
            }
            Result.m1866constructorimpl(iMiddleWareHostContext);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.ini.liv374", "tra1l", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject4 = traceLogData.LJ;
        TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        TraceMonitor.LJI(traceMeta, jSONObject2, jSONObject3, jSONObject4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, X.0Zab] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, X.0ZZ9] */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, X.0HHt] */
    /* JADX WARN: Type inference failed for: r5v9, types: [T, com.bytedance.android.livesdkapi.model.PlayerApplogConfig] */
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T onGetConfig(T t2) {
        boolean z;
        boolean z2;
        if (t2 instanceof PlayerApplogConfig) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.PlayerApplogConfig");
            ?? r5 = (T) ((PlayerApplogConfig) t2);
            Boolean value = C902630ZMk.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            r5.setAudiencePlayerInternalUseAppLog(value.booleanValue());
            Long value2 = C277980AoD.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            r5.setAudiencePlayerInternalUseAppLogEventMask(value2.longValue());
            return r5;
        }
        if (t2 instanceof C442780HHt) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.PlayerDnsOptimizeConfig");
            ?? r52 = (T) ((C442780HHt) t2);
            Boolean value3 = C0QJF.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            r52.LIZIZ = value3.booleanValue();
            return r52;
        }
        if (t2 instanceof C0ZZ9) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.PlayerLivePlayerConfig");
            ?? r53 = (T) ((C0ZZ9) t2);
            Boolean value4 = C277910Ao6.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            r53.LJJIIJZLJL(value4.booleanValue());
            return r53;
        }
        boolean z3 = true;
        boolean zHasDegrade = false;
        if (t2 instanceof PlayerSurfaceRenderConfig) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig");
            ?? r54 = (T) ((PlayerSurfaceRenderConfig) t2);
            r54.LJI(C04O6.LIZLLL());
            r54.LJIIIIZZ(C04O6.LIZJ());
            r54.LJII(C04O6.LJFF());
            if (C04O6.LIZ() && C04O9.LIZ.getValue().LJII) {
                z = true;
            } else {
                z = false;
            }
            r54.LJFF(z);
            if (C04O6.LIZ() && C04O9.LIZ.getValue().LJIIIIZZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            r54.setCheckAbnormalCaseAdd(z2);
            if (!C04O6.LIZ() || !C04O9.LIZ.getValue().LJIIIZ) {
                z3 = false;
            }
            r54.LJIIIZ(z3);
            return r54;
        }
        if (t2 instanceof C907650ZcO) {
            return (T) LiveInfraSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE.getValue();
        }
        if (t2 instanceof C906540Zab) {
            ?? r55 = (T) ((C906540Zab) C908210ZdI.LIZ.getValue());
            Boolean value5 = new SSettingKey<Boolean>() { // from class: X.0ZdJ
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            r55.LIZJ = value5.booleanValue();
            IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
            if (iAiService == null || !iAiService.isDynamicSREnable()) {
                z3 = false;
            }
            r55.LIZIZ = z3;
            return r55;
        }
        if (t2 instanceof C904910ZVe) {
            LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG live_player_disable_texture_render_config = LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE;
            return (T) new C904910ZVe(live_player_disable_texture_render_config.getValue().LJIIJ, live_player_disable_texture_render_config.getValue().LJIIJJI);
        }
        if (!(t2 instanceof PlayerOptimizeConfig)) {
            return t2;
        }
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig");
        ?? r56 = (T) ((PlayerOptimizeConfig) t2);
        if (!C908230ZdK.LIZ.getValue().booleanValue()) {
            return r56;
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            zHasDegrade = iPerformanceManager.hasDegrade();
        }
        r56.setDisableVoiceBalanceOpt(zHasDegrade);
        return r56;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, Long> getPssInfo(boolean z, boolean z2) {
        return ((C908310ZdS) this.LIZ.getValue()).LIZ(z, z2);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void writeToSeiJsonCache(String seiJsonString, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(seiJsonString, "seiJsonString");
        LiveSeiUtil.INSTANCE.writeSeiCache(seiJsonString, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final JSONObject getResolutionSdkParamsObj(String streamDataString, String sdkKey) {
        Intrinsics.checkNotNullParameter(streamDataString, "streamDataString");
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        return StreamDataUtil.INSTANCE.getResolutionSdkParamsObj(streamDataString, sdkKey);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T getSettingsValueForKey(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Class<?> cls = defaultValue.getClass();
        Gson gson = C937190aO2.LIZ;
        return (T) C937180aO1.LJ(key, cls, defaultValue, false);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final String readSharedPreferences(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null) {
            String strLJII = SharedPrefHelper.LIZIZ(contextLJI).LJII(key, defaultValue);
            Intrinsics.checkNotNullExpressionValue(strLJII, "getString(...)");
            return strLJII;
        }
        return defaultValue;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void slardarLog(String tag, JSONObject info) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        LIZ().getClass();
        InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
        if (interfaceC919900Zw9LJII != null) {
            interfaceC919900Zw9LJII.monitorCommonLog(tag, info);
        } else {
            C936910aNa.LJ(tag, null, info);
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void writeSharedPreferences(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null) {
            SharedPrefHelper.LIZIZ(contextLJI).LJIIIZ(value, key);
            SharedPrefHelper.LIZIZ(contextLJI).LIZ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, Object> getQualityBySdkKey(String identifier, String sdkKey) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        List<LiveCoreSDKData.Quality> qualityList;
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (streamUrl = value.getStreamUrl()) == null || (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) == null || (qualityList = liveCoreSDKData.getQualityList()) == null) {
            return null;
        }
        Iterator<T> it = qualityList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) next;
                if (quality != null) {
                    str = quality.sdkKey;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, sdkKey)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LiveCoreSDKData.Quality quality2 = (LiveCoreSDKData.Quality) next;
        if (quality2 == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("name", quality2.name);
        linkedHashMap.put("fps", Integer.valueOf(quality2.fps));
        linkedHashMap.put("sdkKey", quality2.sdkKey);
        linkedHashMap.put("resolution", quality2.resolution);
        return linkedHashMap;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void onNetworkQualityChanged(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkQualityChanged? behavior:");
        sb.append(i);
        ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
        if (i == -6) {
            ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
            if (iLiveCellularService != null) {
                iLiveCellularService.LJLLJ();
                return;
            }
            return;
        }
        ILiveCellularService iLiveCellularService2 = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
        if (iLiveCellularService2 != null) {
            iLiveCellularService2.triggerSwitchingToCellular();
        }
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            iMiddlewareHostBusiness.onNetworkQualityChanged(i, str);
        }
        ILiveNetworkPredict iLiveNetworkPredict = (ILiveNetworkPredict) ServiceManager.getService(ILiveNetworkPredict.class);
        if (iLiveNetworkPredict == null) {
            return;
        }
        iLiveNetworkPredict.L0(i, str);
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final Map<String, Double> getCpuRateAndSpeed(Context appContext, boolean z) throws NumberFormatException {
        HashMap map;
        double cpuRate;
        double d;
        IHostPerformanceMonitor iHostPerformanceMonitorLIZJ;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C908310ZdS c908310ZdS = (C908310ZdS) this.LIZ.getValue();
        c908310ZdS.getClass();
        Map<String, Double> cpuRate2 = null;
        if (!z) {
            try {
                double cpuSpeed = 0.0d;
                if (((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getCpuRate() >= 0.0d) {
                    map = new HashMap();
                    try {
                        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                        if (iPerformanceManager != null) {
                            cpuRate = iPerformanceManager.getCpuRate();
                        } else {
                            cpuRate = 0.0d;
                        }
                        map.put("cpu_rate", Double.valueOf(cpuRate));
                        IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                        if (iPerformanceManager2 != null) {
                            cpuSpeed = iPerformanceManager2.getCpuSpeed();
                        }
                        map.put("cpu_speed", Double.valueOf(cpuSpeed));
                        cpuRate2 = map;
                    } catch (Exception e) {
                        e = e;
                        cpuRate2 = map;
                        CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.ini.liv256", "gcpratandspe1", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e(c908310ZdS.LIZ, e);
                        return cpuRate2;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.ini.liv256", "gcpratandspe1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e(c908310ZdS.LIZ, e);
                return cpuRate2;
            }
        }
        if (cpuRate2 == null && (iHostPerformanceMonitorLIZJ = C1606010rmm.LIZIZ.LIZJ()) != null) {
            cpuRate2 = iHostPerformanceMonitorLIZJ.getCpuRate();
        }
        if (cpuRate2 == null) {
            map = new HashMap();
            appContext.getPackageName();
            String strLIZIZ = C440130H7o.LIZIZ();
            double d2 = -2.0d;
            if (TextUtils.isEmpty(strLIZIZ)) {
                d = -2.0d;
            } else {
                Intrinsics.checkNotNull(strLIZIZ);
                d = Double.parseDouble(strLIZIZ);
            }
            map.put("cpu_rate", Double.valueOf(d));
            String strLIZ = C440130H7o.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                Intrinsics.checkNotNull(strLIZ);
                d2 = Double.parseDouble(strLIZ);
            }
            map.put("cpu_speed", Double.valueOf(d2));
            return map;
        }
        return cpuRate2;
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final void teaLog(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        LivePlayerBaseHostService livePlayerBaseHostServiceLIZ = LIZ();
        livePlayerBaseHostServiceLIZ.getClass();
        PlayerApplogConfig playerApplogConfig = (PlayerApplogConfig) LivePlayer.playerService().getConfig(PlayerApplogConfig.class);
        if (Intrinsics.areEqual(eventName, "livesdk_live_client_monitor_log")) {
            if (playerApplogConfig.getStreamLogUseHostAppLog()) {
                IHostLog iHostLog = (IHostLog) ServiceManager.getService(IHostLog.class);
                if (iHostLog != null) {
                    iHostLog.logV3(eventName, params);
                    return;
                }
                return;
            }
            C04QF c04qfLJI = C936980aNh.LJI();
            if (c04qfLJI != null) {
                c04qfLJI.sendLog(eventName, params, new Object[0]);
                return;
            } else {
                MiddlewareLiveLogger.inst().sendLog(eventName, params, new Object[0]);
                return;
            }
        }
        if (playerApplogConfig.getPlayerLogUseHostAppLog()) {
            if (!StringsKt__StringsJVMKt.startsWith$default(eventName, livePlayerBaseHostServiceLIZ.LIZ, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(livePlayerBaseHostServiceLIZ.LIZ);
                sb.append(eventName);
                eventName = StringBuilderCache.release(sb);
            }
            IHostLog iHostLog2 = (IHostLog) ServiceManager.getService(IHostLog.class);
            if (iHostLog2 == null) {
                return;
            }
            iHostLog2.logV3(eventName, params);
            return;
        }
        C04QF c04qfLJI2 = C936980aNh.LJI();
        if (c04qfLJI2 != null) {
            c04qfLJI2.sendLog(eventName, params, new Object[0]);
        } else {
            MiddlewareLiveLogger.inst().sendLog(eventName, params, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerHostService
    public final <T> T getSettingsValueForKey(String key, T defaultValue, SettingsExtraInfo settingsExtraInfo) {
        T t2;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(settingsExtraInfo, "settingsExtraInfo");
        T t3 = (T) ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getHostSettings(key, defaultValue, settingsExtraInfo);
        if (t3 == null) {
            t2 = null;
        } else {
            t2 = t3;
        }
        if (t2 != null) {
            return t3;
        }
        Class<?> clazz = defaultValue.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (clazz == Boolean.TYPE) {
            Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) defaultValue).booleanValue();
            JSONObject jSONObject = (JSONObject) ((LinkedHashMap) C8154030j.LIZ).get("TT_APP_SETTING");
            if (jSONObject != null) {
                zBooleanValue = jSONObject.optBoolean(key, zBooleanValue);
            }
            obj2 = (T) Boolean.valueOf(zBooleanValue);
        } else if (clazz != Integer.TYPE && clazz != Short.TYPE) {
            if (clazz == Float.TYPE) {
                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) defaultValue).floatValue();
                JSONObject jSONObject2 = (JSONObject) ((LinkedHashMap) C8154030j.LIZ).get("TT_APP_SETTING");
                if (jSONObject2 != null) {
                    fFloatValue = (float) jSONObject2.optDouble(key, fFloatValue);
                }
                obj2 = (T) Float.valueOf(fFloatValue);
            } else if (clazz == Long.TYPE) {
                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) defaultValue).longValue();
                JSONObject jSONObject3 = (JSONObject) ((LinkedHashMap) C8154030j.LIZ).get("TT_APP_SETTING");
                if (jSONObject3 != null) {
                    jLongValue = jSONObject3.optLong(key, jLongValue);
                }
                obj2 = (T) Long.valueOf(jLongValue);
            } else if (clazz == Double.TYPE) {
                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Double");
                double dDoubleValue = ((Double) defaultValue).doubleValue();
                JSONObject jSONObject4 = (JSONObject) ((LinkedHashMap) C8154030j.LIZ).get("TT_APP_SETTING");
                if (jSONObject4 != null) {
                    dDoubleValue = jSONObject4.optDouble(key, dDoubleValue);
                }
                obj2 = (T) Double.valueOf(dDoubleValue);
            } else if (clazz == String.class) {
                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.String");
                String defaultValue2 = (T) ((String) defaultValue);
                Intrinsics.checkNotNullParameter(defaultValue2, "defaultValue");
                JSONObject jSONObject5 = (JSONObject) ((LinkedHashMap) C8154030j.LIZ).get("TT_APP_SETTING");
                obj2 = defaultValue2;
                if (jSONObject5 != null) {
                    Object obj3 = (T) jSONObject5.optString(key, defaultValue2);
                    Intrinsics.checkNotNullExpressionValue(obj3, "optString(...)");
                    obj2 = obj3;
                }
            } else {
                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Any");
                LinkedHashMap linkedHashMap = (LinkedHashMap) C8154030j.LIZ;
                if (linkedHashMap.get("TT_APP_SETTING") != null) {
                    String strOptString = "";
                    if (linkedHashMap.get("TT_APP_SETTING") != null) {
                        Object obj4 = linkedHashMap.get("TT_APP_SETTING");
                        Intrinsics.checkNotNull(obj4);
                        strOptString = ((JSONObject) obj4).optString(key, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    }
                    try {
                        obj = (T) C937190aO2.LIZ.fromJson(strOptString, (Type) clazz);
                        obj2 = obj;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.tth2", "gob", "java/lang/Exception", ProfileManager.VERSION);
                        Gson gson = C937190aO2.LIZ;
                        ALogger.e("TTHostSettingCache", "getObj error:key:TT_APP_SETTING, name:" + key + ",type:" + clazz + ", \n error:" + e);
                    }
                    if (obj == null) {
                        obj2 = defaultValue;
                    }
                } else {
                    obj2 = defaultValue;
                }
            }
        } else {
            Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) defaultValue).intValue();
            JSONObject jSONObject6 = (JSONObject) ((LinkedHashMap) C8154030j.LIZ).get("TT_APP_SETTING");
            if (jSONObject6 != null) {
                iIntValue = jSONObject6.optInt(key, iIntValue);
            }
            obj2 = (T) Integer.valueOf(iIntValue);
        }
        if (!Intrinsics.areEqual(obj2, defaultValue)) {
            return (T) obj2;
        }
        Class<?> cls = defaultValue.getClass();
        Gson gson2 = C937190aO2.LIZ;
        return (T) C937180aO1.LJ(key, cls, defaultValue, false);
    }
}
