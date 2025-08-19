package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.core.service.IGameCpGameService;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IAirCompressListener;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameAutoDownloadResultCallback;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpGameService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameJSBCallerListener;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameOrderResultCallback;
import com.bytedance.android.livehostapi.business.depend.gamecp.ProgressData;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19643511mY implements IHostGameCP {
    public C19645511ms a;
    public C19641611mF b;
    public C19717511yU c;
    public C645910PFa d;
    public C19645811mv e;

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void init() {
        GameCPManager.getGameCPService();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final boolean hasInit() {
        GameCPManager.LIZ.getClass();
        return GameCPManager.LIZIZ;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final int LLIIIZ() {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            return gameCPService.E();
        }
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final boolean LLLFF() {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            return gameCPService.R();
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLZIL() {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLZIL();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void checkInstallFailPushTips() {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.checkInstallFailPushTips();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void clearLivePromoteIconShowStatus() {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.clearLivePromoteIconShowStatus();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11ms] */
    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final IGameCPTrackService LLLILZ() {
        if (this.a == null) {
            this.a = new IGameCPTrackService() { // from class: X.11ms
                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService
                public final void LJIJJLI(Map<String, String> logMap) {
                    ITrackService iTrackServiceLLLILZ;
                    Intrinsics.checkNotNullParameter(logMap, "logMap");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (iTrackServiceLLLILZ = gameCPService.LLLILZ()) != null) {
                        iTrackServiceLLLILZ.LJIJJLI(logMap);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService
                public final Map<String, Object> getViewTrackData(View trackView) {
                    ITrackService iTrackServiceLLLILZ;
                    Map<String, Object> viewTrackData;
                    Intrinsics.checkNotNullParameter(trackView, "trackView");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService == null || (iTrackServiceLLLILZ = gameCPService.LLLILZ()) == null || (viewTrackData = iTrackServiceLLLILZ.getViewTrackData(trackView)) == null) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                    return viewTrackData;
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService
                public final void sendLog(String eventName, Map<String, String> extra) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    LJIIL(null, eventName, extra);
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService
                public final Map<String, String> LIZ(View view, String str) {
                    ITrackService iTrackServiceLLLILZ;
                    Map<String, String> mapLJJJJZI;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService == null || (iTrackServiceLLLILZ = gameCPService.LLLILZ()) == null || (mapLJJJJZI = iTrackServiceLLLILZ.LJJJJZI(view, str)) == null) {
                        return new HashMap();
                    }
                    return mapLJJJJZI;
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService
                public final void LJIIL(View view, String eventName, Map<String, String> extra) {
                    ITrackService iTrackServiceLLLILZ;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (iTrackServiceLLLILZ = gameCPService.LLLILZ()) != null) {
                        iTrackServiceLLLILZ.LJIIL(view, eventName, extra);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.11o8] */
                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService
                public final C19653311o8 LJJI(final long j, final float f, final boolean z, final boolean z2) {
                    return new InterfaceC1460390nzu(j, f, z, z2) { // from class: X.11o8
                        public final InterfaceC19653411o9 LIZ;

                        @Override // X.InterfaceC1460390nzu
                        public final void LIZ() {
                            InterfaceC19653411o9 interfaceC19653411o9 = this.LIZ;
                            if (interfaceC19653411o9 != null) {
                                interfaceC19653411o9.LIZ();
                            }
                        }

                        @Override // X.InterfaceC1460390nzu
                        public final void LIZIZ(View view, C1460380nzt appearObserver) {
                            Intrinsics.checkNotNullParameter(appearObserver, "appearObserver");
                            InterfaceC19653411o9 interfaceC19653411o9 = this.LIZ;
                            if (interfaceC19653411o9 != null) {
                                interfaceC19653411o9.LIZIZ(view, appearObserver);
                            }
                        }

                        {
                            C19697811vJ c19697811vJLJJI;
                            ITrackService iTrackServiceLLLILZ;
                            IGameCPService gameCPService = GameCPManager.getGameCPService();
                            if (gameCPService != null && (iTrackServiceLLLILZ = gameCPService.LLLILZ()) != null) {
                                c19697811vJLJJI = iTrackServiceLLLILZ.LJJI(j, f, z, z2);
                            } else {
                                c19697811vJLJJI = null;
                            }
                            this.LIZ = c19697811vJLJJI;
                        }
                    };
                }
            };
        }
        C19645511ms c19645511ms = this.a;
        Intrinsics.checkNotNull(c19645511ms);
        return c19645511ms;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final C1674900tZt LLLLLLJ() {
        InterfaceC1674890tZs interfaceC1674890tZsLLLLLLJ;
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null && (interfaceC1674890tZsLLLLLLJ = gameCPService.LLLLLLJ()) != null) {
            return new C1674900tZt(interfaceC1674890tZsLLLLLLJ);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final boolean LLLLLLL() {
        C19645211mp c19645211mp = C19644211mf.LIZ;
        if (C19644211mf.LIZ.LIZ()) {
            GameCPManager.LIZ.getClass();
            if (!GameCPManager.LIZIZ) {
                return false;
            }
        }
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService == null) {
            return false;
        }
        return gameCPService.LLLLLLL();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11mF] */
    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final IGameCPCloudGameService getCloudGameService() {
        if (this.b == null) {
            this.b = new IGameCPCloudGameService() { // from class: X.11mF
                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService
                public final void closeGame(String gameId, String from, int i) {
                    IGameCpCloudGameService cloudGameService;
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(from, "from");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
                        cloudGameService.closeLiveCloudGame(gameId, from, i);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService
                @Deprecated(message = "废弃，不要调用", replaceWith = @ReplaceWith(expression = "", imports = {}))
                public final <T> T getTrackParams(long j, String gameId, String key) {
                    IGameCpCloudGameService cloudGameService;
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(key, "key");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
                        return (T) cloudGameService.getTrackParams(j, gameId, key);
                    }
                    return null;
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService
                public final void initMonitor(long j, String gameId, Map<String, String> map) {
                    IGameCpCloudGameService cloudGameService;
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(map, "map");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
                        cloudGameService.initMonitor(j, gameId, map);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService
                public final <T> void setTrackValue(long j, String gameId, String key, T t2) {
                    IGameCpCloudGameService cloudGameService;
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(key, "key");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
                        cloudGameService.setTrackValue(j, gameId, key, t2);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService
                public final void monitorEvent(long j, String gameId, String key, Map<String, String> extra) {
                    IGameCpCloudGameService cloudGameService;
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
                        cloudGameService.monitorEvent(j, gameId, key, extra);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService
                public final void trackEvent(long j, String gameId, String key, Map<String, String> extra) {
                    IGameCpCloudGameService cloudGameService;
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
                        cloudGameService.trackEvent(j, gameId, key, extra);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService
                public final Map<String, Object> createStartParams(String gameName, String gameIcon, String gameId, String channelId, List<? extends Pair<String, ? extends Object>> list, Map<String, String> map, int i, boolean z) {
                    IGameCpCloudGameService cloudGameService;
                    Intrinsics.checkNotNullParameter(gameName, "gameName");
                    Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(channelId, "channelId");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
                        return cloudGameService.createStartParams(gameName, gameIcon, gameId, channelId, list, map, i, z);
                    }
                    return null;
                }
            };
        }
        C19641611mF c19641611mF = this.b;
        Intrinsics.checkNotNull(c19641611mF);
        return c19641611mF;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11mv] */
    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final IGameCPFmpMonitorService getGameCPFmpMonitorService() {
        if (this.e == null) {
            this.e = new IGameCPFmpMonitorService() { // from class: X.11mv
                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService
                public final void markActionEnd(String trackId, String action) {
                    com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService gameCPFmpMonitorService;
                    Intrinsics.checkNotNullParameter(trackId, "trackId");
                    Intrinsics.checkNotNullParameter(action, "action");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCPFmpMonitorService = gameCPService.getGameCPFmpMonitorService()) != null) {
                        gameCPFmpMonitorService.markActionEnd(trackId, action);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService
                public final void stopFmpTrack(String trackId, String str) {
                    com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService gameCPFmpMonitorService;
                    Intrinsics.checkNotNullParameter(trackId, "trackId");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCPFmpMonitorService = gameCPService.getGameCPFmpMonitorService()) != null) {
                        gameCPFmpMonitorService.stopFmpTrack(trackId, str);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService
                public final void addTrackExtra(String trackId, String field, String str) {
                    com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService gameCPFmpMonitorService;
                    Intrinsics.checkNotNullParameter(trackId, "trackId");
                    Intrinsics.checkNotNullParameter(field, "field");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCPFmpMonitorService = gameCPService.getGameCPFmpMonitorService()) != null) {
                        gameCPFmpMonitorService.addTrackExtra(trackId, field, str);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService
                public final void markActionStart(String trackId, String action, String durationKey, boolean z) {
                    com.bytedance.android.gamecp.base.core.service.IGameCPFmpMonitorService gameCPFmpMonitorService;
                    Intrinsics.checkNotNullParameter(trackId, "trackId");
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(durationKey, "durationKey");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCPFmpMonitorService = gameCPService.getGameCPFmpMonitorService()) != null) {
                        gameCPFmpMonitorService.markActionStart(trackId, action, durationKey, z);
                    }
                }
            };
        }
        C19645811mv c19645811mv = this.e;
        Intrinsics.checkNotNull(c19645811mv);
        return c19645811mv;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11yU] */
    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP
    public final IGameCpLiveService getGameCpLiveService() {
        if (this.c == null) {
            this.c = new IGameCpLiveService() { // from class: X.11yU
                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onAnchorClickToolbarIcon() {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onAnchorClickToolbarIcon();
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onAnchorPreRequestTransferPage() {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onAnchorPreRequestTransferPage();
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final String getCurrentGameId() {
                    IGameCpLiveOuterService gameCpLiveService;
                    String currentGameId;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null && (currentGameId = gameCpLiveService.getCurrentGameId()) != null) {
                        return currentGameId;
                    }
                    return "";
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final Object getGameCpRoomControllerProvider() {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        return gameCpLiveService.getGameCpRoomControllerProvider();
                    }
                    return null;
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final boolean isCardVisible() {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        return gameCpLiveService.isCardVisible();
                    }
                    return false;
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void isCleanModeChange(boolean z) {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.isCleanModeChange(z);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onInteractionVisibilityChanged(boolean z) {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onInteractionVisibilityChanged(z);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onOrientationChange(int i) {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onOrientationChange(i);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onWebDialogShow(String str) {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onWebDialogShow(str);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void injectPreviewData(Bundle businessBundle) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(businessBundle, "businessBundle");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.injectPreviewData(businessBundle);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void reportCardDynamicEvent(HashMap<String, String> params) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(params, "params");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.reportCardDynamicEvent(params);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onCardDataRaw(String str, long j) {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onCardDataRaw(str, j);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onMoveToFold(boolean z, int i) {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onMoveToFold(z, i);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onReplaceResult(boolean z, int i) {
                    IGameCpLiveOuterService gameCpLiveService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onReplaceResult(z, i);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void setParentView(View parentView, Boolean bool) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(parentView, "parentView");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.setParentView(parentView, bool);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void LIZ(Context mContext, String str, boolean z) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(mContext, "mContext");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.sendResultGameStatus(mContext, true, str, z);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void LIZIZ(long j, String uniqueKey, String source) {
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    Intrinsics.checkNotNullParameter(source, "source");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null) {
                        gameCPService.I(j, uniqueKey, source);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void fillGameCpTrackAttrMap(Map<String, String> trackAttrMap, String str, boolean z) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(trackAttrMap, "trackAttrMap");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.fillGameCpTrackAttrMap(trackAttrMap, str, z);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void onAudienceClickMoreIcon(Context context, String str, boolean z) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(context, "context");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.onAudienceClickMoreIcon(context, str, z);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void sendGameCpToolbarCancelEvent(String roomId, String uniqueKey, String source) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    Intrinsics.checkNotNullParameter(source, "source");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.sendGameCpToolbarCancelEvent(roomId, uniqueKey, source);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final Object getPreloadToolbarHandler(String roomId, String uniqueKey, String source) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    Intrinsics.checkNotNullParameter(source, "source");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        return gameCpLiveService.getPreloadToolbarHandler(roomId, uniqueKey, source);
                    }
                    return null;
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final Pair<Boolean, Boolean> isGameCpToolbarShowSuccess(String roomId, String uniqueKey, String source) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Pair<Boolean, Boolean> pairIsGameCpToolbarShowSuccess;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    Intrinsics.checkNotNullParameter(source, "source");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null && (pairIsGameCpToolbarShowSuccess = gameCpLiveService.isGameCpToolbarShowSuccess(roomId, uniqueKey, source)) != null) {
                        return pairIsGameCpToolbarShowSuccess;
                    }
                    Boolean bool = Boolean.FALSE;
                    return new Pair<>(bool, bool);
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService
                public final void roomEnterGameCpForPreload(String roomId, String anchorId, String eventParams, String gameId, String uniqueKey) {
                    IGameCpLiveOuterService gameCpLiveService;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameCpLiveService = gameCPService.getGameCpLiveService()) != null) {
                        gameCpLiveService.roomEnterGameCpForPreload(roomId, anchorId, eventParams, gameId, uniqueKey);
                    }
                }
            };
        }
        C19717511yU c19717511yU = this.c;
        Intrinsics.checkNotNull(c19717511yU);
        return c19717511yU;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0PFa] */
    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final IGameCpGameService getGameService() {
        if (this.d == null) {
            this.d = new IGameCpGameService() { // from class: X.0PFa
                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpGameService
                public final void preloadMiniGame(String str) {
                    com.bytedance.android.gamecp.base.core.service.IGameCpGameService gameService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameService = gameCPService.getGameService()) != null) {
                        gameService.preloadMiniGame(str);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpGameService
                public final void openExternalBrowser(Context context, String url, String gameId) {
                    com.bytedance.android.gamecp.base.core.service.IGameCpGameService gameService;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(gameId, "gameId");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameService = gameCPService.getGameService()) != null) {
                        gameService.openExternalBrowser(context, url, gameId);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpGameService
                public final void preloadInteractGame(String str, String str2, Function0<Unit> suc, Function0<Unit> failCheck) {
                    com.bytedance.android.gamecp.base.core.service.IGameCpGameService gameService;
                    Intrinsics.checkNotNullParameter(suc, "suc");
                    Intrinsics.checkNotNullParameter(failCheck, "failCheck");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameService = gameCPService.getGameService()) != null) {
                        gameService.preloadInteractGame(str, str2, suc, failCheck);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpGameService
                public final void openLiveMiniPlay(Context ctx, String schema, Map<String, ? extends Object> meta, Function0<Unit> suc, Function0<Unit> failCheck) {
                    com.bytedance.android.gamecp.base.core.service.IGameCpGameService gameService;
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(meta, "meta");
                    Intrinsics.checkNotNullParameter(suc, "suc");
                    Intrinsics.checkNotNullParameter(failCheck, "failCheck");
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameService = gameCPService.getGameService()) != null) {
                        gameService.openLiveMiniPlay(ctx, schema, meta, suc, failCheck);
                    }
                }

                @Override // com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpGameService
                public final void openMiniApp(int i, String str, boolean z, String str2, String str3, Integer num, InterfaceC1986307jW interfaceC1986307jW) {
                    com.bytedance.android.gamecp.base.core.service.IGameCpGameService gameService;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (gameService = gameCPService.getGameService()) != null) {
                        IGameCpGameService.DefaultImpls.openMiniApp$default(gameService, i, str, z, str2, str3, num, new InterfaceC19630111kO() { // from class: X.0PFb
                            @Override // X.InterfaceC19630111kO
                            public final void onFail(int i2, String str4) {
                            }

                            @Override // X.InterfaceC19630111kO
                            public final void onSuccess() {
                            }
                        }, null, 128, null);
                    }
                }
            };
        }
        C645910PFa c645910PFa = this.d;
        Intrinsics.checkNotNull(c645910PFa);
        return c645910PFa;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final List<Object> getBehaviorList() {
        List<Object> list;
        C19645211mp c19645211mp = C19644211mf.LIZ;
        if (C19644211mf.LIZ.LIZ()) {
            GameCPManager.LIZ.getClass();
            if (GameCPManager.LIZIZ) {
                IGameCPService gameCPService = GameCPManager.getGameCPService();
                if (gameCPService == null) {
                    return null;
                }
                return gameCPService.getBehaviorList();
            }
            try {
                list = (List) JavaCalls.callStaticMethod("com.bytedance.android.gamecp.hybrid_impl.lynx.GameCpBehaviorProvider", "getBehaviorList", new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.LiveHostGameCP", "getBehaviorListByJavaCalls", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (list == null) {
                list = null;
            }
            if (C1748690vUu.LIZIZ(list)) {
                return list;
            }
        }
        IGameCPService gameCPService2 = GameCPManager.getGameCPService();
        if (gameCPService2 == null) {
            return null;
        }
        return gameCPService2.getBehaviorList();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLLZLLLI(long j) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLLZLLLI(j);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void inDegradeScene(boolean z) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.inDegradeScene(z);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final boolean isRestoreFailed(String str) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            return gameCPService.isRestoreFailed(str);
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final boolean isSupportAirCompress(String str) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            return gameCPService.isSupportAirCompress(str);
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void openGameCPPlayerRankInstruction(Context context) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.openGameCPPlayerRankInstruction(context);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void unregisterAirCompressListener(String str) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.unregisterAirCompressListener(str);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final Object LLLL(InterfaceC1935207bH liveRoomInstance) {
        Intrinsics.checkNotNullParameter(liveRoomInstance, "liveRoomInstance");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            return gameCPService.LLLL(liveRoomInstance);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void onAnchorRoomContextCreated(Room room) {
        long roomId;
        String anchorId;
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            if (room != null) {
                roomId = room.getRoomId();
                anchorId = room.getAnchorId();
            } else {
                roomId = -1;
                anchorId = null;
            }
            gameCPService.onAnchorRoomContextCreated(roomId, anchorId);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void s(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.e(room.getRoomId());
        }
    }

    public static ProgressData LIZIZ(com.bytedance.android.gamecp.base.core.service.depend.ProgressData progressData) {
        return new ProgressData(progressData.getProgress(), progressData.getSpeed(), progressData.getProgressTransformed(), progressData.getSpeedTransformed(), progressData.getDisguisedProgress(), progressData.getRealCurrentBytes(), progressData.getTotalBytes(), progressData.getLastRealSpeed(), progressData.getDownloadRedeemText(), progressData.getEnableDisguisedProgress());
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLLLLIL(Context context, Map<String, String> map) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLLLLIL(context, map);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLLZLLIL(Context context, JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLLZLLIL(context, params);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLZL(Context context, JsonObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLZL(context, params);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLIILZL(String from, final C1407150mc2 c1407150mc2) {
        Intrinsics.checkNotNullParameter(from, "from");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLZZZZ(from, new C0WPI() { // from class: X.11mk
                @Override // X.C0WPI
                public final void LIZ(boolean z) {
                    InterfaceC19645311mq interfaceC19645311mq = c1407150mc2;
                    if (interfaceC19645311mq != null) {
                        interfaceC19645311mq.LIZ(z);
                    }
                }

                @Override // X.C0WPI
                public final void onStatusChanged(int i) {
                    InterfaceC19645311mq interfaceC19645311mq = c1407150mc2;
                    if (interfaceC19645311mq != null) {
                        interfaceC19645311mq.onStatusChanged(i);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLLLILLIL(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLLLILLIL(eventName, params);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void l(Context context, JsonObject params) {
        IDownloadOuterService iDownloadOuterServiceP;
        Intrinsics.checkNotNullParameter(params, "params");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null && (iDownloadOuterServiceP = gameCPService.p()) != null) {
            iDownloadOuterServiceP.LLII(context, params, null);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLJJ(int i, String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        LLLLLLLZIL(i, eventName, params, true);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLLLZL(Context context, Bundle bundle, Boolean bool) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLLLZL(context, bundle, bool);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLZLL(Context context, Bundle bundle, Boolean bool) {
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLZLL(context, bundle, bool);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LJJJJJL(Context context, String str, String str2) {
        IDownloadOuterService iDownloadOuterServiceP;
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null && (iDownloadOuterServiceP = gameCPService.p()) != null) {
            iDownloadOuterServiceP.LJLJLLL(context, 1, str, str2);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLJLIL(Context context, Room room, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.x(context, C264870AJm.LIZIZ(room), params);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLZZIL(long j, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLZZIL(j, uniqueKey, source);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final int U(Context context, JsonObject params, final C1525260pgX c1525260pgX) {
        Intrinsics.checkNotNullParameter(params, "params");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            return gameCPService.w(params, new IGameDownloadListener() { // from class: X.11mc
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LLJJ(int i) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void R(int i) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onCancel() {
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        iGameDownloadListener.onCancel();
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onReady() {
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        iGameDownloadListener.onReady();
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onUpdate() {
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        iGameDownloadListener.onUpdate();
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJIJJ(int i) {
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        iGameDownloadListener.LJIJJ(i);
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJJI(String str) {
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        iGameDownloadListener.LJJI(str);
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onError(int i) {
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        iGameDownloadListener.onError(i);
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJJLIIIIJ(com.bytedance.android.gamecp.base.core.service.depend.ProgressData progressData) {
                    Intrinsics.checkNotNullParameter(progressData, "progressData");
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        this.getClass();
                        iGameDownloadListener.LIZIZ(C19643511mY.LIZIZ(progressData));
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void LJJLIIIJJI(com.bytedance.android.gamecp.base.core.service.depend.ProgressData progressData) {
                    Intrinsics.checkNotNullParameter(progressData, "progressData");
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        this.getClass();
                        iGameDownloadListener.LIZ(C19643511mY.LIZIZ(progressData));
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
                public final void onInstalled(InstalledFinishData installedFinishData) {
                    Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                    com.bytedance.android.livehostapi.business.depend.gamecp.IGameDownloadListener iGameDownloadListener = c1525260pgX;
                    if (iGameDownloadListener != null) {
                        this.getClass();
                        iGameDownloadListener.onInstalled(new com.bytedance.android.livehostapi.business.depend.gamecp.InstalledFinishData(installedFinishData.isOtherChannelInstalled(), installedFinishData.LIZIZ));
                    }
                }
            });
        }
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void autoDownloadWhenOnline(Context context, JSONObject jSONObject, final IGameAutoDownloadResultCallback iGameAutoDownloadResultCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.a0(context, jSONObject, new InterfaceC19548511Tk() { // from class: X.11mo
                @Override // X.InterfaceC19548511Tk
                public final void onSuccess() {
                    IGameAutoDownloadResultCallback iGameAutoDownloadResultCallback2 = iGameAutoDownloadResultCallback;
                    if (iGameAutoDownloadResultCallback2 != null) {
                        iGameAutoDownloadResultCallback2.onSuccess();
                    }
                }

                @Override // X.InterfaceC19548511Tk
                public final void onFail(String errorInfo) {
                    Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                    IGameAutoDownloadResultCallback iGameAutoDownloadResultCallback2 = iGameAutoDownloadResultCallback;
                    if (iGameAutoDownloadResultCallback2 != null) {
                        iGameAutoDownloadResultCallback2.onFail(errorInfo);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void bindTencentGameRole(Context context, Map<String, Object> params, final IGameJSBCallerListener listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService == null) {
            listener.onError("gamecpserviceimpl not found");
        } else {
            gameCPService.bindTencentGameRole(context, params, new com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener() { // from class: X.11mg
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
                public final void onError(String str) {
                    listener.onError(str);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
                public final void onSuccess(JSONObject jSONObject) {
                    listener.onSuccess(jSONObject);
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void registerAirCompressListener(String str, String str2, final IAirCompressListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.registerAirCompressListener(str, str2, new com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener() { // from class: X.11mj
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZIZ(double d) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void onAirCompressFailed() {
                    listener.onAirCompressFailed();
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZ(int i) {
                    listener.onAirCompressSuccess();
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void setGamePromoteRankSetting(String from, int i, final InterfaceC19645311mq interfaceC19645311mq) {
        Intrinsics.checkNotNullParameter(from, "from");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.setGamePromoteRankSetting(from, i, new C0WPI() { // from class: X.11mm
                @Override // X.C0WPI
                public final void LIZ(boolean z) {
                    InterfaceC19645311mq interfaceC19645311mq2 = interfaceC19645311mq;
                    if (interfaceC19645311mq2 != null) {
                        interfaceC19645311mq2.LIZ(z);
                    }
                }

                @Override // X.C0WPI
                public final void onStatusChanged(int i2) {
                    InterfaceC19645311mq interfaceC19645311mq2 = interfaceC19645311mq;
                    if (interfaceC19645311mq2 != null) {
                        interfaceC19645311mq2.onStatusChanged(i2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void showTencentBindPage(Context context, Map<String, Object> params, final IGameJSBCallerListener listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService == null) {
            listener.onError("gamecpserviceimpl not found");
        } else {
            gameCPService.showTencentBindPage(context, params, new com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener() { // from class: X.11mh
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
                public final void onError(String str) {
                    listener.onError(str);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
                public final void onSuccess(JSONObject jSONObject) {
                    listener.onSuccess(jSONObject);
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLLLLLLZIL(int i, String eventName, Map<String, String> params, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLLLLLLZIL(i, eventName, params, z);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLZILL(Context context, long j, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.LLZILL(context, j, uniqueKey, source);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.11ml] */
    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void R(Context context, int i, String from, final C1407140mc1 c1407140mc1) {
        Intrinsics.checkNotNullParameter(from, "from");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != 0) {
            gameCPService.P(context, i, from, new C0WPI() { // from class: X.11ml
                @Override // X.C0WPI
                public final void LIZ(boolean z) {
                    InterfaceC19645311mq interfaceC19645311mq = c1407140mc1;
                    if (interfaceC19645311mq != null) {
                        interfaceC19645311mq.LIZ(z);
                    }
                }

                @Override // X.C0WPI
                public final void onStatusChanged(int i2) {
                    InterfaceC19645311mq interfaceC19645311mq = c1407140mc1;
                    if (interfaceC19645311mq != null) {
                        interfaceC19645311mq.onStatusChanged(i2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LJZI(Context context, Room room, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.onRoomEnter(context, room.getRoomId(), room.getAnchorId(), uniqueKey, source);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void LLD(Context context, Room room, int i, String source) {
        long roomId;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(roomId);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            if (room != null && room.isGameRoom() == 1) {
                z = true;
            } else {
                z = false;
            }
            gameCPService.D(context, roomId, strRelease, source, z);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostGameCP
    public final void orderGame(Context context, String gameId, String gameName, String enterFrom, JSONObject jSONObject, final IGameOrderResultCallback iGameOrderResultCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.B(context, gameId, gameName, enterFrom, jSONObject, new com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback() { // from class: X.11mi
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback
                public final void onSuccess(JSONObject jSONObject2) {
                    IGameOrderResultCallback iGameOrderResultCallback2 = iGameOrderResultCallback;
                    if (iGameOrderResultCallback2 != null) {
                        iGameOrderResultCallback2.onSuccess(jSONObject2);
                    }
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameOrderResultCallback
                public final void onFail(String errorInfo) {
                    Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                    IGameOrderResultCallback iGameOrderResultCallback2 = iGameOrderResultCallback;
                    if (iGameOrderResultCallback2 != null) {
                        iGameOrderResultCallback2.onFail(errorInfo);
                    }
                }
            });
        }
    }
}
