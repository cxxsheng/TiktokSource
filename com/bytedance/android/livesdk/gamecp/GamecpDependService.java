package com.bytedance.android.livesdk.gamecp;

import X.C04PB;
import X.C04YG;
import X.C07NN;
import X.C07YI;
import X.C0C7G;
import X.C0PLY;
import X.C0QIS;
import X.C1139804Rd;
import X.C1415510mpW;
import X.C1415560mpb;
import X.C1416260mqj;
import X.C1450890nka;
import X.C1452480nn9;
import X.C1460440nzz;
import X.C1460450o00;
import X.C1460460o01;
import X.C1460520o07;
import X.C1484910odS;
import X.C1526605rZ;
import X.C1566205xx;
import X.C1578100r3l;
import X.C1578450r4K;
import X.C1596160rWt;
import X.C1673506aA;
import X.C1713006gX;
import X.C1921907Xy;
import X.C1939507by;
import X.C2359291HGy;
import X.C284110Ay6;
import X.C308880Bwx;
import X.C468020IGv;
import X.C636990Oru;
import X.C914310Zn8;
import X.C937180aO1;
import X.C937190aO2;
import X.InterfaceC1095690eVg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1236290iAS;
import X.InterfaceC1407830md8;
import X.InterfaceC1408120mdb;
import X.InterfaceC1415550mpa;
import X.InterfaceC1416530mrA;
import X.InterfaceC1449520niN;
import X.InterfaceC1460480o03;
import X.InterfaceC1460490o04;
import X.InterfaceC1460500o05;
import X.InterfaceC1460980o0r;
import X.InterfaceC1484970odY;
import X.InterfaceC1585630rFu;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS14S0001000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IGameCPPreviewService;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.panel.IPanelService;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.module.RoomService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.gamecp.IAiService;
import com.bytedance.android.livesdkapi.service.gamecp.IDialogLandScapeParam;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.android.livesdkapi.service.gamecp.IHybridService;
import com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService;
import com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService;
import com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService;
import com.bytedance.android.livesdkapi.service.gamecp.ILiveRoomLandScapeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import java.io.File;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class GamecpDependService implements IGamecpDependService {
    public C1460520o07 a;
    public AiService b;
    public C914310Zn8 c;
    public C1460440nzz d;
    public C1460460o01 e;
    public C1460450o00 f;
    public C636990Oru g;
    public LiveMultiLinkService h;
    public int i;
    public InterfaceC1460490o04 j;

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void gamePrivacyMonitorEnsureRelease() {
        C1450890nka.LIZ("jsb_call_pause", null);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getIfClearModeValueWithClick() {
        return ClearScreenLogUtils.Companion.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getIfClearModeValueWithIntroCardShow() {
        return ClearScreenLogUtils.Companion.LIZIZ();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getLiveSdkVersion() {
        return String.valueOf(C468020IGv.LIZ);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final long getStartRoomTime() {
        return LiveStartRoomOptUtils.getStartRoomTime();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean isNewLandscape() {
        return LandscapeNewStyleUtils.LIZIZ();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final int getCurrentScene() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final ILiveFloatViewService getLiveFloatViewService() {
        if (this.c == null) {
            this.c = new C914310Zn8();
        }
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0o01] */
    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final InterfaceC1460980o0r getLiveIMService() {
        if (this.e == null) {
            this.e = new InterfaceC1460980o0r() { // from class: X.0o01
                @Override // X.InterfaceC1460980o0r
                public final void LIZIZ(long j, OnMessageListener listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    IMessageManager iMessageManagerLIZJ = C1461740o25.LIZJ(j);
                    if (iMessageManagerLIZJ != null) {
                        iMessageManagerLIZJ.removeMessageListener(listener);
                    }
                }

                @Override // X.InterfaceC1460980o0r
                public final void LIZ(long j, String messageType, C1461000o0t listener) {
                    Intrinsics.checkNotNullParameter(messageType, "messageType");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    IMessageManager iMessageManagerLIZJ = C1461740o25.LIZJ(j);
                    if (iMessageManagerLIZJ != null) {
                        iMessageManagerLIZJ.addMessageListener(messageType, listener);
                    }
                }
            };
        }
        return this.e;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0o00] */
    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final InterfaceC1095690eVg getLiveMiniGamePlayService() {
        if (this.f == null) {
            this.f = new InterfaceC1095690eVg() { // from class: X.0o00
                @Override // X.InterfaceC1095690eVg
                public final void LIZIZ(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).preloadOpenPlatformGame(schema);
                }

                @Override // X.InterfaceC1095690eVg
                public final void LIZ(String schema, Map<String, ? extends Object> startParmaMap) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(startParmaMap, "startParmaMap");
                    ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).openOpenPlatformGame(schema, startParmaMap);
                }
            };
        }
        return this.f;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Oru] */
    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final ILiveMonitorService getLiveMonitorService() {
        if (this.g == null) {
            this.g = new ILiveMonitorService() { // from class: X.0Oru
                @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService
                public final Double getCpuRate() {
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        return Double.valueOf(iPerformanceManager.getCpuRate());
                    }
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService
                public final Double getGpuUsed() {
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        return Double.valueOf(iPerformanceManager.getGpuUsed());
                    }
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService
                public final Float getTemperature() {
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        return Float.valueOf(iPerformanceManager.getTemperature());
                    }
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService
                public final void onModuleStop(String name) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        iPerformanceManager.onModuleStop(name);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService
                public final void onModuleStart(String name, Map<String, String> extra) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        iPerformanceManager.onModuleStart(name, extra);
                    }
                }
            };
        }
        return this.g;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final ILiveMultiLinkService getLiveMultiLinkService() {
        if (this.h == null) {
            this.h = new LiveMultiLinkService();
        }
        return this.h;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0nzz] */
    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final ILiveRoomLandScapeService getLiveRoomLandScapeService() {
        if (this.d == null) {
            this.d = new ILiveRoomLandScapeService() { // from class: X.0nzz
                @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveRoomLandScapeService
                public final void dismissDialog(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    MatchRoomLandScapeAnimUtil.LIZ.LJI(key);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveRoomLandScapeService
                public final void showDialog(String key, DialogFragment dialogFragment, Integer num) {
                    int iLIZJ;
                    Intrinsics.checkNotNullParameter(key, "key");
                    if ((!(dialogFragment instanceof IDialogLandScapeParam) || (iLIZJ = ((IDialogLandScapeParam) dialogFragment).getActualContentWidth()) <= 0) && (num == null || num.intValue() == -1 || (iLIZJ = num.intValue()) <= 0)) {
                        iLIZJ = C1621630sBy.LIZJ(375.0f);
                    }
                    MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                    Integer numValueOf = Integer.valueOf(iLIZJ);
                    matchRoomLandScapeAnimUtil.getClass();
                    MatchRoomLandScapeAnimUtil.LJIJJ(key, dialogFragment, numValueOf);
                }
            };
        }
        return this.d;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Map<String, Object> getLiveSettingMap() {
        SettingCacheV2.LIZ.getClass();
        return SettingCacheV2.LIZJ();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean userNameIsProtected() {
        InterfaceC1460480o03 interfaceC1460480o03 = C1526605rZ.LIZ;
        if (interfaceC1460480o03 == null || !interfaceC1460480o03.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final IAiService getAiService() {
        if (this.b == null) {
            this.b = new AiService();
        }
        AiService aiService = this.b;
        Intrinsics.checkNotNull(aiService);
        return aiService;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Long getGameCategoryId() {
        IGameCPPreviewService gameCPPreviewService = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getGameCPPreviewService();
        if (gameCPPreviewService != null) {
            return gameCPPreviewService.getCategoryId();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0o07] */
    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final IHybridService getHybridService() {
        if (this.a == null) {
            this.a = new IHybridService() { // from class: X.0o07
                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final List<Object> getBehaviorList() {
                    return ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getBehaviorList();
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final void initAnnie() {
                    ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).initAnnie();
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final void closeWebDialog() {
                    RxBus.LIZJ().LIZ(new C1460550o0A());
                    Annie.LIZ(null);
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final void activateGeckoResource(final Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (C1460540o09.LIZ.getValue().LIZIZ()) {
                        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0o08
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1540640q5L c1540640q5L;
                                List<String> listLIZ;
                                try {
                                    String webcastAccessKey = LiveResourcesDistribution.INSTANCE.getWebcastAccessKey();
                                    listLIZ = C1460540o09.LIZ.getValue().LIZ();
                                    c1540640q5L = new C1540640q5L(context, webcastAccessKey);
                                } catch (Throwable th) {
                                    th = th;
                                    c1540640q5L = null;
                                }
                                try {
                                    C788390UpW.LIZ(c1540640q5L, listLIZ);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.b.a.li.g.bu.GPGeckoHelper$activateGeckoResource$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        String message = th.getMessage();
                                        if (message == null) {
                                            message = "";
                                        }
                                        ALogger.e("GPGeckoHelper", "fail to activate GameCP gecko Resource, error msg: ".concat(message));
                                    } finally {
                                        if (c1540640q5L != null) {
                                            c1540640q5L.LIZJ();
                                        }
                                    }
                                }
                            }
                        });
                    }
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk factory) {
                    Intrinsics.checkNotNullParameter(factory, "factory");
                    return ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(factory);
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final Observable<C18485075s> registerJsEventSubscriber(String eventName) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(eventName);
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final Long getGeckoLatestChannelVersion(String str) {
                    String webcastAccessKey = LiveResourcesDistribution.INSTANCE.getWebcastAccessKey();
                    String str2 = GeckoGlobalManager.inst().getAccessKeyDirs().get(webcastAccessKey);
                    if (str2 != null) {
                        return ResLoadUtils.getLatestChannelVersion(new File(str2), webcastAccessKey, str);
                    }
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final <T> void sendEventToAllJsBridges(String event, T t2) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges(event, t2);
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridCard(context, uri, commonLifecycle);
                }

                @Override // com.bytedance.android.livesdkapi.service.gamecp.IHybridService
                public final HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    return ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).showHybridDialog(context, uri, commonLifecycle);
                }
            };
        }
        C1460520o07 c1460520o07 = this.a;
        Intrinsics.checkNotNull(c1460520o07);
        return c1460520o07;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getPreviewEventLiveType() {
        LiveMode previewLiveMode;
        IGameCPPreviewService gameCPPreviewService = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getGameCPPreviewService();
        if (gameCPPreviewService != null) {
            previewLiveMode = gameCPPreviewService.getPreviewLiveMode();
        } else {
            previewLiveMode = null;
        }
        return C0C7G.LIZ(previewLiveMode);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean isAnchor() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            return interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean isEqualOnVoice() {
        InterfaceC1162204Zt<Room> room;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        return LinkMicPlayMode.isEqualOnVoice(value);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getEventLiveType() {
        LiveMode value;
        Room currentRoom;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        LiveMode streamType = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) == null || (value = interfaceC1702306eoYl1.getValue()) == null) {
            ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
            if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
                streamType = currentRoom.getStreamType();
            }
            value = streamType;
        }
        return C0C7G.LIZ(value);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getFunctionType() {
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 4) {
            if (currentScene == 5) {
                return "radio";
            }
            if (currentScene != 12) {
                switch (currentScene) {
                    case 8:
                        return "radio";
                    case 9:
                        return "ktv";
                    case 10:
                        return "watch";
                    default:
                        return "";
                }
            }
            return "party";
        }
        return "audience";
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getGamePromoteSceneSub() {
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epRo1;
        PreviewSourceParam value;
        String gamePromoteSceneSub;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702406epRo1 = roomContextLIZLLL.ro1()) == null || (value = interfaceC1702406epRo1.getValue()) == null || (gamePromoteSceneSub = value.getGamePromoteSceneSub()) == null) {
            return "";
        }
        return gamePromoteSceneSub;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getLiveTypeForH5() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        LiveMode streamType;
        int i;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (streamType = value.getStreamType()) != null && (i = C04PB.LIZ[streamType.ordinal()]) != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "third_party";
                    }
                    return UGCMonitor.TYPE_VIDEO;
                }
                return "screen_record";
            }
            return "audio";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean hasFullWatchRight() {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null) {
            value = interfaceC1162704ZyYl1.getValue();
        }
        return C07NN.LIZLLL(value).Dg(PaidSceneEnum.PAID_ROOM, null);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean hasToolbarShow() {
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
        InterfaceC1618680s7D value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epNl1 = roomContextLIZLLL.nl1()) != null && (value = interfaceC1702406epNl1.getValue()) != null) {
            return value.oe(5);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean isLivePlayerClientMute() {
        ILiveFloatViewService liveFloatViewService = getLiveFloatViewService();
        if (liveFloatViewService != null && liveFloatViewService.isFloatViewShowing()) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService == null) {
                return false;
            }
            return iLiveVideoFloatWindowService.isFloatWindowMute();
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient == null) {
            return false;
        }
        return currentClient.isMute();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void muteLivePlayerClient() {
        ILiveFloatViewService liveFloatViewService = getLiveFloatViewService();
        if (liveFloatViewService != null && ((C914310Zn8) liveFloatViewService).isFloatViewShowing()) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.toggleLiveAudio(true);
            }
        } else {
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null) {
                currentClient.mute("GamecpDependService.muteLivePlayerClient");
            }
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            roomContextLIZLLL.l6 = false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void unMuteLivePlayerClient() {
        ILiveFloatViewService liveFloatViewService = getLiveFloatViewService();
        if (liveFloatViewService != null && ((C914310Zn8) liveFloatViewService).isFloatViewShowing()) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.toggleLiveAudio(false);
            }
        } else {
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null) {
                currentClient.unmute("GamecpDependService.unMuteLivePlayerClient");
            }
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            roomContextLIZLLL.l6 = true;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Map<String, Object> getAdLogExtra() {
        boolean z;
        List<String> listLIZIZ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String isOtherChannel = LiveAdLog.inst().getIsOtherChannel();
            if (isOtherChannel == null) {
                isOtherChannel = "natural";
            }
            linkedHashMap.put("isOtherChannel", isOtherChannel);
            String adId = LiveAdLog.inst().getAdId();
            if (adId == null) {
                adId = "";
            }
            linkedHashMap.put("adId", adId);
            linkedHashMap.put("logExtra", LiveAdLog.inst().getLogExtra());
            String creativeId = LiveAdLog.inst().getCreativeId();
            Intrinsics.checkNotNullExpressionValue(creativeId, "getCreativeId(...)");
            boolean z2 = false;
            if (creativeId.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String creativeId2 = LiveAdLog.inst().getCreativeId();
                Intrinsics.checkNotNullExpressionValue(creativeId2, "getCreativeId(...)");
                linkedHashMap.put("creativeId", Long.valueOf(Long.parseLong(creativeId2)));
                long j = 0;
                String string = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    string = Long.valueOf(value.getId()).toString();
                }
                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                if (string != null) {
                    j = Long.parseLong(string);
                }
                C1484910odS enterRoomClickTrackUrlList = iLiveDouPlusService.getEnterRoomClickTrackUrlList(j);
                if (enterRoomClickTrackUrlList != null && (listLIZIZ = enterRoomClickTrackUrlList.LIZIZ()) != null && (!listLIZIZ.isEmpty())) {
                    z2 = true;
                }
                if (z2) {
                    linkedHashMap.put("clickTrackUrlList", new JSONArray((Collection) enterRoomClickTrackUrlList.LIZIZ()));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.g.GamecpDependService", "getAdLogExtra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void pauseLive() {
        boolean z;
        IPushStreamService iPushStreamService;
        InterfaceC639450Ovs pushLiveStream;
        LiveCore liveCore;
        LiveCore.Builder builder;
        C0QIS c0qis = C0QIS.LIZ;
        boolean z2 = true;
        if (c0qis.getValue().LIZIZ() && Build.VERSION.SDK_INT >= c0qis.getValue().LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (!C0PLY.LIZ.getValue().booleanValue() || (iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class)) == null || (pushLiveStream = iPushStreamService.getPushLiveStream()) == null || (liveCore = pushLiveStream.getLiveCore()) == null || (builder = liveCore.getBuilder()) == null || builder.getVideoCaptureDevice() != 4) {
            z2 = false;
        }
        if (z && !z2) {
            RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, BuildConfig.VERSION_CODE), 502));
            this.i = 0;
            RxBus.LIZJ().LIZ(new LiveEvent(75));
            return;
        }
        RxBus.LIZJ().LIZ(new LiveEvent(30));
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Observable<String> subscribeLiveMessage(int i) {
        Observable<String> observableCreate = Observable.create(new AOSubscribeS14S0001000_2(i, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean hideToolbar(boolean z) {
        if (!z && NewCommonSlotOpt.LIZIZ()) {
            return false;
        }
        C1673506aA.LJFF().LJ(ToolbarButton.GAME_PROMOTE_AUDIENCE.extended());
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void setGameDetailCameraOperation(boolean z) {
        IGameCPPreviewService gameCPPreviewService = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getGameCPPreviewService();
        if (gameCPPreviewService != null) {
            gameCPPreviewService.setGameDetailCameraOperation(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void setOrientation(int i) {
        C1139804Rd c1139804Rd;
        if (i == 2) {
            c1139804Rd = new C1139804Rd(2);
        } else {
            c1139804Rd = new C1139804Rd(1);
        }
        c1139804Rd.LJ = 0;
        RxBus.LIZJ().LIZ(c1139804Rd);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void setPromoteInstanceId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, String> map = C2359291HGy.LIZLLL().getFilter(C308880Bwx.class).getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        map.put("promote_instance_id", id);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final <T> Observable<T> shareFlavorObservable(Observable<T> observable) {
        InterfaceC1460500o05 interfaceC1460500o05 = (InterfaceC1460500o05) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC1460500o05.class);
        if (interfaceC1460500o05 != null) {
            return interfaceC1460500o05.share();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void showInteractionAndEnterRoom(String roomId) {
        ICurrentInteractionUiAction currentInteractionUiAction;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
        if (iMiddlewareLiveService != null && (currentInteractionUiAction = iMiddlewareLiveService.getCurrentInteractionUiAction()) != null) {
            currentInteractionUiAction.showInteractionAndEnterRoom(roomId);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void showUserPanel(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        RxBus.LIZJ().LIZ(new UserProfileEvent(userId));
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final UserType tryGetTargetUserType(long j) {
        UserType userTypeTryGetTargetUserType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).tryGetTargetUserType(String.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(userTypeTryGetTargetUserType, "tryGetTargetUserType(...)");
        return userTypeTryGetTargetUserType;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void insertLivePublishMessage(String message) {
        InterfaceC1585630rFu value;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null) {
            value.Y8(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, PublicScreenConfig$MessageModelType.ROOM_MESSAGE, null, null, message, false, false, false));
        }
    }

    public final void onEvent(LiveEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 76) {
            InterfaceC1460490o04 interfaceC1460490o04 = this.j;
            if (interfaceC1460490o04 != null) {
                interfaceC1460490o04.onGranted();
                return;
            }
            return;
        }
        if (event.getAction() != 77) {
            return;
        }
        this.i = 0;
        InterfaceC1460490o04 interfaceC1460490o042 = this.j;
        if (interfaceC1460490o042 == null) {
            return;
        }
        interfaceC1460490o042.onCancel();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void resumeLive(InterfaceC1460490o04 callback) {
        boolean z;
        DataCenter value;
        IPushStreamService iPushStreamService;
        InterfaceC639450Ovs pushLiveStream;
        LiveCore liveCore;
        LiveCore.Builder builder;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0QIS c0qis = C0QIS.LIZ;
        boolean z2 = false;
        if (c0qis.getValue().LIZIZ() && Build.VERSION.SDK_INT >= c0qis.getValue().LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (C0PLY.LIZ.getValue().booleanValue() && (iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class)) != null && (pushLiveStream = iPushStreamService.getPushLiveStream()) != null && (liveCore = pushLiveStream.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null && builder.getVideoCaptureDevice() == 4) {
            z2 = true;
        }
        if (z && !z2) {
            int i = this.i + 1;
            this.i = i;
            if (i > 1) {
                return;
            }
            this.j = callback;
            InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1 = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null) {
                interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1();
            }
            BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
            broadcastPauseEvent.LIZ = 7;
            if (interfaceC1162704ZyYl1 != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
                value.lambda$put$1("data_broadcast_pause_state", broadcastPauseEvent);
                return;
            }
            return;
        }
        RxBus.LIZJ().LIZ(new LiveEvent(31));
        this.j = callback;
        callback.onGranted();
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void setLiveLogData(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C308880Bwx.class);
        String str = map.get("enter_from");
        String str2 = "";
        if (str == null || str.length() <= 0) {
            str = "";
        }
        String str3 = map.get("promote_game_id");
        if (str3 == null || str3.length() <= 0) {
            str3 = "";
        }
        String str4 = map.get("promote_game_name");
        if (str4 == null || str4.length() <= 0) {
            str4 = "";
        }
        String str5 = map.get("promote_scene");
        if (str5 == null || str5.length() <= 0) {
            str5 = "";
        }
        String str6 = map.get("order");
        if (str6 == null || str6.length() <= 0) {
            str6 = "";
        }
        String str7 = map.get("label");
        if (str7 != null && str7.length() > 0) {
            str2 = str7;
        }
        if (filter != null) {
            C308880Bwx c308880Bwx = new C308880Bwx();
            c308880Bwx.LIZ = str;
            c308880Bwx.LIZIZ = str3;
            c308880Bwx.LIZJ = str4;
            c308880Bwx.LIZLLL = str5;
            c308880Bwx.LJ = str6;
            c308880Bwx.LJFF = str2;
            filter.setData(c308880Bwx);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void logV3NoPrefix(String str, Map<String, String> map) {
        C2359291HGy.LIZLLL().sendLogNoPrefix(str, map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Spannable parseText2Spannable(Text text, String defaultContent) {
        Intrinsics.checkNotNullParameter(defaultContent, "defaultContent");
        Spannable spannableLJII = C1596160rWt.LJII(text, defaultContent, false);
        Intrinsics.checkNotNullExpressionValue(spannableLJII, "parsePatternAndGetSpannable(...)");
        return spannableLJII;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void putFunctionTypeToLogMap(Map<String, String> logMap, int i) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C1921907Xy.LIZ(logMap, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Fragment createCommonVerifyFragment(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1416260mqj c1416260mqj = new C1416260mqj();
        c1416260mqj.setArguments(bundle);
        return c1416260mqj;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final <T> T getLiveSettingsValue(String key, T defaultValue) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (t2 = (T) liveService.getLiveSettingValue(key, defaultValue)) != null) {
            return t2;
        }
        return defaultValue;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final String getProtectedName(String nickName, String userId) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        InterfaceC1460480o03 interfaceC1460480o03 = C1526605rZ.LIZ;
        if (interfaceC1460480o03 != null) {
            return interfaceC1460480o03.getProtectedName(nickName, userId);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final long getTimeStamp(String scene, String milestone) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
        if (iLiveUxTracer != null) {
            return iLiveUxTracer.getTimeStamp(scene, milestone);
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean handle(Context context, String str) {
        return ((RoomService) ServiceManager.LJIIJ(RoomService.class)).actionHandler().handle(context, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void notifyLiveLoginEvent(boolean z, IUser iUser) {
        LiveLoginEvent liveLoginEvent = new LiveLoginEvent();
        liveLoginEvent.success = z;
        if (iUser != null) {
            liveLoginEvent.LIZ = iUser;
        }
        RxBus.LIZJ().LIZ(liveLoginEvent);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean handle(Context context, Uri uri) {
        return ((RoomService) ServiceManager.LJIIJ(RoomService.class)).actionHandler().handle(context, uri);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void toolbarMoveToFold(boolean z, int i) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1939507by c1939507by = new C1939507by();
        c1939507by.LIZIZ = i;
        c1939507by.LIZ = z;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.v9.LIZ(roomContextLIZLLL, RoomContext.S9[44])) != null) {
            interfaceC1162304Zu.setValue(c1939507by);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void updatePlayData(String playId, int i) {
        InterfaceC1162204Zt<String> interfaceC1162204ZtAo1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtQo1;
        Intrinsics.checkNotNullParameter(playId, "playId");
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtQo1 = roomContextLIZLLL.qo1()) != null) {
            interfaceC1162204ZtQo1.setValue(playId);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtAo1 = roomContextLIZLLL2.Ao1()) != null) {
            interfaceC1162204ZtAo1.setValue(String.valueOf(i));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean shouldRegisterAnimationListener(String uniqueKey, String name) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(name, "name");
        IAnimationScheduler.LLJILJIL.getClass();
        if (IAnimationScheduler.Companion.LIZIZ()) {
            if (Intrinsics.areEqual(name, "PREVIEW")) {
                RoomContext.R9.getClass();
                RoomContext roomContextLIZJ = C04YG.LIZJ(null, uniqueKey);
                if (roomContextLIZJ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) roomContextLIZJ.L5.LIZ(roomContextLIZJ, MiddlewareRoomContext.z8[161])) != null) {
                    interfaceC1162304Zu2.setValue(Boolean.TRUE);
                    return true;
                }
                return true;
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.L5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[161])) == null) {
                return true;
            }
            interfaceC1162304Zu.setValue(Boolean.TRUE);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void dataMapping(String str, String str2, Map<String, String> map) {
        LogValueMapUtil.dataMapping(str, str2, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final boolean handleWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
        return ((RoomService) ServiceManager.LJIIJ(RoomService.class)).actionHandler().handleWithCallback(context, uri, onDismissListener);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Map<String, Object> getPreviewTrackParams(String roomId, String uniqueKey, String source) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.R9.getClass();
        RoomContext roomContextLIZJ = C04YG.LIZJ(null, uniqueKey);
        if (roomContextLIZJ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZJ.e8.LIZ(roomContextLIZJ, MiddlewareRoomContext.z8[285])) == null || (map = (Map) interfaceC1162304Zu.getValue()) == null) {
            return new HashMap();
        }
        return map;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void showLiveAdLandingPage(Context context, Bundle arguments, FragmentManager fragmentManager) {
        InterfaceC1449520niN liveAdLandingPageDialogFragment;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        IHostLiveAd iHostLiveAd = (IHostLiveAd) ServiceManager.getService(IHostLiveAd.class);
        if (iHostLiveAd != null && (liveAdLandingPageDialogFragment = iHostLiveAd.getLiveAdLandingPageDialogFragment(context, arguments, fragmentManager)) != null) {
            liveAdLandingPageDialogFragment.show();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void updateTeamApplyMsg(String name, boolean z, long j) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(name, "name");
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) roomContextLIZLLL.o9.LIZ(roomContextLIZLLL, RoomContext.S9[38])) != null) {
            interfaceC1162304Zu2.setValue(name);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null) {
            roomContextLIZLLL2.p9 = z;
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL3.q9.LIZ(roomContextLIZLLL3, RoomContext.S9[39])) != null) {
            interfaceC1162304Zu.setValue(String.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void fullDialogHoverStateChange(int i, final int i2, final int i3) {
        IPanelService iPanelService;
        C07YI panelManager;
        IPanelService iPanelService2;
        C07YI panelManager2;
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 6:
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (iPanelService2 = (IPanelService) ServiceManager.getService(IPanelService.class)) != null && (panelManager2 = iPanelService2.getPanelManager(roomContextLIZLLL)) != null) {
                    panelManager2.Nl(PanelName.GameCp, new InterfaceC1484970odY(i2, i3) { // from class: X.0Bk9
                        public final int LIZ;
                        public final int LIZIZ;

                        @Override // X.InterfaceC1484970odY
                        public final PanelName LIZIZ() {
                            return PanelName.GameCp;
                        }

                        @Override // X.InterfaceC1484970odY
                        public final int getUnionId() {
                            return this.LIZIZ;
                        }

                        {
                            this.LIZ = i2;
                            this.LIZIZ = i3;
                        }

                        @Override // X.InterfaceC1484970odY
                        public final void LIZ(Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
                            Intrinsics.checkNotNullParameter(continueAction, "continueAction");
                            Intrinsics.checkNotNullParameter(stopAction, "stopAction");
                            continueAction.invoke(Integer.valueOf(this.LIZ));
                        }
                    });
                    break;
                }
                break;
            case 4:
            case 5:
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL2 != null && (iPanelService = (IPanelService) ServiceManager.getService(IPanelService.class)) != null && (panelManager = iPanelService.getPanelManager(roomContextLIZLLL2)) != null) {
                    panelManager.HO0(PanelName.GameCp, new InterfaceC1484970odY(i2, i3) { // from class: X.0Bk9
                        public final int LIZ;
                        public final int LIZIZ;

                        @Override // X.InterfaceC1484970odY
                        public final PanelName LIZIZ() {
                            return PanelName.GameCp;
                        }

                        @Override // X.InterfaceC1484970odY
                        public final int getUnionId() {
                            return this.LIZIZ;
                        }

                        {
                            this.LIZ = i2;
                            this.LIZIZ = i3;
                        }

                        @Override // X.InterfaceC1484970odY
                        public final void LIZ(Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
                            Intrinsics.checkNotNullParameter(continueAction, "continueAction");
                            Intrinsics.checkNotNullParameter(stopAction, "stopAction");
                            continueAction.invoke(Integer.valueOf(this.LIZ));
                        }
                    });
                    break;
                }
                break;
        }
        if (i != 1) {
            if (i != 4 && i != 5) {
                if (i != 6) {
                    return;
                }
            } else {
                IStreamAutoAdapterService iStreamAutoAdapterService = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class);
                if (iStreamAutoAdapterService == null) {
                    return;
                }
                LivePanelEvent livePanelEvent = new LivePanelEvent();
                livePanelEvent.LIZ(LivePanelType.GAME_DETAIL);
                livePanelEvent.LIZJ = i2;
                livePanelEvent.LIZIZ = "close";
                iStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
                return;
            }
        }
        IStreamAutoAdapterService iStreamAutoAdapterService2 = (IStreamAutoAdapterService) ServiceManager.getService(IStreamAutoAdapterService.class);
        if (iStreamAutoAdapterService2 == null) {
            return;
        }
        LivePanelEvent livePanelEvent2 = new LivePanelEvent();
        livePanelEvent2.LIZ(LivePanelType.GAME_DETAIL);
        livePanelEvent2.LIZJ = i2;
        livePanelEvent2.LIZIZ = "open";
        iStreamAutoAdapterService2.notifyPanelEvent(livePanelEvent2);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final Object dataCenterOperate(boolean z, String key, Object obj, Object obj2) {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        DataCenter value2;
        Intrinsics.checkNotNullParameter(key, "key");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null) {
            interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1();
        } else {
            interfaceC1162704ZyYl1 = null;
        }
        if (z) {
            if (interfaceC1162704ZyYl1 != null && (value2 = interfaceC1162704ZyYl1.getValue()) != null) {
                value2.lambda$put$1(key, obj);
            }
            return null;
        }
        if (interfaceC1162704ZyYl1 == null || (value = interfaceC1162704ZyYl1.getValue()) == null) {
            return null;
        }
        return value.get(key, (String) obj2);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final <T> T getLiveSettingValue(String key, Type type, T t2, T t3, Boolean bool) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Gson gson = C937190aO2.LIZ;
        return (T) C937180aO1.LJ(key, type, t2, zBooleanValue);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void updateAnchorFloatBallDownloadData(int i, boolean z, int i2, boolean z2, boolean z3) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.j9.LIZ(roomContextLIZLLL, RoomContext.S9[33])) != null) {
            interfaceC1162304Zu.setValue(new C1452480nn9(i, i2, z, z2, z3));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void verifyV3(Context context, String scene, String flow, boolean z, final InterfaceC1415550mpa interfaceC1415550mpa) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(flow, "flow");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start certification with authentication 3.0， scene：");
        sb.append(scene);
        sb.append(", flow: ");
        sb.append(flow);
        ALogger.i("GameCP_RealName_Auth", StringBuilderCache.release(sb));
        C1415510mpW c1415510mpW = new C1415510mpW();
        final C1415560mpb c1415560mpb = new C1415560mpb();
        c1415560mpb.LIZJ.put(Scene.SCENE_SERVICE, scene);
        c1415560mpb.LIZJ.put("flow", flow);
        c1415560mpb.LIZLLL = z;
        c1415560mpb.LIZ = context;
        c1415560mpb.LIZIZ = new InterfaceC1416530mrA() { // from class: X.0mpZ
            @Override // X.InterfaceC1416530mrA
            public final void LIZ(C1417240msJ c1417240msJ) {
                Integer numValueOf;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Verified result， isFaceOnly: ");
                sb2.append(c1415560mpb.LIZLLL);
                sb2.append(", errorCode = ");
                sb2.append(Integer.valueOf(c1417240msJ.LIZIZ));
                sb2.append(", status = ");
                C1417220msH c1417220msH = c1417240msJ.LIZ;
                if (c1417220msH != null) {
                    numValueOf = Integer.valueOf(c1417220msH.LIZ);
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                ALogger.i("GameCP_RealName_Auth", StringBuilderCache.release(sb2));
                if (c1415560mpb.LIZLLL) {
                    if (c1417240msJ.LIZIZ == 0) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                        InterfaceC1415550mpa interfaceC1415550mpa2 = interfaceC1415550mpa;
                        if (interfaceC1415550mpa2 != null) {
                            interfaceC1415550mpa2.LIZ(3);
                            return;
                        }
                        return;
                    }
                    InterfaceC1415550mpa interfaceC1415550mpa3 = interfaceC1415550mpa;
                    if (interfaceC1415550mpa3 == null) {
                        return;
                    }
                    interfaceC1415550mpa3.LIZ(1);
                    return;
                }
                C1417220msH c1417220msH2 = c1417240msJ.LIZ;
                if (c1417220msH2 == null) {
                    return;
                }
                InterfaceC1415550mpa interfaceC1415550mpa4 = interfaceC1415550mpa;
                if (c1417220msH2.LIZ == 1) {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1192dd));
                    if (interfaceC1415550mpa4 == null) {
                        return;
                    }
                    interfaceC1415550mpa4.LIZ(3);
                    return;
                }
                if (interfaceC1415550mpa4 == null) {
                    return;
                }
                interfaceC1415550mpa4.LIZ(1);
            }
        };
        c1415510mpW.LIZ(c1415560mpb.LIZ, c1415560mpb);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void sendLiveAdLog(String label, String refer, Long l, JSONObject adExtraData, boolean z) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        LiveAdLog liveAdLogInst = LiveAdLog.inst();
        if (liveAdLogInst.isDouplusAd() || liveAdLogInst.isEffectiveAd()) {
            String creativeId = liveAdLogInst.getCreativeId();
            String logExtra = liveAdLogInst.getLogExtra();
            if (creativeId != null && creativeId.length() != 0) {
                HashMap map = new HashMap();
                map.put("value", creativeId);
                map.put("log_extra", logExtra);
                adExtraData.putOpt("icon_type", "game_promote");
                if (z) {
                    adExtraData.putOpt("live_time", Long.valueOf(System.currentTimeMillis() - C284110Ay6.LIZ));
                }
                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                Mob.Extra extraObtain = Mob.Extra.obtain();
                extraObtain.put("refer", refer);
                extraObtain.putAdExtra(adExtraData);
                extraObtain.putAll(map);
                iLiveDouPlusService.logEvent(true, "live_ad", label, extraObtain.map());
                if (Intrinsics.areEqual(label, "click") && l != null) {
                    try {
                        long j = Long.parseLong(creativeId);
                        ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).sendThirdTrack("click", ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).getEnterRoomClickTrackUrlList(l.longValue()), Long.valueOf(j), logExtra);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ut.gam113", "senadl", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void showAnchorFloatBallGamePromoteNotice(Integer num, String promoteText, String introduceText, String gameIcon, String gameName, long j, String gameId) {
        InterfaceC1162704Zy<AnchorFloatBallGamePromoteNoticeData> interfaceC1162704ZyVn1;
        Intrinsics.checkNotNullParameter(promoteText, "promoteText");
        Intrinsics.checkNotNullParameter(introduceText, "introduceText");
        Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyVn1 = roomContextLIZLLL.Vn1()) != null) {
            interfaceC1162704ZyVn1.setValue(new AnchorFloatBallGamePromoteNoticeData(promoteText, introduceText, gameIcon, gameName, j, gameId, num));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void verify(Activity activity, String str, String str2, Bundle bundle, final InterfaceC1236290iAS interfaceC1236290iAS, final Map<String, String> map, boolean z) {
        IUserService iUserService;
        String secUserId = str2;
        if (TextUtils.isEmpty(secUserId) && (iUserService = (IUserService) ServiceManager.getService(IUserService.class)) != null && iUserService.user().isLogin()) {
            secUserId = iUserService.user().getSecUserId(iUserService.user().getCurrentUserIdStr());
        }
        IdentityVerifyUtil.LJIILJJIL(activity, bundle, null, new InterfaceC1407830md8() { // from class: X.0mdA
            @Override // X.InterfaceC1407830md8
            public final Observable<C941030aUE<CertificationSubmit>> onGetZhiMaSubmit(Map<String, String> map2) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(map2);
                Map<String, String> map3 = map;
                if (map3 != null) {
                    linkedHashMap.putAll(map3);
                }
                return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationCommonSubmit(linkedHashMap);
            }
        }, new InterfaceC1408120mdb() { // from class: X.0iAT
            @Override // X.InterfaceC1408120mdb
            public final void onVerify(boolean z2, Map<String, ? extends Object> map2) {
                InterfaceC1236290iAS interfaceC1236290iAS2 = interfaceC1236290iAS;
                if (interfaceC1236290iAS2 != null) {
                    interfaceC1236290iAS2.onVerify(z2, map2);
                }
            }
        }, str, secUserId, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService
    public final void sendLiveAdLogForSaas(String event, String label, String refer, String str, String str2, String str3, String logExtra, Map<String, String> adExtraData) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
        Mob.Extra extraObtain = Mob.Extra.obtain();
        extraObtain.put("refer", refer);
        extraObtain.put("value", str2);
        if (str3 == null) {
            str3 = "";
        }
        extraObtain.put("creativeId", str3);
        extraObtain.put("groupId", str);
        extraObtain.put("log_extra", logExtra);
        extraObtain.put("ad_extra_data", adExtraData.toString());
        iLiveDouPlusService.logEvent(true, "anchor", label, extraObtain.map());
    }
}
