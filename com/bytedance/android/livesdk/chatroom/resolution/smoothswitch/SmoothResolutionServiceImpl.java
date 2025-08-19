package com.bytedance.android.livesdk.chatroom.resolution.smoothswitch;

import X.C04YG;
import X.C0ZXO;
import X.C0ZXP;
import X.C0ZXQ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import Y.AObjectS160S0100000_22;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.ISmoothResolutionService;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class SmoothResolutionServiceImpl implements ISmoothResolutionService {
    public static final C0ZXQ Companion = new Object() { // from class: X.0ZXQ
    };
    public final Observer<Integer> abrSwitchObserver;
    public C0ZXP currentSwitchCmd;
    public final Map<String, String> defaultMap;
    public boolean isSwitching;
    public final Map<Integer, String> levelMap;
    public final C0ZXO playerEventObserver;
    public final Observer<Map<String, String>> strategyObserver;
    public final Observer<Integer> switchErrorObserver;

    public final Observer<Integer> getAbrSwitchObserver() {
        return this.abrSwitchObserver;
    }

    public final C0ZXP getCurrentSwitchCmd() {
        return this.currentSwitchCmd;
    }

    public final Map<String, String> getDefaultMap() {
        return this.defaultMap;
    }

    public final Map<Integer, String> getLevelMap() {
        return this.levelMap;
    }

    public final Observer<Map<String, String>> getStrategyObserver() {
        return this.strategyObserver;
    }

    public final Observer<Integer> getSwitchErrorObserver() {
        return this.switchErrorObserver;
    }

    @Override // com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.ISmoothResolutionService
    public void init() {
        registerPlayerCreateEvent();
    }

    public final boolean isSwitching() {
        return this.isSwitching;
    }

    private final void registerPlayerCreateEvent() {
        LivePlayer.playerService().registerPlayerEventObserver(this.playerEventObserver);
    }

    public final List<LiveCoreSDKData.Quality> getResolutionList() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        StreamUrl streamUrl;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (streamUrl = value.getStreamUrl()) == null) {
            return null;
        }
        return streamUrl.getQualityList();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ZXO] */
    public SmoothResolutionServiceImpl() {
        ServiceManager.registerService(ISmoothResolutionService.class, this);
        this.playerEventObserver = new ILivePlayerEventObserver() { // from class: X.0ZXO
            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onRelease() {
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallEnd() {
                ILivePlayerEventObserver.DefaultImpls.onStallEnd(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStallStart() {
                ILivePlayerEventObserver.DefaultImpls.onStallStart(this);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamTrafficOverUsed(ILivePlayerClient iLivePlayerClient) {
                ILivePlayerEventObserver.DefaultImpls.onStreamTrafficOverUsed(this, iLivePlayerClient);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZIZ(State curState) {
                Intrinsics.checkNotNullParameter(curState, "curState");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZLLL(LivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZJ(ILivePlayerClient player) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.observeStragegy(player.getLifecycleOwner());
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LJ(ILivePlayerClient iLivePlayerClient, JSONObject jSONObject) {
                ILivePlayerEventObserver.DefaultImpls.LIZIZ(iLivePlayerClient, jSONObject);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void onStreamPreparePlay(ILivePlayerClient iLivePlayerClient, LiveRequest liveRequest) {
                ILivePlayerEventObserver.DefaultImpls.onStreamPreparePlay(this, iLivePlayerClient, liveRequest);
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver
            public final void LIZ(State state, String str, C0ZP4 c0zp4) {
                ILivePlayerEventObserver.DefaultImpls.LIZ(state, str, c0zp4);
            }
        };
        this.strategyObserver = new AObjectS160S0100000_22(this, 40);
        this.switchErrorObserver = new AObjectS160S0100000_22(this, 41);
        this.abrSwitchObserver = new AObjectS160S0100000_22(this, 39);
        this.levelMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(99, "auto"));
        this.defaultMap = MapsKt__MapsKt.mapOf(TuplesKt.to("ld", "标清"), TuplesKt.to("sd", "高清"), TuplesKt.to("hd", "超清"), TuplesKt.to("uhd", "蓝光"));
    }

    public final void setCurrentSwitchCmd(C0ZXP c0zxp) {
        this.currentSwitchCmd = c0zxp;
    }

    public final void setSwitching(boolean z) {
        this.isSwitching = z;
    }

    public final ILivePlayerClient getPlayerClient(long j) {
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(j, false);
        if (iLivePlayerClientCurPlayer == null) {
            return (ILivePlayerClient) CollectionsKt___CollectionsKt.getOrNull(LivePlayer.playerService().getPreviewClientListWithIdentifier(String.valueOf(j)), 0);
        }
        return iLivePlayerClientCurPlayer;
    }

    public final void observeSwitchResult(ILivePlayerClient player) {
        Intrinsics.checkNotNullParameter(player, "player");
        IRoomEventHub eventHub = player.getEventHub();
        LifecycleOwner lifecycleOwner = player.getLifecycleOwner();
        eventHub.getSmoothSwitchResolutionError().observe(lifecycleOwner, this.switchErrorObserver);
        eventHub.getAbrSwitch().observe(lifecycleOwner, this.abrSwitchObserver);
    }

    public final void observeStragegy(LifecycleOwner lifecycleOwner) {
        LiveData factor$default;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_smooth_switch_resolution", MapsKt__MapsKt.emptyMap(), false, false, 12, null)) != null) {
            Map<String, String> map = (Map) factor$default.getValue();
            if (map != null) {
                handleStrategyValue(map);
            }
            factor$default.observeForever(this.strategyObserver);
        }
    }

    private final String translateLevelToKey(int i) {
        List<LiveCoreSDKData.Quality> resolutionList;
        String str = this.levelMap.get(Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        if (str.length() == 0 && (resolutionList = getResolutionList()) != null && !resolutionList.isEmpty()) {
            int i2 = i - 1;
            List<LiveCoreSDKData.Quality> resolutionList2 = getResolutionList();
            Intrinsics.checkNotNull(resolutionList2);
            if (resolutionList2.size() <= i2) {
                return "";
            }
            List<LiveCoreSDKData.Quality> resolutionList3 = getResolutionList();
            Intrinsics.checkNotNull(resolutionList3);
            String sdkKey = resolutionList3.get(i2).sdkKey;
            Intrinsics.checkNotNullExpressionValue(sdkKey, "sdkKey");
            return sdkKey;
        }
        return str;
    }

    public final void handleStrategyValue(Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStrategyValue=");
        sb.append(map);
        ALogger.d("SmoothResolutionService", StringBuilderCache.release(sb));
        String strOptMap = optMap(map, "target_key");
        int iOptInt = optInt(map, "target_level", -1);
        int iOptInt2 = optInt(map, "switch_mode", 2);
        int iOptInt3 = optInt(map, "switch_wait_time", 5000);
        String strOptMap2 = optMap(map, "switch_strategy");
        if (strOptMap.length() == 0 && (iOptInt <= 0 || (strOptMap = translateLevelToKey(iOptInt)) == null)) {
            return;
        }
        ISmoothResolutionService.CC.smoothSwitchResolution$default(this, strOptMap, iOptInt2, iOptInt3, strOptMap2, null, 16, null);
    }

    public final void logSwitchResult(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        HashMap map = new HashMap();
        map.put("errorcode", String.valueOf(i));
        map.put("is_auto", ProfileManager.VERSION);
        map.put("auto_type", "2");
        C0ZXP c0zxp = this.currentSwitchCmd;
        String str5 = "";
        if (c0zxp == null || (str = c0zxp.LIZ) == null) {
            str = "";
        }
        map.put("before_resolution", str);
        C0ZXP c0zxp2 = this.currentSwitchCmd;
        if (c0zxp2 == null || (str2 = c0zxp2.LIZIZ) == null) {
            str2 = "";
        }
        map.put("current_resolution", str2);
        C0ZXP c0zxp3 = this.currentSwitchCmd;
        if (c0zxp3 != null && (str4 = c0zxp3.LIZJ) != null) {
            str5 = str4;
        }
        map.put("switch_strategy", str5);
        C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchTarget=");
        C0ZXP c0zxp4 = this.currentSwitchCmd;
        if (c0zxp4 != null) {
            str3 = c0zxp4.LIZIZ;
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append(",Result=");
        sb.append(i);
        ALogger.i("SmoothResolutionService", StringBuilderCache.release(sb));
    }

    private final String optMap(Map<String, String> map, String str) {
        String str2;
        if (!map.containsKey(str) || (str2 = map.get(str)) == null) {
            return "";
        }
        return str2;
    }

    private final String translateMaxResolution(List<? extends LiveCoreSDKData.Quality> list, String str) {
        Object next;
        if (list == null || list.isEmpty() || !this.defaultMap.containsKey(str)) {
            return str;
        }
        String str2 = this.defaultMap.get(str);
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((LiveCoreSDKData.Quality) next).name, str2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) next;
        if (quality == null) {
            return str;
        }
        String sdkKey = quality.sdkKey;
        Intrinsics.checkNotNullExpressionValue(sdkKey, "sdkKey");
        return sdkKey;
    }

    private final int optInt(Map<String, String> map, String str, int i) throws NumberFormatException {
        try {
            i = Integer.parseInt(optMap(map, str));
            return i;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.res11.smo.smo2", "optint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return i;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.resolution.smoothswitch.ISmoothResolutionService
    public int smoothSwitchResolution(String resolution, int i, int i2, String switchStrategyName, Long l) {
        long j;
        ILivePlayerClient currentClient;
        String currentResolution;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(switchStrategyName, "switchStrategyName");
        if (resolution.length() == 0) {
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0ZXP c0zxp = this.currentSwitchCmd;
        if (c0zxp != null) {
            j = c0zxp.LIZLLL;
        } else {
            j = 0;
        }
        long j2 = (jCurrentTimeMillis - j) - i2;
        if (this.isSwitching && j2 < 0) {
            return -2;
        }
        if (l != null) {
            currentClient = getPlayerClient(l.longValue());
        } else {
            currentClient = LivePlatformPlayerManager.getCurrentClient();
        }
        if (currentClient == null) {
            return -3;
        }
        String strTranslateMaxResolution = translateMaxResolution(getResolutionList(), resolution);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smoothSwitchResolution=");
        sb.append(resolution);
        ALogger.d("SmoothResolutionService", StringBuilderCache.release(sb));
        currentClient.smoothSwitchResolution(strTranslateMaxResolution, i, false);
        observeSwitchResult(currentClient);
        this.isSwitching = true;
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 == null || (currentResolution = currentClient2.getCurrentResolution()) == null) {
            currentResolution = "";
        }
        this.currentSwitchCmd = new C0ZXP(currentResolution, strTranslateMaxResolution, switchStrategyName, jCurrentTimeMillis, i2);
        return 0;
    }
}
