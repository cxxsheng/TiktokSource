package com.bytedance.android.live.broadcastgame;

import X.AbstractC1464670o6o;
import X.AbstractC1465680o8R;
import X.C04YG;
import X.C06QI;
import X.C078A;
import X.C078W;
import X.C07BW;
import X.C09S1;
import X.C09S3;
import X.C09S7;
import X.C09SD;
import X.C09SF;
import X.C09SR;
import X.C09ST;
import X.C09SV;
import X.C09SX;
import X.C09SZ;
import X.C09T4;
import X.C09T6;
import X.C09TE;
import X.C09TG;
import X.C09TI;
import X.C09TK;
import X.C09TM;
import X.C09TO;
import X.C09TS;
import X.C09UI;
import X.C09UT;
import X.C0A2B;
import X.C0A2W;
import X.C0A51;
import X.C0AEM;
import X.C0ALM;
import X.C0ARC;
import X.C0CHE;
import X.C0QFO;
import X.C0QFP;
import X.C12M5;
import X.C1460750o0U;
import X.C1462380o37;
import X.C1462400o39;
import X.C1462970o44;
import X.C1463530o4y;
import X.C1463570o52;
import X.C1464710o6s;
import X.C1464950o7G;
import X.C1465660o8P;
import X.C1470810oGi;
import X.C1475530oOK;
import X.C1477260oR7;
import X.C1579890r6e;
import X.C1583450rCO;
import X.C183P;
import X.C1859907Ac;
import X.C1929207aJ;
import X.C1929307aK;
import X.C1929407aL;
import X.C1951107dq;
import X.C21125317ey;
import X.C21139717hI;
import X.C21194417q7;
import X.C21206617s5;
import X.C2399409Lp;
import X.C2414909Ro;
import X.C2415609Rv;
import X.C2415809Rx;
import X.C2416009Rz;
import X.C2416209Sb;
import X.C2416409Sd;
import X.C2416609Sf;
import X.C2416809Sh;
import X.C2441309ai;
import X.C2478209gf;
import X.C2501709kS;
import X.C2587109yE;
import X.C263230ADe;
import X.C264340AHl;
import X.C968270bCA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462190o2o;
import X.InterfaceC1464210o64;
import X.InterfaceC1464630o6k;
import X.InterfaceC1464730o6u;
import X.InterfaceC1464820o73;
import X.InterfaceC1464850o76;
import X.InterfaceC1464890o7A;
import X.InterfaceC1464910o7C;
import X.InterfaceC1464940o7F;
import X.InterfaceC1464990o7K;
import X.InterfaceC1465670o8Q;
import X.InterfaceC639450Ovs;
import X.InterfaceC945780abt;
import Y.ACListenerS7S0310000_30;
import android.app.Dialog;
import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.broadcastgame.InteractGameService;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.network.BroadcastGameApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class InteractGameService implements IInteractGameService {
    public static final C1464950o7G Companion = new Object() { // from class: X.0o7G
    };
    public static final InterfaceC1464730o6u diComponent;
    public String audienceMiniAppSchema;
    public HashMap<String, IBaseLiveMessage> cacheMessage;
    public HashMap<String, Integer> entanceVisibilityMap;
    public WeakReference<Dialog> exceptionDialog;
    public InterfaceC1464850o76 gameAnchorService;
    public InterfaceC1464890o7A gameAudienceService;
    public C07BW gameGuideHelper;
    public boolean isAudienceMiniAppReady;
    public boolean isGameCasting;
    public final Lazy jsEventSender$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(19));
    public InterfaceC1464820o73 openPlatformService;

    public final InterfaceC1464850o76 getGameAnchorService() {
        return this.gameAnchorService;
    }

    public final InterfaceC1464890o7A getGameAudienceService() {
        return this.gameAudienceService;
    }

    public final InterfaceC1464820o73 getOpenPlatformService() {
        return this.openPlatformService;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public boolean isGameCasting() {
        return this.isGameCasting;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void stopGameCastToAudience() {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.stopGameCastToAudience();
        }
    }

    private final List<Object> getJsEventSender() {
        return (List) this.jsEventSender$delegate.getValue();
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void audienceLaunchGame() {
        RxBus.LIZJ().LIZ(new C1859907Ac("other"));
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void clearCache() {
        HashMap<String, IBaseLiveMessage> map = this.cacheMessage;
        if (map != null) {
            map.clear();
        }
        HashMap<String, Integer> map2 = this.entanceVisibilityMap;
        if (map2 != null) {
            map2.clear();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C078W createOpenGameBehaivor() {
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.LJIIIIZZ();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Object createOpenToolbarEntBehavior() {
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.LJI();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public List<Class<?>> getAllOpenPlatformActivity() {
        List<Class<?>> allOpenPlatformActivity;
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 == null || (allOpenPlatformActivity = interfaceC1464820o73.getAllOpenPlatformActivity()) == null) {
            return new ArrayList();
        }
        return allOpenPlatformActivity;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public AbstractC1465680o8R getAudienceGameWidget() {
        InterfaceC1464890o7A interfaceC1464890o7A = this.gameAudienceService;
        if (interfaceC1464890o7A != null) {
            return interfaceC1464890o7A.getAudienceGameWidget();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C1463530o4y getCurrentPlayingGame() {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            return interfaceC1464850o76.getCurrentPlayingGame();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public int getCurrentPlayingGameId() {
        C1463530o4y currentPlayingGame;
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null && (currentPlayingGame = interfaceC1464850o76.getCurrentPlayingGame()) != null) {
            return currentPlayingGame.a;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C07BW getGameGuideHelper() {
        C07BW c07bw = this.gameGuideHelper;
        if (c07bw == null || !c07bw.LIZIZ) {
            return null;
        }
        return c07bw;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public InterfaceC1464910o7C getOpenGameClient() {
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.getOpenGameClient();
            return new InterfaceC1464910o7C() { // from class: X.0o77
                @Override // X.InterfaceC1464910o7C
                public final <T> T getService(Class<T> cls) {
                    Intrinsics.checkNotNullParameter(cls, "cls");
                    Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                    return (T) C1458540nwv.LIZ().LIZ(cls);
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public InterfaceC1465670o8Q getXplayGlobalService() {
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.getXplayGlobalService();
            return XplayGlobalServiceImpl.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public boolean isInteractPlayRunning() {
        InteractGameContext.o.getClass();
        return InteractGameContext.Companion.LJIIIIZZ();
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public boolean isPlayingGame() {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            return interfaceC1464850o76.isPlayingGame();
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void stopRunningPlugin() {
        stopRunningPlugin("");
        C1465660o8P.LIZIZ.LJ("");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o7G] */
    static {
        C1464710o6s c1464710o6sLIZ = C1477260oR7.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1464710o6sLIZ, "create(...)");
        diComponent = c1464710o6sLIZ;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public String getCurrentGameName() {
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        C1460750o0U value;
        String str;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ == null || (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) == null || (value = interfaceC1162704ZyBl1.getValue()) == null || (str = value.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public String getCurrentSonicGameAppId() {
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        C1460750o0U value;
        String str;
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ == null || (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) == null || (value = interfaceC1162704ZyBl1.getValue()) == null || (str = value.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Map<String, String> getOpenPlatformGameCommonLogMap() {
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null) {
            return iOpenPlatformMgAnchorService.getMiniGameLotteryCommonLogMap();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Boolean isOpenPlatformGameOpeningLynxPanelInGame() {
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null) {
            return Boolean.valueOf(iOpenPlatformMgAnchorService.isOpeningLynxPanelInGame());
        }
        return null;
    }

    public InteractGameService() {
        C1464710o6s c1464710o6s = (C1464710o6s) diComponent;
        setGameAnchorService(c1464710o6s.LIZIZ.get());
        setGameAudienceService(c1464710o6s.LIZJ.get());
        setOpenPlatformService(c1464710o6s.LIZLLL.get());
        ServiceManager.registerService(IInteractGameService.class, this);
        ServiceManager.registerService(IMiddlewareInteractGameService.class, this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C09S3.LJ.LIZIZ();
            C09TM.LJ.LIZIZ();
            C0ARC.LJ.LIZIZ();
            C2415809Rx.LJ.LIZIZ();
            C0AEM.LJ.LIZIZ();
            C21125317ey.LJ.LIZIZ();
            C09SZ.LJ.LIZIZ();
            C09SR.LJ.LIZIZ();
            C1579890r6e.LJ.LIZIZ();
            C09S7.LJ.LIZIZ();
            C09TK.LJ.LIZIZ();
            C09ST.LJ.LIZIZ();
            C21206617s5.LJ.LIZIZ();
            C2414909Ro.LJ.LIZIZ();
            C0A2W.LJ.LIZIZ();
            C2416009Rz.LJ.LIZIZ();
            C2416809Sh.LJ.LIZIZ();
            C2399409Lp.LJ.LIZIZ();
            C1463570o52.LJ.LIZIZ();
            C21194417q7.LJ.LIZIZ();
            C2587109yE.LJ.LIZIZ();
            C0ALM.LJ.LIZIZ();
            C09TE.LJ.LIZIZ();
            C1470810oGi.LJ.LIZIZ();
            C09UI.LJ.LIZIZ();
            C2478209gf.LJ.LIZIZ();
            C09SF.LJ.LIZIZ();
            C09SX.LJ.LIZIZ();
            C09TI.LJ.LIZIZ();
            C09UT.LJ.LIZIZ();
            C09TG.LJ.LIZIZ();
            C09T6.LJ.LIZIZ();
            C09TS.LJ.LIZIZ();
            C09S1.LJ.LIZIZ();
            C2416209Sb.LJ.LIZIZ();
            C09SD.LJ.LIZIZ();
            C09TO.LJ.LIZIZ();
            C21139717hI.LJ.LIZIZ();
            C1583450rCO.LJ.LIZIZ();
            C263230ADe.LJ.LIZIZ();
            C2416409Sd.LJ.LIZIZ();
            C09T4.LJ.LIZIZ();
            C264340AHl.LJ.LIZIZ();
            C2416609Sf.LJ.LIZIZ();
            C0A51.LJ.LIZIZ();
            C0A2B.LJ.LIZIZ();
            C2415609Rv.LJ.LIZIZ();
            C09SV.LJ.LIZIZ();
        }
        C1475530oOK.LJ.LIZIZ();
        ((INetworkService) ServiceManager.LJIIJ(INetworkService.class)).injectProtoDecoders(linkedHashMap);
        this.entanceVisibilityMap = new HashMap<>();
        this.cacheMessage = new HashMap<>();
    }

    private final void runAnchorEnterRoomTask(long j) {
        InteractGameLocalStatusUtils.LIZIZ(j);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setAudienceMiniAppReady(boolean z) {
        this.isAudienceMiniAppReady = z;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setAudienceMiniAppSchema(String str) {
        this.audienceMiniAppSchema = str;
    }

    public final void setGameAnchorService(InterfaceC1464850o76 interfaceC1464850o76) {
        this.gameAnchorService = interfaceC1464850o76;
    }

    public final void setGameAudienceService(InterfaceC1464890o7A interfaceC1464890o7A) {
        this.gameAudienceService = interfaceC1464890o7A;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setGameCasting(boolean z) {
        this.isGameCasting = z;
    }

    public final void setOpenPlatformService(InterfaceC1464820o73 interfaceC1464820o73) {
        this.openPlatformService = interfaceC1464820o73;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void notifyStopLinkCastResult(boolean z) {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.notifyStopLinkCastResult(z);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void addItemToDataCacheHelper(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.addItemToDataCacheHelper(appId);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void closeOpenPlatformGame(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.closeOpenPlatformGame(schema);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public String decryptUserInfo(String cipherText) {
        Intrinsics.checkNotNullParameter(cipherText, "cipherText");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.decryptUserInfo(cipherText);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void deleteData(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.deleteData(appId);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public InterfaceC1464630o6k<C1463530o4y, C1462400o39> getLiveOpenFeatureSceneFilter(DataCenter dataCenter) {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            return interfaceC1464850o76.getLiveOpenFeatureSceneFilter(dataCenter);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void onSei(String seiMsg) {
        Intrinsics.checkNotNullParameter(seiMsg, "seiMsg");
        InterfaceC1464890o7A interfaceC1464890o7A = this.gameAudienceService;
        if (interfaceC1464890o7A != null) {
            interfaceC1464890o7A.onSei(seiMsg);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void preloadOpenPlatformGame(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.preloadOpenPlatformGame(schema);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setGameGuideHelper(String guideParams) {
        Intrinsics.checkNotNullParameter(guideParams, "guideParams");
        this.gameGuideHelper = new C07BW(guideParams);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void anchorLaunchGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        RxBus.LIZJ().LIZ(new C968270bCA(null, appId, null, 5));
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public int getEntranceVisibility(String appId) {
        HashMap<String, Integer> map;
        Integer numRemove;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (Intrinsics.areEqual(appId, "") || (map = this.entanceVisibilityMap) == null || (numRemove = map.remove(appId)) == null) {
            return -1;
        }
        return numRemove.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[PHI: r0
      0x001a: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v4 java.lang.String) binds: [B:12:0x0017, B:7:0x000c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getGameCategory(boolean r3) {
        /*
            r2 = this;
            java.lang.String r1 = ""
            if (r3 == 0) goto Lf
            X.0o76 r0 = r2.gameAnchorService
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.getGameCategory()
            if (r0 != 0) goto L1a
        Le:
            return r1
        Lf:
            X.0o7A r0 = r2.gameAudienceService
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.getGameCategory()
            if (r0 != 0) goto L1a
            return r1
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.InteractGameService.getGameCategory(boolean):java.lang.String");
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void hidePlugin(boolean z) {
        if (z) {
            InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
            if (interfaceC1464850o76 != null) {
                interfaceC1464850o76.LIZ();
                return;
            }
            return;
        }
        InterfaceC1464890o7A interfaceC1464890o7A = this.gameAudienceService;
        if (interfaceC1464890o7A == null) {
            return;
        }
        interfaceC1464890o7A.LIZ();
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public boolean isPlayingGame(InteractID gameType) {
        Intrinsics.checkNotNullParameter(gameType, "gameType");
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            return interfaceC1464850o76.isPlayingGame(gameType);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void setAnchorInteractPlayContainer(ViewGroup view) {
        InterfaceC1162704Zy<ViewGroup> interfaceC1162704ZyAl1;
        Intrinsics.checkNotNullParameter(view, "view");
        C0QFP.f.getClass();
        C0QFP c0qfpLIZ = C0QFO.LIZ();
        if (c0qfpLIZ != null && (interfaceC1162704ZyAl1 = c0qfpLIZ.al1()) != null) {
            interfaceC1162704ZyAl1.setValue(view);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void showPlugin(boolean z) {
        if (z) {
            InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
            if (interfaceC1464850o76 != null) {
                interfaceC1464850o76.LIZIZ();
                return;
            }
            return;
        }
        InterfaceC1464890o7A interfaceC1464890o7A = this.gameAudienceService;
        if (interfaceC1464890o7A == null) {
            return;
        }
        interfaceC1464890o7A.LIZIZ();
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void stopRunningPlugin(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.stopRunningPlugin(reason);
        }
        InterfaceC1464890o7A interfaceC1464890o7A = this.gameAudienceService;
        if (interfaceC1464890o7A != null) {
            interfaceC1464890o7A.stopRunningPlugin(reason);
        }
        C1465660o8P.LIZIZ.LJ(reason);
        IOpenPlatformMgAnchorService iOpenPlatformMgAnchorService = (IOpenPlatformMgAnchorService) ServiceManager.getService(IOpenPlatformMgAnchorService.class);
        if (iOpenPlatformMgAnchorService != null) {
            iOpenPlatformMgAnchorService.unmount();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void sendGameCastStatusSEI(boolean z, JSONObject jSONObject) {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.sendGameCastStatusSEI(z, jSONObject);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void sendServerMergeCastStatusSEI(boolean z, JSONObject jSONObject) {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.sendServerMergeCastStatusSEI(z, jSONObject);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C078W getOpenPlatformItemBehavior(C1463530o4y item, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.LIZIZ(item, interfaceC1462190o2o);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void sendGameSeiData(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.sendGameSeiData(key, str);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void cacheEntranceVisibility(String appId, int i) {
        HashMap<String, Integer> map;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!Intrinsics.areEqual(appId, "") && (map = this.entanceVisibilityMap) != null) {
            map.put(appId, Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void cacheOpenPlatformMessage(String appId, IBaseLiveMessage message) {
        HashMap<String, IBaseLiveMessage> map;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!Intrinsics.areEqual(appId, "") && (map = this.cacheMessage) != null) {
            map.put(appId, message);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void executeEnterRoomTask(boolean z, Room room) {
        if (z && room != null) {
            Long lValueOf = Long.valueOf(room.getId());
            if (lValueOf.longValue() != 0) {
                runAnchorEnterRoomTask(lValueOf.longValue());
            }
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C06QI getGameExitConformDialog(Context context, String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            return interfaceC1464850o76.getGameExitConformDialog(context, from);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void openOpenPlatformGame(String schema, Map<String, ? extends Object> startParmaMap) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(startParmaMap, "startParmaMap");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.openOpenPlatformGame(schema, startParmaMap);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void consumeCacheOpenPlatformMessage(String appId, DataCenter dataCenter) {
        HashMap<String, IBaseLiveMessage> map;
        IBaseLiveMessage iBaseLiveMessageRemove;
        HashMap<String, Integer> map2;
        Integer numRemove;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!Intrinsics.areEqual(appId, "") && (map = this.cacheMessage) != null && (iBaseLiveMessageRemove = map.remove(appId)) != null && (map2 = this.entanceVisibilityMap) != null && (numRemove = map2.remove(appId)) != null && numRemove.intValue() == 1 && dataCenter != null) {
            dataCenter.lambda$put$1("data_push_to_public_screen_open_platfrom_message", iBaseLiveMessageRemove);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void initGameContext(Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C183P.LIZLLL("XplayExternalContext", C183P.LIZIZ(fragment, null).LIZ(C0QFP.class));
        if (z) {
            C183P.LIZLLL("InteractGameContext", C183P.LIZIZ(fragment, null).LIZ(C1462970o44.class));
        } else {
            C183P.LIZLLL("InteractGameContext", C183P.LIZIZ(fragment, null).LIZ(C1929207aJ.class));
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public C0CHE fetchGameIconInfo(String appId, boolean z) {
        InterfaceC1162704Zy<C0CHE> interfaceC1162704ZyIl1;
        C0CHE value;
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        C1460750o0U value2;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (z) {
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ == null || (interfaceC1162704ZyBl1 = c1462970o44LIZ.bl1()) == null || (value2 = interfaceC1162704ZyBl1.getValue()) == null || !Intrinsics.areEqual(value2.LIZ, appId)) {
                return null;
            }
            return new C0CHE(appId, value2.LIZIZ, value2.LIZLLL);
        }
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ == null || (interfaceC1162704ZyIl1 = c1929207aJLIZ.il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !Intrinsics.areEqual(value.LIZ, appId)) {
            return null;
        }
        return value;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService, com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService
    public void notifyStartLinkCastResult(boolean z, Surface surface, int i) {
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.notifyStartLinkCastResult(z, surface, i);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public InterfaceC1464990o7K createOpenJsFuncInject(final InterfaceC945780abt jsBridgeManager, final DataCenter dataCenter, final Context context) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        return new InterfaceC1464990o7K(jsBridgeManager, dataCenter, context) { // from class: X.0o79
            {
                Intrinsics.checkNotNullParameter(jsBridgeManager, "jsbridge");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(context, "context");
                InteractGameService.Companion.getClass();
                InteractGameService.diComponent.getClass();
            }
        };
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void handleAnchorPanelJSBInvoke(String method, JsonObject param, Function1<? super JsonObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            interfaceC1464820o73.getXplayGlobalService();
            XplayGlobalServiceImpl.LIZ.LJIILL(method, param, function1);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public boolean openMiniApp(Context context, String location, Map<String, String> liveParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(liveParams, "liveParams");
        if (!this.isAudienceMiniAppReady) {
            return false;
        }
        ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).openMountedMiniApp(location);
        return true;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Single<Boolean> showOpenGameAuthDialog(Context context, DataCenter dataCenter, C1463530o4y gameItem) {
        Single<Boolean> singleShowOpenGameAuthDialog;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 == null || (singleShowOpenGameAuthDialog = interfaceC1464820o73.showOpenGameAuthDialog(context, dataCenter, gameItem)) == null) {
            Single<Boolean> singleJust = Single.just(Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        return singleShowOpenGameAuthDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0o69] */
    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void startOpenPlatformSonicPlugin(final Context context, String appId, final InterfaceC1464940o7F interfaceC1464940o7F) {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        final DataCenter value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        InteractGameContext.o.getClass();
        if (InteractGameContext.Companion.LJIIIZ(appId)) {
            if (interfaceC1464940o7F != null) {
                interfaceC1464940o7F.onSuccess();
                return;
            }
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
            C1463530o4y c1463530o4yLIZLLL = C1951107dq.LIZLLL(value, appId);
            if (c1463530o4yLIZLLL != null) {
                realLaunchGame(c1463530o4yLIZLLL, interfaceC1464940o7F, context, value);
                return;
            }
            InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
            if (interfaceC1464820o73 == 0) {
                return;
            }
            interfaceC1464820o73.LIZ(context, appId, new InterfaceC1464210o64() { // from class: X.0o69
                @Override // X.InterfaceC1464210o64
                public final void onFail() {
                    InterfaceC1464940o7F interfaceC1464940o7F2 = interfaceC1464940o7F;
                    if (interfaceC1464940o7F2 != null) {
                        interfaceC1464940o7F2.LIZ(new Throwable("load sonic plugin failed：game not found"));
                    }
                }

                @Override // X.InterfaceC1464210o64
                public final void LIZ(C1463530o4y gameItem) {
                    Intrinsics.checkNotNullParameter(gameItem, "gameItem");
                    this.LIZ.realLaunchGame(gameItem, interfaceC1464940o7F, context, value);
                }
            });
            return;
        }
        if (interfaceC1464940o7F != null) {
            interfaceC1464940o7F.LIZ(new Throwable("load sonic plugin failed：dataCenter is null"));
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public AbstractC1464670o6o getAnchorGameWidget(InterfaceC639450Ovs interfaceC639450Ovs, Room room, Fragment fragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            return interfaceC1464850o76.getAnchorGameWidget(interfaceC639450Ovs, room, fragment, fragmentManager);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public C078W getOpenPlatformBehavior(Context context, DataCenter dataCenter, Function2<? super InteractEntranceCell, ? super C1462380o37, ? extends C078W> behaviorFactory, C078A createFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(behaviorFactory, "behaviorFactory");
        Intrinsics.checkNotNullParameter(createFactory, "createFactory");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.LIZLLL(context, dataCenter, behaviorFactory, createFactory);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Observable<C12M5<C2441309ai>> notifyServerGameStart(long j, long j2, String str, long j3) {
        String str2 = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game/status/start: gameId ");
        sb.append(j);
        sb.append(", roomId: ");
        sb.append(j2);
        sb.append(", gameToken: ");
        sb.append(j3);
        ALogger.d("InteractGameService", StringBuilderCache.release(sb));
        BroadcastGameApi broadcastGameApi = (BroadcastGameApi) LiveClient.get().getService(BroadcastGameApi.class);
        if (str2 == null) {
            str2 = "";
        }
        return broadcastGameApi.notifyServerGameStart(j, j2, str2, j3);
    }

    public final void realLaunchGame(C1463530o4y c1463530o4y, InterfaceC1464940o7F interfaceC1464940o7F, Context context, DataCenter dataCenter) {
        c1463530o4y.getClass();
        c1463530o4y.p = "invite";
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).tryGetSwitchGameConfirmDialog(c1463530o4y, context, dataCenter, new ALambdaS304S0300000_30(c1463530o4y, interfaceC1464940o7F, dataCenter, 4), new ALambdaS861S0100000_30(interfaceC1464940o7F, 330));
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void tryGetSwitchGameConfirmDialog(C1463530o4y gameItem, Context context, DataCenter dataCenter, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        InterfaceC1464850o76 interfaceC1464850o76 = this.gameAnchorService;
        if (interfaceC1464850o76 != null) {
            interfaceC1464850o76.tryGetSwitchGameConfirmDialog(gameItem, context, dataCenter, onSuccess, onFail);
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public void confirmGameException(Context ctx, DataCenter dataCenter, C1463530o4y gameItem, boolean z, Throwable e) {
        Dialog dialog;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof ApiException) && ((ApiException) e).getErrorCode() == 4014029) {
            WeakReference<Dialog> weakReference = this.exceptionDialog;
            if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                return;
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(ctx, 0);
            builder.LIZ.LIZ = 0;
            builder.LJFF(R.string.__res_0x7f11b37e);
            builder.LJI(R.string.__res_0x7f11b383);
            builder.LIZIZ(0, R.string.__res_0x7f11b380, new ACListenerS7S0310000_30(e, gameItem, dataCenter, z, 1));
            builder.LIZ.LJIIJJI = false;
            LiveDialog liveDialogLIZ = builder.LIZ();
            this.exceptionDialog = new WeakReference<>(liveDialogLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void confirmGameStartFailed(android.content.Context r6, com.bytedance.ies.sdk.widgets.DataCenter r7, X.C1463530o4y r8, int r9, java.lang.Throwable r10, kotlin.jvm.functions.Function0<kotlin.Unit> r11) {
        /*
            r5 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "gameItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 4014029(0x3d3fcd, float:5.624853E-39)
            if (r9 != r0) goto L53
            r1 = 2131866498(0x7f11b382, float:1.9367012E38)
        L1c:
            r4 = 2131866495(0x7f11b37f, float:1.9367006E38)
        L1f:
            com.bytedance.android.livesdk.widget.LiveDialog$Builder r3 = new com.bytedance.android.livesdk.widget.LiveDialog$Builder
            r2 = 0
            r3.<init>(r6, r2)
            X.0BfA r0 = r3.LIZ
            r0.LIZ = r2
            r3.LJFF(r1)
            r0 = 2131866499(0x7f11b383, float:1.9367014E38)
            r3.LJI(r0)
            Y.ACListenerS107S0300000_30 r1 = new Y.ACListenerS107S0300000_30
            r0 = 2
            r1.<init>(r10, r8, r7, r0)
            r0 = 1
            r3.LIZIZ(r0, r4, r1)
            X.0BfA r0 = r3.LIZ
            r0.LJIIJJI = r2
            if (r11 == 0) goto L4f
            Y.ACListenerS554S0100000_30 r1 = new Y.ACListenerS554S0100000_30
            r0 = 29
            r1.<init>(r11, r0)
            r0 = 2131866497(0x7f11b381, float:1.936701E38)
            r3.LIZIZ(r2, r0, r1)
        L4f:
            r3.LJII()
            return
        L53:
            r1 = 2131866494(0x7f11b37e, float:1.9367004E38)
            if (r9 == r0) goto L1c
            r4 = 2131866496(0x7f11b380, float:1.9367008E38)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.InteractGameService.confirmGameStartFailed(android.content.Context, com.bytedance.ies.sdk.widgets.DataCenter, X.0o4y, int, java.lang.Throwable, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService
    public Observable<C12M5<C2501709kS>> notifyServerGameStop(long j, long j2, long j3, String str, boolean z, int i, long j4) {
        String str2 = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("game/status/stop: gameId ");
        sb.append(j);
        sb.append(", roomId: ");
        sb.append(j2);
        sb.append(", gameToken: ");
        sb.append(j4);
        sb.append(", stopReason: ");
        sb.append(i);
        ALogger.d("InteractGameService", StringBuilderCache.release(sb));
        BroadcastGameApi broadcastGameApi = (BroadcastGameApi) LiveClient.get().getService(BroadcastGameApi.class);
        if (str2 == null) {
            str2 = "";
        }
        return broadcastGameApi.notifyServerGameStop(j, j2, j3, str2, z, i, j4);
    }
}
