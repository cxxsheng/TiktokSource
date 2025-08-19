package com.bytedance.android.gamecp.live_impl;

import X.AnonymousClass1208;
import X.C07F3;
import X.C0AED;
import X.C0PIR;
import X.C1627510sLS;
import X.C1753206n1;
import X.C183P;
import X.C183Q;
import X.C1921440zzX;
import X.C19646911n6;
import X.C19647211n9;
import X.C19650211nd;
import X.C19650311ne;
import X.C19650511ng;
import X.C19650611nh;
import X.C19698611vR;
import X.C19699211vX;
import X.C19699911ve;
import X.C19700811vn;
import X.C19701811vx;
import X.C19701911vy;
import X.C19703411wD;
import X.C19776212Iz;
import X.C1EWE;
import X.C2420709Tu;
import X.C2439409aP;
import X.C2440309aY;
import X.C646030PFm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC19606011gV;
import X.InterfaceC19700111vg;
import X.InterfaceC2344361Gj1;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.GamePromoteBizMode;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.GamePropIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceFromType;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.host_api.model.introducecard.ReserveIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.intruducecard2.IntroduceDispatchStrategyV2;
import com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.gamecp.live_impl.toolbar.AnchorToolbarView;
import com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView;
import com.bytedance.android.gamecp.live_impl.utils.CardDynamicReporter;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOpt;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOptV2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCpLiveServiceImpl implements InterfaceC19606011gV {
    public static final C19703411wD Companion = new Object() { // from class: X.11wD
    };
    public Disposable dismissed;

    @Override // X.InterfaceC19606011gV
    public void showInstallIntroCard(String roomId, String gameId, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public Object getGameCpRoomControllerProvider() {
        return C19699911ve.LIZIZ;
    }

    public Map<String, String> getToolbarInstantParams() {
        return new LinkedHashMap();
    }

    public GameCpLiveServiceImpl() {
        C2439409aP.LJ.LIZIZ();
        C2420709Tu.LIZ();
    }

    @Override // X.InterfaceC19606011gV
    public C0AED getPromoteGame() {
        return C19650211nd.LJII("", "", "DEFAULT");
    }

    @Override // X.InterfaceC19606011gV
    public GameIntroduceCardItem getCardData() {
        InterfaceC1162204Zt<GameIntroduceCardItem> interfaceC1162204ZtFl1;
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162204ZtFl1 = c19699211vXDataContext.fl1()) != null) {
            return interfaceC1162204ZtFl1.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC19606011gV
    public String getJumpGameDetailId() {
        String str;
        C0AED c0aedLJII = C19650211nd.LJII("", "", "DEFAULT");
        if (c0aedLJII == null || (str = c0aedLJII.c) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public List<String> getPendingIntroduceCardMessage() {
        C19650511ng c19650511ng = RoomContext.g1;
        C19699911ve.LIZIZ.getClass();
        String str = C19699911ve.LIZJ;
        String str2 = C19699911ve.LIZLLL;
        String strName = C19699911ve.LJ.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null) {
            return roomContextLIZIZ.f5520m;
        }
        return null;
    }

    @Override // X.InterfaceC19606011gV
    public boolean hasToolbarShow() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162204ZtDl1 = c19699211vXDataContext.dl1()) != null) {
            return interfaceC1162204ZtDl1.getValue().booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public boolean isCardVisible() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162204ZtGl1 = c19699211vXDataContext.gl1()) != null) {
            return interfaceC1162204ZtGl1.getValue().booleanValue();
        }
        return false;
    }

    public boolean isPOI() {
        C0AED c0aedLIZJ = C19650211nd.LIZJ();
        if (c0aedLIZJ != null) {
            return Intrinsics.areEqual(c0aedLIZJ.g, GamePromoteBizMode.POI.getValue());
        }
        return false;
    }

    @Override // X.InterfaceC19606011gV
    public boolean isPreviewMergeInteract() {
        if (HostProxy.getHostService().getLiveService().isPreviewMergeInteract() && new SettingKey<Boolean>() { // from class: X.0FqN
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onAnchorClickToolbarIcon() {
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            View view = ((GamePromoteRoomController) iLiveRoomControllerLJFF).l;
            if (view instanceof AnchorToolbarView) {
                ((AnchorToolbarView) view).LIZ();
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onAnchorPreRequestTransferPage() {
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            View view = ((GamePromoteRoomController) iLiveRoomControllerLJFF).l;
            if (view instanceof AnchorToolbarView) {
                view.getClass();
            }
        }
    }

    private final C19699211vX dataContext() {
        String strLIZ;
        GamePromoteRoomController gamePromoteRoomController;
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        C1627510sLS c1627510sLS = null;
        if ((iLiveRoomControllerLJFF instanceof GamePromoteRoomController) && (gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJFF) != null) {
            C19647211n9 c19647211n9 = C19699211vX.P0;
            String str = gamePromoteRoomController.g;
            String str2 = gamePromoteRoomController.h;
            c19647211n9.getClass();
            strLIZ = C19647211n9.LIZ(str, str2);
        } else {
            strLIZ = null;
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(strLIZ);
        if (c1627510sLSLJFF instanceof C19699211vX) {
            c1627510sLS = c1627510sLSLJFF;
        }
        return (C19699211vX) c1627510sLS;
    }

    @Override // X.InterfaceC19606011gV
    public int getAllChannelInstallEnable() {
        if (!HostProxy.getHostService().getLiveService().LIZIZ()) {
            return 0;
        }
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
        if (roomContextLIZIZ != null) {
            return roomContextLIZIZ.H;
        }
        return 1;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public String getCurrentGameId() {
        GamePromoteRoomController gamePromoteRoomController;
        String str;
        String str2;
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        String str3 = null;
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJFF;
        } else {
            gamePromoteRoomController = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentGameId: currentRoomId=");
        if (gamePromoteRoomController != null) {
            str = gamePromoteRoomController.g;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" and currentUniqueKey=");
        if (gamePromoteRoomController != null) {
            str3 = gamePromoteRoomController.h;
        }
        sb.append(str3);
        StringBuilderCache.release(sb);
        C0AED c0aedLIZJ = C19650211nd.LIZJ();
        if (c0aedLIZJ == null || (str2 = c0aedLIZJ.c) == null) {
            return "";
        }
        return str2;
    }

    @Override // X.InterfaceC19606011gV
    public void onDetailPageCreate() {
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
        if (roomContextLIZIZ != null) {
            if (roomContextLIZIZ.H == 0) {
                roomContextLIZIZ.I++;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("详情页打开 全渠道是否关闭:");
            sb.append(roomContextLIZIZ.H);
            sb.append(" 打开详情页次数");
            sb.append(roomContextLIZIZ.I);
            C1EWE.LIZIZ(3, "GameCPLiveImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC19606011gV
    public void onDetailPageDestroy() {
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
        if (roomContextLIZIZ != null) {
            if (roomContextLIZIZ.H == 0) {
                roomContextLIZIZ.I--;
            }
            if (roomContextLIZIZ.I == 0) {
                roomContextLIZIZ.H = 1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("详情页关闭 全渠道是否关闭:");
            sb.append(roomContextLIZIZ.H);
            sb.append(" 打开详情页次数");
            sb.append(roomContextLIZIZ.I);
            C1EWE.LIZIZ(3, "GameCPLiveImpl", StringBuilderCache.release(sb));
        }
    }

    private final ILiveRoomControllerProvider.ProviderSource getSource(String str) {
        if (Intrinsics.areEqual("PREVIEW", str)) {
            return ILiveRoomControllerProvider.ProviderSource.PREVIEW;
        }
        return ILiveRoomControllerProvider.ProviderSource.DEFAULT;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void reportCardDynamicEvent(HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        reportFullLinkEvent(params);
    }

    @Override // X.InterfaceC19606011gV
    public void excExitRoomActionBySetting(String roomId) {
        ICurrentInteractionUiAction currentInteractionUiAction;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
        if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
            currentInteractionUiAction.excActionBySetting(roomId);
        }
    }

    @Override // X.InterfaceC19606011gV
    public void inDegradeScene(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c19699211vXDataContext.p.LIZ(c19699211vXDataContext, C19699211vX.V0[14])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC19606011gV
    public void onDialogVisibilityChange(boolean z) {
        if (z) {
            C07F3.LIZLLL().LIZ();
        } else {
            C07F3.LIZLLL().LJFF();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onInteractionVisibilityChanged(boolean z) {
        C19699211vX c19699211vXDataContext;
        if (new SettingKey<Boolean>() { // from class: X.0FqU
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && (c19699211vXDataContext = dataContext()) != null) {
            c19699211vXDataContext.d = z;
        }
    }

    @Override // X.InterfaceC19606011gV
    public void onRoomExit(long j) {
        HostProxy.getHostService().getLiveService().onRoomExit(j);
        Disposable disposable = this.dismissed;
        if (disposable != null) {
            disposable.dispose();
        }
        this.dismissed = null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void preloadImage(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        C19699911ve.LIZIZ.getClass();
        String str = C19699911ve.LIZJ;
        String str2 = C19699911ve.LIZLLL;
        C19698611vR.LIZ(str, str2, "DEFAULT").LJ(str, "im", str2, "DEFAULT", imageUrl);
    }

    @Override // X.InterfaceC19606011gV
    public void reportFullLinkEvent(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            HashMap<String, String> map = new HashMap<>();
            map.putAll(params);
            ((GamePromoteRoomController) iLiveRoomControllerLJFF).C.LIZ(map);
        }
    }

    @Override // X.InterfaceC19606011gV
    public void setAutoIntroGameId(String gameId) {
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl1;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162204ZtAl1 = c19699211vXDataContext.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(gameId);
        }
    }

    @Override // X.InterfaceC19606011gV
    public void setAutoIntroGameName(String gameName) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c19699211vXDataContext.f3995m.LIZ(c19699211vXDataContext, C19699211vX.V0[6])) != null) {
            interfaceC1162304Zu.setValue(gameName);
        }
    }

    @Override // X.InterfaceC19606011gV
    public void setGameDetailDismissed(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c19699211vXDataContext.f3996t.LIZ(c19699211vXDataContext, C19699211vX.V0[16])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC19606011gV
    public void showInteractionAndEnterRoom(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HostProxy.getHostService().getLiveService().showInteractionAndEnterRoom(roomId);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void isCleanModeChange(boolean z) {
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            GamePromoteRoomController gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJFF;
            gamePromoteRoomController.getClass();
            C19650511ng c19650511ng = RoomContext.g1;
            String str = gamePromoteRoomController.g;
            String str2 = gamePromoteRoomController.h;
            String strName = gamePromoteRoomController.i.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            if (roomContextLIZIZ != null) {
                roomContextLIZIZ.F = z;
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onOrientationChange(int i) {
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            GamePromoteRoomController gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJFF;
            gamePromoteRoomController.getClass();
            C19650511ng c19650511ng = RoomContext.g1;
            String str = gamePromoteRoomController.g;
            String str2 = gamePromoteRoomController.h;
            String strName = gamePromoteRoomController.i.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            if (roomContextLIZIZ != null) {
                roomContextLIZIZ.B = true;
            }
            if (C19650511ng.LIZIZ(gamePromoteRoomController.g, gamePromoteRoomController.h, gamePromoteRoomController.i.name()) != null) {
                System.currentTimeMillis();
            }
        }
    }

    public String getPromoteInstanceIdByGameId(String str) {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        ArrayList<C0AED> value;
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
        if (roomContextLIZIZ != null && (interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && !value.isEmpty()) {
            Iterator<C0AED> it = value.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0AED next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0AED c0aed = next;
                if (Intrinsics.areEqual(c0aed.c, str)) {
                    String str2 = c0aed.o;
                    if (str2 == null) {
                        break;
                    }
                    return str2;
                }
            }
        }
        return "";
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public View getTrackRootView(String str) {
        GamePromoteRoomController gamePromoteRoomController;
        Map<String, ILiveRoomController> mapSnapshot = C19699911ve.LIZIZ.LIZ.snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        Iterator<Map.Entry<String, ILiveRoomController>> it = mapSnapshot.entrySet().iterator();
        while (it.hasNext()) {
            ILiveRoomController value = it.next().getValue();
            if (isPreviewMergeInteract() && (value instanceof GamePromoteRoomController) && (gamePromoteRoomController = (GamePromoteRoomController) value) != null && gamePromoteRoomController.i == ILiveRoomControllerProvider.ProviderSource.PREVIEW && str != null && str.equals(gamePromoteRoomController.h)) {
                return gamePromoteRoomController.l;
            }
        }
        return null;
    }

    @Override // X.InterfaceC19606011gV
    public void reportAiTaskEvent(Map<String, String> params) {
        long j;
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            CardDynamicReporter cardDynamicReporter = ((GamePromoteRoomController) iLiveRoomControllerLJFF).C;
            String str = params.get("timeInterval");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = params.get("status");
            if (str3 != null) {
                str2 = str3;
            }
            String str4 = params.get("hasError");
            String str5 = "false";
            if (str4 == null) {
                str4 = "false";
            }
            String str6 = params.get("inferenceSuccess");
            if (str6 != null) {
                str5 = str6;
            }
            cardDynamicReporter.getClass();
            HashMap map = new HashMap();
            map.put("timeInterval", str);
            map.put("status", str2);
            map.put("has_error", str4);
            map.put("inference_success", str5);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C19699211vX c19699211vX = (C19699211vX) cardDynamicReporter.LIZ.getValue();
            if (c19699211vX != null) {
                j = c19699211vX.L0;
            } else {
                j = 0;
            }
            map.put("duration", String.valueOf(jElapsedRealtime - j));
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJII("dygame_tech_ai_explain_task_status", map);
        }
    }

    @Override // X.InterfaceC19606011gV
    public void setAllChannelInstallEnable(int i) {
        C19650511ng c19650511ng = RoomContext.g1;
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
        if (roomContextLIZIZ != null) {
            if (roomContextLIZIZ.I > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("重复打开详情页，不需要重复赋值:");
                sb.append(roomContextLIZIZ.H);
                sb.append("打开详情页次数");
                sb.append(roomContextLIZIZ.I);
                C1EWE.LIZIZ(3, "GameCPLiveImpl", StringBuilderCache.release(sb));
                return;
            }
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ("", "", "DEFAULT");
            if (roomContextLIZIZ2 != null) {
                roomContextLIZIZ2.H = i;
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void injectPreviewData(Bundle businessBundle) {
        Intrinsics.checkNotNullParameter(businessBundle, "businessBundle");
        final String string = businessBundle.getString("room_id");
        final String string2 = businessBundle.getString("unique_key");
        final String string3 = businessBundle.getString("source");
        if (string != null && string.length() > 0 && string2 != null && string2.length() > 0 && string3 != null && string3.length() > 0) {
            RoomContext.g1.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(string, string2, string3);
            if (roomContextLIZIZ == null) {
                Pair pairLIZ = C183P.LIZ(new Function0<RoomContext>() { // from class: com.bytedance.android.gamecp.live_impl.GameCpLiveServiceImpl$injectPreviewData$pair$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ RoomContext invoke() {
                        RoomContext roomContext = new RoomContext();
                        C19650511ng c19650511ng = RoomContext.g1;
                        String str = string;
                        String str2 = string2;
                        String str3 = string3;
                        c19650511ng.getClass();
                        C183Q.LIZ(C19650511ng.LIZ(str, str2, str3), roomContext);
                        return roomContext;
                    }
                });
                roomContextLIZIZ = (RoomContext) pairLIZ.getFirst();
                roomContextLIZIZ.d = (Disposable) pairLIZ.getSecond();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : businessBundle.keySet()) {
                Object obj = businessBundle.get(str);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                linkedHashMap.put(str, obj);
            }
            roomContextLIZIZ.al1().setValue(linkedHashMap);
            RoomContext.g1.getClass();
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(string, string2, string3);
            if (roomContextLIZIZ2 != null) {
                roomContextLIZIZ2.V = false;
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onWebDialogShow(String str) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2440309aY c2440309aY;
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            View view = ((GamePromoteRoomController) iLiveRoomControllerLJFF).l;
            if (view instanceof AnchorToolbarView) {
                AnchorToolbarView anchorToolbarView = (AnchorToolbarView) view;
                if (Intrinsics.areEqual(str, anchorToolbarView.r) && anchorToolbarView.s > 0) {
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - anchorToolbarView.s)));
                    Pair[] pairArr = new Pair[2];
                    Integer numValueOf = null;
                    RoomContext.g1.getClass();
                    RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
                    if (roomContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZIZ.M.LIZ(roomContextLIZIZ, RoomContext.p1[9])) != null && (c2440309aY = (C2440309aY) interfaceC1162304Zu.getValue()) != null) {
                        numValueOf = Integer.valueOf(c2440309aY.b);
                    }
                    pairArr[0] = TuplesKt.to("container_type", String.valueOf(numValueOf));
                    pairArr[1] = TuplesKt.to("url", Uri.parse(str).getPath());
                    AnchorToolbarView.LIZLLL(anchorToolbarView, "open_promotion_page_finished", null, MapsKt__MapsKt.mapOf(pairArr), mapMapOf, null, 18);
                }
            }
        }
    }

    @Override // X.InterfaceC19606011gV
    public void reportJsbInvokeEvent(Map<String, String> params) {
        long j;
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            CardDynamicReporter cardDynamicReporter = ((GamePromoteRoomController) iLiveRoomControllerLJFF).C;
            String str = params.get("duration");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = params.get("jsbName");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = params.get(MiPushCommandMessage.KEY_REASON);
            if (str4 == null) {
                str4 = "";
            }
            String str5 = params.get("jsbDuration");
            if (str5 == null) {
                str5 = "";
            }
            String str6 = params.get("status");
            if (str6 != null) {
                str2 = str6;
            }
            cardDynamicReporter.getClass();
            if (Intrinsics.areEqual(str3, "game.getToolbarData")) {
                cardDynamicReporter.LIZJ = true;
            }
            HashMap map = new HashMap();
            map.put("status", str2);
            map.put("duration", str);
            map.put("jsb_name", str3);
            map.put(MiPushCommandMessage.KEY_REASON, str4);
            map.put("jsb_duration", str5);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C19699211vX c19699211vX = (C19699211vX) cardDynamicReporter.LIZ.getValue();
            if (c19699211vX != null) {
                j = c19699211vX.L0;
            } else {
                j = 0;
            }
            map.put("duration", String.valueOf(jElapsedRealtime - j));
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJII("dygame_tech_explain_dynamic_jsb_invoke", map);
        }
    }

    private final GameIntroduceCardItem transformGameIntroduceCardItem(JsonObject jsonObject) {
        IntroduceShowType introduceShowType;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JsonObject asJsonObject = jsonObject.get("introduceCard").getAsJsonObject();
        int asInt = jsonObject.get("fromType").getAsInt();
        int asInt2 = jsonObject.get("type").getAsInt();
        GameIntroduceCardItem gameIntroduceCardItem = new GameIntroduceCardItem();
        gameIntroduceCardItem.b = jsonObject;
        gameIntroduceCardItem.e = asInt2;
        Intrinsics.checkNotNull(asJsonObject);
        gameIntroduceCardItem.setIntroduceCardNew(C1753206n1.LIZ(asJsonObject));
        if (asInt == IntroduceFromType.ENTER.getType()) {
            introduceShowType = IntroduceShowType.MANUAL;
        } else if (asInt == IntroduceFromType.AI.getType()) {
            introduceShowType = IntroduceShowType.AUTO;
        } else if (asInt == IntroduceFromType.TIMER.getType()) {
            introduceShowType = IntroduceShowType.TIMER;
        } else if (asInt == IntroduceFromType.RULE.getType()) {
            introduceShowType = IntroduceShowType.RULE;
        } else {
            introduceShowType = IntroduceShowType.MANUAL;
        }
        Intrinsics.checkNotNullParameter(introduceShowType, "<set-?>");
        gameIntroduceCardItem.g = introduceShowType;
        String strLIZ = C1753206n1.LIZ(asJsonObject);
        if (strLIZ != null) {
            String strOptString2 = null;
            try {
                JSONObject jSONObject = new JSONObject(strLIZ);
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("game_info");
                if (jSONObjectOptJSONObject3 != null) {
                    strOptString = jSONObjectOptJSONObject3.optString("game_id");
                } else {
                    strOptString = null;
                }
                gameIntroduceCardItem.z = strOptString;
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("game_info");
                if (jSONObjectOptJSONObject4 != null) {
                    strOptString2 = jSONObjectOptJSONObject4.optString("game_name");
                }
                gameIntroduceCardItem.p = strOptString2;
                if (asInt2 == IntroduceCardType.PROP.getType() && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("prop")) != null) {
                    GamePropIntroduceCardItem gamePropIntroduceCardItem = new GamePropIntroduceCardItem();
                    gamePropIntroduceCardItem.f = jSONObjectOptJSONObject2.optString("prop_id");
                    gamePropIntroduceCardItem.e = jSONObjectOptJSONObject2.optString("prop_name");
                    gameIntroduceCardItem.i = gamePropIntroduceCardItem;
                }
                if (asInt2 == IntroduceCardType.RESERVE.getType() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("reserve")) != null) {
                    ReserveIntroduceCardItem reserveIntroduceCardItem = new ReserveIntroduceCardItem();
                    reserveIntroduceCardItem.p = jSONObjectOptJSONObject.optInt("reserve_status");
                    gameIntroduceCardItem.j = reserveIntroduceCardItem;
                    return gameIntroduceCardItem;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.liv8.gam69", "tra2gaint15carit", "org/json/JSONException", ProfileManager.VERSION);
                HashMap map = new HashMap();
                map.put("status", "show json catch");
                map.put("from", "jsb");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                map.put(MiPushCommandMessage.KEY_REASON, message);
                reportFullLinkEvent(map);
            }
        }
        return gameIntroduceCardItem;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onMoveToFold(boolean z, int i) {
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            View view = ((GamePromoteRoomController) iLiveRoomControllerLJFF).l;
            if (view instanceof AudienceToolbarView) {
                view.getClass();
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void setParentView(View parentView, Boolean bool) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            GamePromoteRoomController gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJFF;
            gamePromoteRoomController.getClass();
            View view = gamePromoteRoomController.l;
            if (view instanceof AnchorToolbarView) {
                AnchorToolbarView anchorToolbarView = (AnchorToolbarView) view;
                anchorToolbarView.getClass();
                anchorToolbarView.e = parentView;
                anchorToolbarView.g = bool;
            }
        }
    }

    private final void updateCardItem(GameIntroduceCardItem gameIntroduceCardItem, boolean z) {
        InterfaceC1162204Zt<GameIntroduceCardItem> interfaceC1162204ZtFl1;
        InterfaceC1162204Zt<GameIntroduceCardItem> interfaceC1162204ZtFl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        C19650511ng c19650511ng = RoomContext.g1;
        C19699911ve.LIZIZ.getClass();
        String str = C19699911ve.LIZJ;
        String strName = C19699911ve.LJ.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str, strName);
        if (roomContextLIZIZ != null && (interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1()) != null) {
            interfaceC1162204ZtHl1.setValue(Boolean.valueOf(z));
        }
        C19699211vX c19699211vXDataContext = dataContext();
        if (c19699211vXDataContext != null && (interfaceC1162204ZtEl1 = c19699211vXDataContext.el1()) != null) {
            interfaceC1162204ZtEl1.setValue(Boolean.valueOf(z));
        }
        if (z) {
            if (gameIntroduceCardItem != null && c19699211vXDataContext != null && (interfaceC1162204ZtFl12 = c19699211vXDataContext.fl1()) != null) {
                interfaceC1162204ZtFl12.setValue(gameIntroduceCardItem);
                return;
            }
            return;
        }
        if (c19699211vXDataContext == null || (interfaceC1162204ZtFl1 = c19699211vXDataContext.fl1()) == null) {
            return;
        }
        interfaceC1162204ZtFl1.setValue(new GameIntroduceCardItem());
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onReplaceResult(boolean z, int i) {
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
            View view = ((GamePromoteRoomController) iLiveRoomControllerLJFF).l;
            if (view instanceof AnchorToolbarView) {
                AnchorToolbarView anchorToolbarView = (AnchorToolbarView) view;
                if (z) {
                    anchorToolbarView.LJI();
                    if (i != -1) {
                        try {
                            AnchorToolbarView.LJ(1, String.valueOf(i));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.to.anc8", "orepres", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return;
                }
                anchorToolbarView.getClass();
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public Pair<Boolean, String> getIntroduceCardEnterData(String roomId, final Function2<? super C19701811vx, ? super Boolean, Unit> callback) {
        String str;
        final String str2;
        Pair<Boolean, String> pair;
        PromoteCardLoadOpt promoteCardLoadOptLJIIJJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RoomContext.g1.getClass();
        final RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, "", "DEFAULT");
        String string = null;
        if (roomContextLIZIZ != null) {
            str = roomContextLIZIZ.l;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            if (roomContextLIZIZ != null) {
                str2 = roomContextLIZIZ.l;
            } else {
                str2 = null;
            }
            Intrinsics.checkNotNull(str2);
        } else {
            C19699911ve.LIZIZ.getClass();
            str2 = C19699911ve.LIZLLL;
        }
        if (roomContextLIZIZ != null && (interfaceC1162204ZtZk1 = roomContextLIZIZ.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
        }
        ILiveRoomController controller = C19699911ve.LIZIZ.getController(roomId, str2, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
        if (controller instanceof GamePromoteRoomController) {
            InterfaceC19700111vg interfaceC19700111vg = ((GamePromoteRoomController) controller).n;
            if (interfaceC19700111vg != null && (promoteCardLoadOptLJIIJJI = interfaceC19700111vg.LJIIJJI()) != null) {
                pair = promoteCardLoadOptLJIIJJI.LIZ(C19699911ve.LIZJ, new Function3<GameIntroduceCardItem, Boolean, Pair<? extends Long, ? extends Long>, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.GameCpLiveServiceImpl$getIntroduceCardEnterData$cacheAvailable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(GameIntroduceCardItem gameIntroduceCardItem, Boolean bool, Pair<? extends Long, ? extends Long> pair2) {
                        GameIntroduceCardItem gameIntroduceCardItem2 = gameIntroduceCardItem;
                        boolean zBooleanValue = bool.booleanValue();
                        Intrinsics.checkNotNullParameter(pair2, "<unused var>");
                        String string2 = null;
                        if (gameIntroduceCardItem2 != null) {
                            C19701811vx c19701811vx = new C19701811vx();
                            String str3 = str2;
                            RoomContext roomContext = roomContextLIZIZ;
                            c19701811vx.LJFF = true;
                            c19701811vx.LJI = str3;
                            if (roomContext != null) {
                                string2 = Long.valueOf(roomContext.w).toString();
                            }
                            c19701811vx.LJII = string2;
                            c19701811vx.LIZ = gameIntroduceCardItem2.e;
                            c19701811vx.LIZJ = gameIntroduceCardItem2.getIntroduceCardNew();
                            c19701811vx.LIZLLL = gameIntroduceCardItem2.f;
                            c19701811vx.LIZIZ = gameIntroduceCardItem2.f5505m;
                            c19701811vx.LJ = gameIntroduceCardItem2.n;
                            callback.invoke(c19701811vx, Boolean.valueOf(zBooleanValue));
                        } else {
                            C19701811vx c19701811vx2 = new C19701811vx();
                            String str4 = str2;
                            RoomContext roomContext2 = roomContextLIZIZ;
                            c19701811vx2.LJFF = true;
                            c19701811vx2.LIZLLL = zBooleanValue;
                            c19701811vx2.LJI = str4;
                            if (roomContext2 != null) {
                                string2 = Long.valueOf(roomContext2.w).toString();
                            }
                            c19701811vx2.LJII = string2;
                            callback.invoke(c19701811vx2, Boolean.valueOf(zBooleanValue));
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                pair = new Pair<>(Boolean.FALSE, "cardLoadOpt_not_init");
            }
            if (Intrinsics.areEqual(pair.getSecond(), "map_value_empty")) {
                C19701811vx c19701811vx = new C19701811vx();
                c19701811vx.LJFF = true;
                c19701811vx.LIZLLL = false;
                c19701811vx.LJI = str2;
                if (roomContextLIZIZ != null) {
                    string = Long.valueOf(roomContextLIZIZ.w).toString();
                }
                c19701811vx.LJII = string;
                callback.invoke(c19701811vx, Boolean.FALSE);
            } else if (!pair.getFirst().booleanValue()) {
                C19701811vx c19701811vx2 = new C19701811vx();
                c19701811vx2.LJFF = false;
                c19701811vx2.LIZLLL = false;
                c19701811vx2.LJI = str2;
                if (roomContextLIZIZ != null) {
                    string = Long.valueOf(roomContextLIZIZ.w).toString();
                }
                c19701811vx2.LJII = string;
                callback.invoke(c19701811vx2, Boolean.FALSE);
                return pair;
            }
            return pair;
        }
        return new Pair<>(Boolean.FALSE, "cardLoadOpt_not_init");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onCardDataRaw(String str, final long j) {
        Long roomId;
        String string;
        Unit unit = null;
        try {
            if (((int) j) != -1) {
                roomId = Long.valueOf(j);
            } else {
                Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                if (roomLIZJ != null) {
                    roomId = roomLIZJ.getRoomId();
                } else {
                    roomId = null;
                }
            }
            C19650511ng c19650511ng = RoomContext.g1;
            if (roomId == null || (string = roomId.toString()) == null) {
                string = "";
            }
            c19650511ng.getClass();
            Object objLIZIZ = C19650511ng.LIZIZ(string, "", "DEFAULT");
            if (objLIZIZ == null) {
                objLIZIZ = C183P.LIZ(new Function0<RoomContext>() { // from class: com.bytedance.android.gamecp.live_impl.GameCpLiveServiceImpl$onCardDataRaw$1$roomContextPair$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ RoomContext invoke() {
                        RoomContext roomContext = new RoomContext();
                        C183Q.LIZ(Long.valueOf(j), roomContext);
                        return roomContext;
                    }
                }).getFirst();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gameCP receive backend data.start roomId=");
            sb.append(j);
            sb.append(",dataContext=");
            sb.append(objLIZIZ);
            C1EWE.LIZIZ(4, "game-promote-backend", StringBuilderCache.release(sb));
            if (str != null) {
                ((RoomContext) objLIZIZ).R = SystemClock.elapsedRealtime();
                C19701911vy c19701911vy = (C19701911vy) GsonHelper.get().fromJson(str, C19701911vy.class);
                ((RoomContext) objLIZIZ).S = SystemClock.elapsedRealtime();
                String strValueOf = String.valueOf(j);
                c19650511ng.getClass();
                RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(strValueOf, "", "DEFAULT");
                if (roomContextLIZIZ != null) {
                    if (!(c19701911vy instanceof C19701911vy)) {
                        c19701911vy = null;
                    }
                    roomContextLIZIZ.P = c19701911vy;
                    roomContextLIZIZ.N = true;
                    Function1<? super C19701911vy, Unit> function1 = roomContextLIZIZ.Q;
                    if (function1 != null) {
                        function1.invoke(c19701911vy);
                    }
                    roomContextLIZIZ.Q = null;
                }
                C1EWE.LIZIZ(6, "GameCp", "onCardDataRaw success");
                unit = Unit.INSTANCE;
            } else {
                C1EWE.LIZIZ(6, "GameCp", "onCardDataRaw return empty data.");
                String strValueOf2 = String.valueOf(j);
                c19650511ng.getClass();
                RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(strValueOf2, "", "DEFAULT");
                if (roomContextLIZIZ2 != null) {
                    roomContextLIZIZ2.P = null;
                    roomContextLIZIZ2.N = true;
                    Function1<? super C19701911vy, Unit> function12 = roomContextLIZIZ2.Q;
                    if (function12 != null) {
                        function12.invoke(null);
                    }
                    roomContextLIZIZ2.Q = null;
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.gam69", "ocardra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void preloadGamePromoteCardIcon(String str, String str2, String str3) {
        C19698611vR.LIZ(str, str2, str3).LJ(str, "enter", str2, str3, null);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void fillGameCpTrackAttrMap(Map<String, String> trackAttrMap, String str, boolean z) {
        Intrinsics.checkNotNullParameter(trackAttrMap, "trackAttrMap");
        C19650211nd.LIZ(str, trackAttrMap, z);
    }

    @Override // X.InterfaceC19606011gV
    public boolean canAutoIntro(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ != null) {
            return roomContextLIZIZ.c;
        }
        return false;
    }

    @Override // X.InterfaceC19606011gV
    public JSONObject getJumpExtra(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ != null) {
            return roomContextLIZIZ.f5517O;
        }
        return null;
    }

    @Override // X.InterfaceC19606011gV
    public Map<String, Object> getPreviewTrackParams(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        return HostProxy.getHostService().getLiveService().getPreviewTrackParams(roomId, uniqueKey, source);
    }

    @Override // X.InterfaceC19606011gV
    public boolean isGameCPRoom(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ != null) {
            return roomContextLIZIZ.b;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void onAudienceClickMoreIcon(Context context, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            str2 = "PREVIEW";
        } else {
            str2 = "DEFAULT";
        }
        C19646911n6.LIZ.LIZ(context, false, "", str, str2, false);
    }

    @Override // X.InterfaceC19606011gV
    public Map<String, Object> getInjectPreviewData(String roomId, String uniqueKey, String source) {
        InterfaceC1162204Zt<Map<String, Object>> interfaceC1162204ZtAl1;
        Map<String, Object> value;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ == null || (interfaceC1162204ZtAl1 = roomContextLIZIZ.al1()) == null || (value = interfaceC1162204ZtAl1.getValue()) == null) {
            return new LinkedHashMap();
        }
        return value;
    }

    @Override // X.InterfaceC19606011gV
    public ArrayList<C0AED> getSimpleGameInfoList(String roomId, String uniqueKey, String source) {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ != null && (interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1()) != null) {
            return interfaceC1162204ZtCl1.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC19606011gV
    public JsonObject getToolbarData(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, "", "DEFAULT");
        if (roomContextLIZIZ != null) {
            JsonObject jsonObject = roomContextLIZIZ.K;
            if (jsonObject != null) {
                jsonObject.addProperty("isAudienceEntranceShow", Boolean.valueOf(roomContextLIZIZ.L));
            }
            return jsonObject;
        }
        return null;
    }

    @Override // X.InterfaceC19606011gV
    public boolean hasInvokePreviewAction(String roomId, String uniqueKey, String source) {
        boolean z;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ != null) {
            z = roomContextLIZIZ.V;
            if (!z) {
            }
            return z;
        }
        z = false;
        RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ2 != null) {
            roomContextLIZIZ2.V = true;
        }
        return z;
    }

    @Override // X.InterfaceC19606011gV
    public boolean isCardFromEnter(String roomID, String uniqueKey, String source) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        C19699211vX.P0.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(roomID, uniqueKey));
        if (!(c1627510sLSLJFF instanceof C19699211vX)) {
            c1627510sLSLJFF = null;
        }
        C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
        if (c19699211vX != null && (interfaceC1162204ZtBl1 = c19699211vX.bl1()) != null) {
            return interfaceC1162204ZtBl1.getValue().booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public Object getPreloadToolbarHandler(String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveRoomController iLiveRoomControllerLJI = C19699911ve.LIZIZ.LJI(roomId, uniqueKey, getSource(source));
        if (iLiveRoomControllerLJI instanceof GamePromoteRoomController) {
            GamePromoteRoomController gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJI;
            gamePromoteRoomController.getClass();
            if (C19650611nh.LIZ(gamePromoteRoomController.g, gamePromoteRoomController.h, gamePromoteRoomController.i.name()) == null) {
                gamePromoteRoomController.k = (Disposable) C183P.LIZ(new ALambdaS870S0100000_39(gamePromoteRoomController, 155)).getSecond();
            }
            final String str = gamePromoteRoomController.g;
            final String str2 = gamePromoteRoomController.h;
            final String strName = gamePromoteRoomController.i.name();
            return new IToolbarHandler(str, str2, strName) { // from class: X.0QER
                public final String LIZ;
                public final String LIZIZ;
                public final String LIZJ;
                public C0QES LIZLLL;

                @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler
                public final boolean onClick() {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler
                public final void onDestroy() {
                    C0QEQ c0qeq;
                    C0QES c0qes = this.LIZLLL;
                    if (c0qes != null && (c0qeq = c0qes.c) != null && !c0qeq.isCleared()) {
                        c0qes.c.c = 0L;
                        C0QEQ c0qeq2 = c0qes.c;
                        c0qeq2.d = false;
                        c0qeq2.b = 0L;
                        c0qes.b.dispose();
                        c0qes.c.onCleared();
                    }
                    this.LIZLLL = null;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler
                public final View getView(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (this.LIZLLL == null) {
                        this.LIZLLL = new C0QES(context, this.LIZ, this.LIZIZ, this.LIZJ);
                    }
                    C0QES c0qes = this.LIZLLL;
                    Intrinsics.checkNotNull(c0qes);
                    return c0qes;
                }

                {
                    Intrinsics.checkNotNullParameter(str, "roomId");
                    Intrinsics.checkNotNullParameter(str2, "uniqueKey");
                    Intrinsics.checkNotNullParameter(strName, "source");
                    this.LIZ = str;
                    this.LIZIZ = str2;
                    this.LIZJ = strName;
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public Pair<Boolean, Boolean> isGameCpToolbarShowSuccess(String roomId, String uniqueKey, String source) {
        ILiveRoomControllerProvider.ProviderSource providerSource;
        boolean hasSHow;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual("PREVIEW", source)) {
            providerSource = ILiveRoomControllerProvider.ProviderSource.PREVIEW;
        } else {
            providerSource = ILiveRoomControllerProvider.ProviderSource.DEFAULT;
        }
        ILiveRoomController iLiveRoomControllerLJI = C19699911ve.LIZIZ.LJI(roomId, uniqueKey, providerSource);
        if (iLiveRoomControllerLJI instanceof GamePromoteRoomController) {
            GamePromoteRoomController gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJI;
            boolean z = gamePromoteRoomController.v;
            View view = gamePromoteRoomController.l;
            if (view instanceof AudienceToolbarView) {
                hasSHow = ((AudienceToolbarView) view).getHasSHow();
            } else {
                hasSHow = false;
            }
            return new Pair<>(Boolean.valueOf(z), Boolean.valueOf(hasSHow));
        }
        Boolean bool = Boolean.FALSE;
        return new Pair<>(bool, bool);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public Boolean isIntroducingCardManually(String str, String str2, String source) {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
        Intrinsics.checkNotNullParameter(source, "source");
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C19650511ng c19650511ng = RoomContext.g1;
            C19699911ve.LIZIZ.getClass();
            String str3 = C19699911ve.LIZJ;
            String str4 = C19699911ve.LIZLLL;
            String strName = C19699911ve.LJ.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str3, str4, strName);
            if (roomContextLIZIZ == null || (interfaceC1162204ZtHl12 = roomContextLIZIZ.hl1()) == null) {
                return null;
            }
            return interfaceC1162204ZtHl12.getValue();
        }
        C19650511ng c19650511ng2 = RoomContext.g1;
        if (str == null) {
            str = "";
        }
        c19650511ng2.getClass();
        RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(str, str2, source);
        if (roomContextLIZIZ2 == null || (interfaceC1162204ZtHl1 = roomContextLIZIZ2.hl1()) == null) {
            return null;
        }
        return interfaceC1162204ZtHl1.getValue();
    }

    @Override // X.InterfaceC19606011gV
    public void checkIntroduceStatus(String roomId, String uniqueKey, String source) {
        boolean z;
        InterfaceC19700111vg interfaceC19700111vg;
        InterfaceC2344361Gj1 interfaceC2344361Gj1LJIIJ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveRoomController iLiveRoomControllerLJI = C19699911ve.LIZIZ.LJI(roomId, uniqueKey, getSource(source));
        if (iLiveRoomControllerLJI instanceof GamePromoteRoomController) {
            GamePromoteRoomController gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJI;
            gamePromoteRoomController.getClass();
            C19650511ng c19650511ng = RoomContext.g1;
            String str = gamePromoteRoomController.g;
            String str2 = gamePromoteRoomController.h;
            String strName = gamePromoteRoomController.i.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            if (roomContextLIZIZ != null && (interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1()) != null && interfaceC1162204ZtHl1.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (gamePromoteRoomController.B) {
                if (!z) {
                    if (gamePromoteRoomController.A) {
                        InterfaceC19700111vg interfaceC19700111vg2 = gamePromoteRoomController.n;
                        if (interfaceC19700111vg2 != null && (interfaceC2344361Gj1LJIIJ = gamePromoteRoomController.LJIIJ()) != null) {
                            interfaceC2344361Gj1LJIIJ.requestDismiss(interfaceC19700111vg2);
                        }
                        GameCPLogger.LIZJ("CardLoadOpt", "status error: requestDismiss");
                    }
                } else if (!gamePromoteRoomController.A) {
                    InterfaceC19700111vg interfaceC19700111vg3 = gamePromoteRoomController.n;
                    if (interfaceC19700111vg3 != null) {
                        interfaceC19700111vg3.LJIIL(Boolean.FALSE);
                    }
                    GameCPLogger.LIZJ("CardLoadOpt", "status error: try load widget");
                }
            }
            if (gamePromoteRoomController.f5515t && !z && (interfaceC19700111vg = gamePromoteRoomController.n) != null) {
                interfaceC19700111vg.LJIILLIIL();
            }
            gamePromoteRoomController.y = true;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:5:0x0015, B:8:0x001b, B:9:0x002a, B:11:0x002e, B:13:0x0032, B:14:0x0036, B:26:0x0062, B:47:0x00a0, B:49:0x00a4, B:29:0x006b, B:32:0x0074, B:35:0x007d, B:41:0x008f, B:43:0x0093, B:38:0x0086, B:44:0x0097, B:15:0x0039, B:17:0x003d, B:18:0x004a, B:20:0x004e, B:22:0x0054, B:23:0x0059, B:25:0x005f, B:53:0x00ad, B:54:0x00bd), top: B:59:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:5:0x0015, B:8:0x001b, B:9:0x002a, B:11:0x002e, B:13:0x0032, B:14:0x0036, B:26:0x0062, B:47:0x00a0, B:49:0x00a4, B:29:0x006b, B:32:0x0074, B:35:0x007d, B:41:0x008f, B:43:0x0093, B:38:0x0086, B:44:0x0097, B:15:0x0039, B:17:0x003d, B:18:0x004a, B:20:0x004e, B:22:0x0054, B:23:0x0059, B:25:0x005f, B:53:0x00ad, B:54:0x00bd), top: B:59:0x0015 }] */
    @Override // X.InterfaceC19606011gV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void hideIntroduceCard(com.google.gson.JsonObject r10, boolean r11, boolean r12) {
        /*
            r9 = this;
            java.lang.String r0 = "durationTrackExtra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.11ve r0 = X.C19699911ve.LIZIZ
            com.bytedance.android.livesdkapi.room.controller.ILiveRoomController r3 = r0.LJFF()
            boolean r0 = r3 instanceof com.bytedance.android.gamecp.live_impl.GamePromoteRoomController
            if (r0 == 0) goto Ld7
            com.bytedance.android.gamecp.live_impl.GamePromoteRoomController r3 = (com.bytedance.android.gamecp.live_impl.GamePromoteRoomController) r3
            r3.getClass()
            r5 = 0
            X.11vX r1 = r3.p     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r2 = "getAsString(...)"
            if (r1 == 0) goto L2a
            java.lang.String r0 = "active_type"
            com.google.gson.JsonElement r0 = r10.get(r0)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> Lc1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> Lc1
            r1.W = r0     // Catch: java.lang.Throwable -> Lc1
        L2a:
            X.11vX r0 = r3.p     // Catch: java.lang.Throwable -> Lc1
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.W     // Catch: java.lang.Throwable -> Lc1
            if (r1 == 0) goto L39
            int r0 = r1.hashCode()     // Catch: java.lang.Throwable -> Lc1
            switch(r0) {
                case -1662794083: goto L62;
                case -30165644: goto L6b;
                case 106069776: goto L74;
                case 346872340: goto L7d;
                case 1060960531: goto L86;
                case 1919805572: goto L97;
                default: goto L39;
            }     // Catch: java.lang.Throwable -> Lc1
        L39:
            X.11vX r0 = r3.p     // Catch: java.lang.Throwable -> Lc1
            if (r0 == 0) goto L4a
            java.lang.String r0 = "duration_type"
            com.google.gson.JsonElement r0 = r10.get(r0)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> Lc1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)     // Catch: java.lang.Throwable -> Lc1
        L4a:
            X.11vX r0 = r3.p     // Catch: java.lang.Throwable -> Lc1
            if (r0 == 0) goto L59
            java.util.Map r1 = r0.Zk1()     // Catch: java.lang.Throwable -> Lc1
            if (r1 == 0) goto L59
            com.bytedance.android.gamecp.common.track.GamecpTracker r0 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZ     // Catch: java.lang.Throwable -> Lc1
            com.bytedance.android.gamecp.common.track.GamecpTracker.LJJIJIIJIL(r1)     // Catch: java.lang.Throwable -> Lc1
        L59:
            X.11vg r1 = r3.n     // Catch: java.lang.Throwable -> Lc1
            boolean r0 = r1 instanceof com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2     // Catch: java.lang.Throwable -> Lc1
            if (r0 == 0) goto Lab
            com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2 r1 = (com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2) r1     // Catch: java.lang.Throwable -> Lc1
            goto La8
        L62:
            java.lang.String r0 = "anchor_close_live"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lc1
            if (r0 != 0) goto La0
            goto L39
        L6b:
            java.lang.String r0 = "leave_live"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lc1
            if (r0 != 0) goto La0
            goto L39
        L74:
            java.lang.String r0 = "other"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lc1
            if (r0 != 0) goto La0
            goto L39
        L7d:
            java.lang.String r0 = "anchor_close_ad"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lc1
            if (r0 != 0) goto L8f
            goto L39
        L86:
            java.lang.String r0 = "auto_disappear"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lc1
            if (r0 != 0) goto L8f
            goto L39
        L8f:
            X.11vX r1 = r3.p     // Catch: java.lang.Throwable -> Lc1
            if (r1 == 0) goto L39
            r0 = 0
            r1.f3993X = r0     // Catch: java.lang.Throwable -> Lc1
            goto L39
        L97:
            java.lang.String r0 = "user_close"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lc1
            if (r0 != 0) goto La0
            goto L39
        La0:
            X.11vX r1 = r3.p     // Catch: java.lang.Throwable -> Lc1
            if (r1 == 0) goto L39
            r0 = 1
            r1.f3993X = r0     // Catch: java.lang.Throwable -> Lc1
            goto L39
        La8:
            if (r1 == 0) goto Lab
            goto Lad
        Lab:
            r0 = r5
            goto Lbd
        Lad:
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r3 = r1.n     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r4 = ""
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r11)     // Catch: java.lang.Throwable -> Lc1
            r8 = 26
            r7 = r5
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView.LJI(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lc1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc1
        Lbd:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lc1
            goto Ld4
        Lc1:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.liv8.gam85"
            java.lang.String r0 = "hideIntroduceCard"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Ld4:
            r9.updateCardItem(r5, r12)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.GameCpLiveServiceImpl.hideIntroduceCard(com.google.gson.JsonObject, boolean, boolean):void");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void sendGameCpToolbarCancelEvent(String roomId, String uniqueKey, String source) {
        ILiveRoomControllerProvider.ProviderSource providerSource;
        String str;
        Boolean boolValueOf;
        ILiveRoomControllerProvider.ProviderSource providerSource2;
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual("PREVIEW", source)) {
            providerSource = ILiveRoomControllerProvider.ProviderSource.PREVIEW;
        } else {
            providerSource = ILiveRoomControllerProvider.ProviderSource.DEFAULT;
        }
        ILiveRoomController iLiveRoomControllerLJI = C19699911ve.LIZIZ.LJI(roomId, uniqueKey, providerSource);
        if (iLiveRoomControllerLJI instanceof GamePromoteRoomController) {
            GamePromoteRoomController gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJI;
            gamePromoteRoomController.getClass();
            RoomContext.g1.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
            C0AED c0aedLJII = C19650211nd.LJII(roomId, uniqueKey, source);
            if (c0aedLJII == null || (str = c0aedLJII.c) == null) {
                str = "";
            }
            if (roomContextLIZIZ != null) {
                boolValueOf = Boolean.valueOf(roomContextLIZIZ.B);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(source, "PREVIEW")) {
                providerSource2 = ILiveRoomControllerProvider.ProviderSource.PREVIEW;
            } else {
                providerSource2 = ILiveRoomControllerProvider.ProviderSource.DEFAULT;
            }
            Pair[] pairArr = new Pair[4];
            String str2 = "0";
            pairArr[0] = TuplesKt.to("is_from_im", "0");
            if (providerSource2 != null && C19650311ne.LIZIZ(providerSource2)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[1] = TuplesKt.to("is_livecell_report", obj);
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                str2 = ProfileManager.VERSION;
            }
            pairArr[2] = TuplesKt.to("screen_orientation_change", str2);
            pairArr[3] = TuplesKt.to("status", "2");
            C0PIR.LIZ("dygame_tech_promote_icon_show", str, MapsKt__MapsKt.hashMapOf(pairArr));
            View view = gamePromoteRoomController.l;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView");
            ((AudienceToolbarView) view).setHasSHow(false);
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(roomId, uniqueKey, source);
            if (roomContextLIZIZ2 != null) {
                roomContextLIZIZ2.L = false;
            }
        }
    }

    @Override // X.InterfaceC19606011gV
    public void showIntroduceCard(JsonObject initialData, boolean z, boolean z2) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(initialData, "initialData");
        try {
            C19699911ve c19699911ve = C19699911ve.LIZIZ;
            ILiveRoomController iLiveRoomControllerLJFF = c19699911ve.LJFF();
            if (iLiveRoomControllerLJFF instanceof GamePromoteRoomController) {
                GameIntroduceCardItem gameIntroduceCardItemTransformGameIntroduceCardItem = transformGameIntroduceCardItem(initialData);
                int i = C19700811vn.LIZ[gameIntroduceCardItemTransformGameIntroduceCardItem.g.ordinal()];
                String str = "card_update_from_im";
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                str = "card_update_from_rule_downloading";
                            }
                        } else {
                            str = "card_update_from_timer";
                        }
                    } else {
                        str = "card_update_from_auto";
                    }
                }
                c19699911ve.getClass();
                gameIntroduceCardItemTransformGameIntroduceCardItem.setRoomID(C19699911ve.LIZJ);
                ((GamePromoteRoomController) iLiveRoomControllerLJFF).LJIL(gameIntroduceCardItemTransformGameIntroduceCardItem, str, z);
                updateCardItem(gameIntroduceCardItemTransformGameIntroduceCardItem, z2);
            } else {
                HashMap map = new HashMap();
                map.put("status", "controller error");
                map.put("from", "jsb");
                map.put(MiPushCommandMessage.KEY_REASON, iLiveRoomControllerLJFF.getClass().getSimpleName());
                reportFullLinkEvent(map);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.gam69", "showIntroduceCard", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HashMap map2 = new HashMap();
            map2.put("status", "show catch");
            map2.put("from", "jsb");
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            map2.put(MiPushCommandMessage.KEY_REASON, message);
            reportFullLinkEvent(map2);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void sendResultGameStatus(Context mContext, boolean z, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        C19646911n6.LJ(mContext, z, str, z2);
    }

    @Override // X.InterfaceC19606011gV
    public Pair<Boolean, String> getCachedIconBitmap(String roomId, String uniqueKey, String source, Function1<? super CloseableReference<CloseableImage>, Unit> callback) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C19698611vR.LIZ(roomId, uniqueKey, source);
        return PromoteCardLoadOptV2.LIZLLL(roomId, uniqueKey, source, callback);
    }

    @Override // X.InterfaceC19606011gV
    public void parseToolbarData(long j, String uniqueKey, String str, CompositeDisposable disposable) {
        Room roomLIZJ;
        Long roomId;
        LiveToolbarData toolbarData;
        List<ToolbarComponentData> toolbarDataList;
        Object next;
        String extraData;
        Object objCreateFailure;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        boolean z;
        Integer numValueOf;
        boolean z2;
        boolean z3;
        JsonElement jsonElement2;
        boolean z4;
        Long roomId2;
        String name = str;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        if (Intrinsics.areEqual(name, "PREVIEW")) {
            roomLIZJ = HostProxy.getHostService().getLiveService().LJJJJZ(j, uniqueKey, name);
        } else {
            roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        }
        if (roomLIZJ == null || (roomId2 = roomLIZJ.getRoomId()) == null || j != roomId2.longValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter room: ");
            sb.append(j);
            sb.append(", live room data: ");
            if (roomLIZJ != null) {
                roomId = roomLIZJ.getRoomId();
            } else {
                roomId = null;
            }
            sb.append(roomId);
            C1EWE.LIZIZ(6, "game-promote", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parseToolbarData roomId: ");
        sb2.append(j);
        sb2.append(", uniqueKey:");
        sb2.append(uniqueKey);
        sb2.append(" name:");
        sb2.append(name);
        C1EWE.LIZIZ(4, "game-promote-life", StringBuilderCache.release(sb2));
        if (roomLIZJ != null && (toolbarData = roomLIZJ.getToolbarData()) != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
            Iterator<T> it = toolbarDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ToolbarComponentData) next).getId() == 5) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ToolbarComponentData toolbarComponentData = (ToolbarComponentData) next;
            if (toolbarComponentData != null && (extraData = toolbarComponentData.getExtraData()) != null) {
                try {
                    JsonElement jsonElement3 = C19776212Iz.LIZLLL.parse(extraData);
                    if (jsonElement3 != null) {
                        asJsonObject = jsonElement3.getAsJsonObject();
                    } else {
                        asJsonObject = null;
                    }
                    C19650511ng c19650511ng = RoomContext.g1;
                    String strValueOf = String.valueOf(j);
                    c19650511ng.getClass();
                    RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(strValueOf, uniqueKey, name);
                    if (roomContextLIZIZ != null) {
                        roomContextLIZIZ.K = asJsonObject;
                    }
                    reportFullLinkEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "toolbar parse"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, String.valueOf(asJsonObject))));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.gam69", "patoo2d", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (asJsonObject != null && (jsonElement = asJsonObject.get("game_info")) != null) {
                    ArrayList<C0AED> arrayList = (ArrayList) GsonHelper.get().fromJson(GsonHelper.get().toJson(jsonElement), new TypeToken<ArrayList<C0AED>>() { // from class: X.11w1
                    }.getType());
                    C19646911n6.LIZJ(arrayList, roomLIZJ, null, false, false);
                    if (name.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        name = "DEFAULT";
                    }
                    Object objLIZIZ = C19650511ng.LIZIZ(String.valueOf(j), uniqueKey, name);
                    if (objLIZIZ == null) {
                        String strLIZ = C19650511ng.LIZ(String.valueOf(j), uniqueKey, name);
                        Pair pairLIZ = C183P.LIZ(new ALambdaS132S1000000_39(strLIZ, 8));
                        objLIZIZ = pairLIZ.getFirst();
                        ((RoomContext) objLIZIZ).d = (Disposable) pairLIZ.getSecond();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("enter room: roomContext==null, uniqueKey=");
                        sb3.append(strLIZ);
                        sb3.append(",roomContext=");
                        sb3.append(objLIZIZ);
                        C1EWE.LIZIZ(4, "game-promote-life", StringBuilderCache.release(sb3));
                        if (Intrinsics.areEqual(name, "DEFAULT")) {
                            disposable.add((Disposable) pairLIZ.getSecond());
                        }
                    }
                    if (arrayList != null) {
                        ((RoomContext) objLIZIZ).cl1().setValue(arrayList);
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1 = ((RoomContext) objLIZIZ).hl1();
                        if (!arrayList.isEmpty()) {
                            Iterator<C0AED> it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                if (it2.next().k) {
                                    z4 = true;
                                    break;
                                }
                            }
                            z4 = false;
                            interfaceC1162204ZtHl1.setValue(Boolean.valueOf(z4));
                        } else {
                            z4 = false;
                            interfaceC1162204ZtHl1.setValue(Boolean.valueOf(z4));
                        }
                        Result.m1865boximpl(objCreateFailure);
                        return;
                    }
                    if (((RoomContext) objLIZIZ).hl1().getValue().booleanValue() && Intrinsics.areEqual(name, "PREVIEW")) {
                        JsonElement jsonElement4 = asJsonObject.get("introduce_dispatch_strategy");
                        if (jsonElement4 != null) {
                            ((RoomContext) objLIZIZ).q = (IntroduceDispatchStrategyV2) GsonHelper.get().fromJson(jsonElement4, IntroduceDispatchStrategyV2.class);
                        }
                        if (new SettingKey<Boolean>() { // from class: X.0Fqk
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            C19698611vR.LIZ(String.valueOf(j), uniqueKey, name).LJ(String.valueOf(j), "enter", uniqueKey, name, null);
                        }
                    }
                    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("ai_intro_status");
                    if (asJsonObject2 != null && (jsonElement2 = asJsonObject2.get("game")) != null) {
                        numValueOf = Integer.valueOf(jsonElement2.getAsInt());
                    } else {
                        numValueOf = null;
                    }
                    RoomContext roomContext = (RoomContext) objLIZIZ;
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    roomContext.c = z2;
                    RoomContext roomContext2 = (RoomContext) objLIZIZ;
                    if (arrayList != null && (!arrayList.isEmpty())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    roomContext2.b = z3;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("enter room: ");
                    sb4.append(j);
                    sb4.append(", strategy=");
                    sb4.append(((RoomContext) objLIZIZ).q);
                    sb4.append(" ,canIntro=");
                    sb4.append(((RoomContext) objLIZIZ).c);
                    sb4.append(",isGameRoom =");
                    sb4.append(((RoomContext) objLIZIZ).b);
                    C1EWE.LIZIZ(4, "game-promote-life", StringBuilderCache.release(sb4));
                    if (C1921440zzX.LIZ.getValue().booleanValue() && ((RoomContext) objLIZIZ).c && !((RoomContext) objLIZIZ).hl1().getValue().booleanValue()) {
                        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                        if (iGameCPService != null) {
                            iGameCPService.LLZILL(appContext, j, uniqueKey, name);
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Result.m1865boximpl(objCreateFailure);
                    return;
                }
                C19646911n6.LIZJ(null, roomLIZJ, null, false, false);
            }
        }
    }

    @Override // X.InterfaceC19606011gV
    public void onRoomEnter(Context context, final long j, String str, final String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        preloadGamePromoteCardIcon(String.valueOf(j), uniqueKey, source);
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("LIVE_PREVIEW_INTERACT_LEAVE_METHOD").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.dismissed = AnonymousClass1208.LIZJ(observableObserveOn, new Function1<GamecpSubscriberJsEvent, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.GameCpLiveServiceImpl.onRoomEnter.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(GamecpSubscriberJsEvent gamecpSubscriberJsEvent) {
                GameCpLiveServiceImpl.this.excExitRoomActionBySetting(String.valueOf(j));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService
    public void roomEnterGameCpForPreload(String roomId, String anchorId, String enterFrom, String gameId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        PromoteCardLoadOpt promoteCardLoadOpt = new PromoteCardLoadOpt();
        PromoteCardLoadOpt.LJIIIIZZ.put(roomId, promoteCardLoadOpt);
        promoteCardLoadOpt.LIZIZ(roomId, anchorId, enterFrom, gameId, uniqueKey);
    }

    @Override // X.InterfaceC19606011gV
    public void setAutoIntroGameIdForPreview(String gameId, String gameName, String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        C19699211vX.P0.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(roomId, uniqueKey));
        if (!(c1627510sLSLJFF instanceof C19699211vX)) {
            c1627510sLSLJFF = null;
        }
        C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
        if (c19699211vX != null) {
            c19699211vX.al1().setValue(gameId);
            ((InterfaceC1162304Zu) c19699211vX.f3995m.LIZ(c19699211vX, C19699211vX.V0[6])).setValue(gameName);
        }
    }

    @Override // X.InterfaceC19606011gV
    public void setImageLoadReason(Integer num, String str, String str2, String str3, String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (num != null && num.intValue() != -1) {
            int iIntValue = num.intValue();
            if (roomContextLIZIZ != null) {
                roomContextLIZIZ.f5518X = iIntValue;
            }
        }
        if (str != null && roomContextLIZIZ != null) {
            roomContextLIZIZ.b1 = str;
        }
        if (str2 != null && roomContextLIZIZ != null) {
            roomContextLIZIZ.f5519Y = str2;
        }
        if (str3 != null && roomContextLIZIZ != null) {
            roomContextLIZIZ.Z = str3;
        }
    }
}
