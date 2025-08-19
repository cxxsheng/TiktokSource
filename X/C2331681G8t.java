package X;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_api.service.IBusinessInnerService;
import com.bytedance.android.gamecp_business_impl.service.inner.BusinessInnerServiceImpl;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.init.LiveInitLoggerConfig;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.init.LiveInitExecutorProxy;
import com.bytedance.livesdk.preinit.LiveInitMonitorExperiment;
import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveInnerService;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveAdHostLiteService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331681G8t {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile C2394941IiP LIZJ;

    public static InterfaceC1486140ofR LIZ() {
        if (LIZJ != null) {
            C2394941IiP c2394941IiP = LIZJ;
            Intrinsics.checkNotNull(c2394941IiP);
            return c2394941IiP;
        }
        synchronized (Live.class) {
            if (LIZJ != null) {
                C2394941IiP c2394941IiP2 = LIZJ;
                Intrinsics.checkNotNull(c2394941IiP2);
                return c2394941IiP2;
            }
            LIZJ = new C2394941IiP();
            C2394941IiP c2394941IiP3 = LIZJ;
            Intrinsics.checkNotNull(c2394941IiP3);
            return c2394941IiP3;
        }
    }

    public static void LIZLLL() {
        try {
            if (!SettingsManager.getInstance().getBooleanValue("enable_live_asynchronous_refresh_cookie", true)) {
                LJFF();
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv673", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Observable.create(new ObservableOnSubscribe() { // from class: X.0lLo
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> observableEmitter) {
                C2331681G8t.LJFF();
            }
        }).subscribeOn(Schedulers.newThread()).subscribe();
    }

    public static void LJFF() {
        try {
            String str = String.format("https://%s/", Arrays.copyOf(new Object[]{Live.getLiveDomain()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            C1280840jKJ.LIZ(str, TokenCert.Companion.with("bpea-live_domain_sync_share_cookie"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ini.LiveInitHelper", "syshcoottar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ() {
        if (LIZ) {
            return;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.getApplicationContext() instanceof Application) {
            Context applicationContext = appContextManager.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            C442650HHg.LIZ = (Application) applicationContext;
        }
        C1621630sBy.LIZ = true;
        C1486150ofS.LIZ = true;
        C21254417zn c21254417zn = new C21254417zn();
        LiveInitExecutorProxy liveInitExecutorProxy = LiveInitExecutorProxy.INSTANCE;
        boolean z = C01DP.LIZ;
        liveInitExecutorProxy.setFromNewInit(z);
        c21254417zn.LIZ = true;
        c21254417zn.LIZIZ = z;
        C21254517zo c21254517zo = C01CK.LIZIZ;
        Intrinsics.checkNotNullParameter(c21254517zo, "<set-?>");
        c21254417zn.LIZJ = c21254517zo;
        C21254317zm c21254317zm = C01CJ.LIZIZ;
        Intrinsics.checkNotNullParameter(c21254317zm, "<set-?>");
        c21254417zn.LIZLLL = c21254317zm;
        LiveInitAssistant.INSTANCE.LIZLLL(LiveInitOptNewABProxy.LIZ(), (LiveInitLoggerConfig) LiveInitMonitorExperiment.LIZIZ.getValue(), c21254417zn);
        LiveInitAssistant.LJIIIIZZ = new InterfaceC1879030yt8() { // from class: X.0yt6
            @Override // X.InterfaceC1879030yt8
            public final void LIZ(Exception exception, String msg, Map<String, String> infos) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(infos, "infos");
                Ensure.ensureNotReachHere(exception, msg, infos);
            }
        };
        LIZ = true;
    }

    public static void LIZIZ() {
        C937420aOP.LIZ(ILiveInnerService.class, new LiveInnerService());
        C937420aOP.LIZ(InterfaceC1295030jhC.class, C1295130jhM.LIZIZ());
        C937420aOP.LIZ(InterfaceC1420540mxd.class, C2269481DlX.LIZIZ());
        C937420aOP.LIZ(InterfaceC1303000ju3.class, C2283901EKz.LIZIZ());
        C937420aOP.LIZ(C1G95.class, C1G92.LIZIZ());
        C937420aOP.LIZ(InterfaceC939460aRh.class, C939470aRi.LIZIZ());
        C937420aOP.LIZ(InterfaceC20305814Qr.class, C14OF.LIZIZ());
        C937420aOP.LIZ(InterfaceC904650ZUe.class, C0ZUQ.LIZIZ());
        C937420aOP.LIZ(C1G96.class, C2331741G8z.LIZIZ());
        C937420aOP.LIZ(C1G91.class, C1295120jhL.LIZIZ());
        C937420aOP.LIZ(InterfaceC819180Vy5.class, C14OG.LIZIZ());
        Lazy lazy = ServiceCache.LIZ;
        ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(ILiveDouPlusService.class, new C20721415w1());
        ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(ILiveRenQiBaoService.class, new C20721115vy());
        ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(InterfaceC302240BmF.class, new C1G13());
        C928880aAd.LIZ.LIZ = new LiveAdHostLiteService();
    }

    public static void LJ() {
        IBusinessInnerService iBusinessInnerServiceLIZLLL;
        WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(C2257121DFz.b, C2257121DFz.c), C2257121DFz.a);
        for (Pair<Integer, Integer> pair : C01A1.LIZ) {
            C1DG4 c1dg4 = new C1DG4(pair.getFirst().intValue(), pair.getSecond().intValue());
            WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(c1dg4.a, c1dg4.b), c1dg4);
        }
        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
        wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(C2257031DFq.b, C2257031DFq.c), C2257031DFq.a);
        wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(C1DG3.b, C1DG3.c), C1DG3.a);
        wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554693, 1), new WsDataReceiveListener() { // from class: X.1DG6
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder data) {
                Intrinsics.checkNotNullParameter(data, "data");
                WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
                if (wsChannelMsg.getService() == 33554693 && wsChannelMsg.getMethod() == 1) {
                    C1DG0 c1dg0 = new C1DG0(wsChannelMsg.getChannelId());
                    c1dg0.LIZJ = wsChannelMsg.getLogId();
                    c1dg0.LJ = wsChannelMsg.getMethod();
                    c1dg0.LJIIIIZZ = wsChannelMsg.getSeqId();
                    c1dg0.LIZLLL = wsChannelMsg.getService();
                    c1dg0.LJI = wsChannelMsg.getPayloadType();
                    c1dg0.LJII = wsChannelMsg.getPayloadEncoding();
                    c1dg0.LJFF = wsChannelMsg.getPayload();
                    c1dg0.LJIIIZ = wsChannelMsg.getReplayToComponentName();
                    c1dg0.LJIIJ = 3;
                    LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
                    LiveWsMessage liveWsMessageLIZIZ = c1dg0.LIZIZ();
                    Iterator<C1DG2> it = liveHostWsMessageBridgeLIZ.LJ.iterator();
                    while (it.hasNext()) {
                        C1DG2 next = it.next();
                        if (next != null) {
                            next.LIZ(liveWsMessageLIZIZ);
                        }
                    }
                }
            }
        });
        C202430142n.LIZ.getClass();
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null && aBManager.getBooleanValue(true, "enable_refresh_high_value_relation", 31744, false)) {
            wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554739, 1), new WsDataReceiveListener() { // from class: X.1DG5
                @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
                public final void onReceiveMsg(WsDataHolder data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
                    if (wsChannelMsg.getService() == 33554739 && wsChannelMsg.getMethod() == 1) {
                        C1DG0 c1dg0 = new C1DG0(wsChannelMsg.getChannelId());
                        c1dg0.LIZJ = wsChannelMsg.getLogId();
                        c1dg0.LJ = wsChannelMsg.getMethod();
                        c1dg0.LJIIIIZZ = wsChannelMsg.getSeqId();
                        c1dg0.LIZLLL = wsChannelMsg.getService();
                        c1dg0.LJI = wsChannelMsg.getPayloadType();
                        c1dg0.LJII = wsChannelMsg.getPayloadEncoding();
                        c1dg0.LJFF = wsChannelMsg.getPayload();
                        c1dg0.LJIIIZ = wsChannelMsg.getReplayToComponentName();
                        c1dg0.LJIIJ = 3;
                        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
                        LiveWsMessage liveWsMessageLIZIZ = c1dg0.LIZIZ();
                        Iterator<C1DG2> it = liveHostWsMessageBridgeLIZ.LJI.iterator();
                        while (it.hasNext()) {
                            C1DG2 next = it.next();
                            if (next != null) {
                                next.LIZ(liveWsMessageLIZIZ);
                            }
                        }
                    }
                }
            });
        }
        wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554526, 1), new WsDataReceiveListener() { // from class: X.1DG7
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder data) {
                Intrinsics.checkNotNullParameter(data, "data");
                WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
                if (wsChannelMsg.getService() == 33554526 && wsChannelMsg.getMethod() == 1) {
                    C1DG0 c1dg0 = new C1DG0(wsChannelMsg.getChannelId());
                    c1dg0.LIZJ = wsChannelMsg.getLogId();
                    c1dg0.LJ = wsChannelMsg.getMethod();
                    c1dg0.LJIIIIZZ = wsChannelMsg.getSeqId();
                    c1dg0.LIZLLL = wsChannelMsg.getService();
                    c1dg0.LJI = wsChannelMsg.getPayloadType();
                    c1dg0.LJII = wsChannelMsg.getPayloadEncoding();
                    c1dg0.LJFF = wsChannelMsg.getPayload();
                    c1dg0.LJIIIZ = wsChannelMsg.getReplayToComponentName();
                    c1dg0.LJIIJ = 3;
                    LiveHostWsMessageBridge.LIZ().LIZIZ(c1dg0.LIZIZ());
                }
            }
        });
        wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554540, 1), new WsDataReceiveListener() { // from class: X.1DGC
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder data) {
                Intrinsics.checkNotNullParameter(data, "data");
                WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
                if (wsChannelMsg.getService() == 33554540 && wsChannelMsg.getMethod() == 1) {
                    C1DG0 c1dg0 = new C1DG0(wsChannelMsg.getChannelId());
                    c1dg0.LIZJ = wsChannelMsg.getLogId();
                    c1dg0.LJ = wsChannelMsg.getMethod();
                    c1dg0.LJIIIIZZ = wsChannelMsg.getSeqId();
                    c1dg0.LIZLLL = wsChannelMsg.getService();
                    c1dg0.LJI = wsChannelMsg.getPayloadType();
                    c1dg0.LJII = wsChannelMsg.getPayloadEncoding();
                    c1dg0.LJFF = wsChannelMsg.getPayload();
                    c1dg0.LJIIIZ = wsChannelMsg.getReplayToComponentName();
                    c1dg0.LJIIJ = 3;
                    LiveHostWsMessageBridge.LIZ().LIZIZ(c1dg0.LIZIZ());
                }
            }
        });
        wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554797, 1), new WsDataReceiveListener() { // from class: X.1DG9
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder data) {
                Intrinsics.checkNotNullParameter(data, "data");
                WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
                if (wsChannelMsg.getService() == 33554797 && wsChannelMsg.getMethod() == 1) {
                    C1DG0 c1dg0 = new C1DG0(wsChannelMsg.getChannelId());
                    c1dg0.LIZJ = wsChannelMsg.getLogId();
                    c1dg0.LJ = wsChannelMsg.getMethod();
                    c1dg0.LJIIIIZZ = wsChannelMsg.getSeqId();
                    c1dg0.LIZLLL = wsChannelMsg.getService();
                    c1dg0.LJI = wsChannelMsg.getPayloadType();
                    c1dg0.LJII = wsChannelMsg.getPayloadEncoding();
                    c1dg0.LJFF = wsChannelMsg.getPayload();
                    c1dg0.LJIIIZ = wsChannelMsg.getReplayToComponentName();
                    c1dg0.LJIIJ = 3;
                    LiveHostWsMessageBridge.LIZ().LIZIZ(c1dg0.LIZIZ());
                }
            }
        });
        wsServiceManager.getWsChannelBridgeService().registerConnectStateListener(new WsStateListener() { // from class: X.11KE
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
            public final void onReceiveConnectEvent(WsConnectState state) {
                int i;
                Intrinsics.checkNotNullParameter(state, "state");
                ConnectEvent connectEvent = state.getConnectEvent();
                if (connectEvent == null) {
                    return;
                }
                LiveWsConnectState liveWsConnectState = LiveWsConnectState.CONNECTION_UNKNOWN;
                ConnectionState connectionState = connectEvent.connectionState;
                if (connectionState != null && (i = C11K5.LIZ[connectionState.ordinal()]) != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    liveWsConnectState = LiveWsConnectState.CONNECTED;
                                }
                            } else {
                                liveWsConnectState = LiveWsConnectState.CONNECT_CLOSED;
                            }
                        } else {
                            liveWsConnectState = LiveWsConnectState.CONNECT_FAILED;
                        }
                    } else {
                        liveWsConnectState = LiveWsConnectState.CONNECTING;
                    }
                }
                LiveHostWsMessageBridge.LIZ().onReceiveConnectEvent(liveWsConnectState, state.getConnectJson());
            }
        });
        LiveHostWsMessageBridge.LIZ().LIZ = new C1DGE() { // from class: X.1DF9
            @Override // X.C1DGE
            public final void LIZ() {
            }

            @Override // X.C1DGE
            public final int LIZJ() {
                return 0;
            }

            @Override // X.C1DGE
            public final boolean isConnected() {
                return WsServiceManager.INSTANCE.getWsChannelBridgeService().isWsConnected();
            }

            @Override // X.C1DGE
            public final void LIZIZ(LiveWsMessage liveWsMessage) {
                Intrinsics.checkNotNullParameter(liveWsMessage, "liveWsMessage");
                WsChannelMsg.Builder builder = new WsChannelMsg.Builder(liveWsMessage.j);
                builder.setLogId(liveWsMessage.b);
                builder.setMethod(liveWsMessage.d);
                builder.setSeqId(liveWsMessage.a);
                builder.setService(liveWsMessage.c);
                builder.setPayloadType(liveWsMessage.g);
                builder.setPayloadEncoding(liveWsMessage.f);
                builder.setPayload(liveWsMessage.LIZ());
                builder.setReplyComponentName(liveWsMessage.i);
                List<LiveWsMessage.MsgHeader> list = liveWsMessage.e;
                if (list != null) {
                    for (LiveWsMessage.MsgHeader msgHeader : list) {
                        builder.addMsgHeader(msgHeader.a, msgHeader.b);
                    }
                }
                WsServiceManager.INSTANCE.getWsChannelBridgeService().sendMsg(builder.build());
            }
        };
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBusinessInnerService.class, false);
        if (serviceFromMap != null) {
            iBusinessInnerServiceLIZLLL = (IBusinessInnerService) serviceFromMap;
        } else {
            iBusinessInnerServiceLIZLLL = BusinessInnerServiceImpl.LIZLLL();
        }
        if (iBusinessInnerServiceLIZLLL != null) {
            iBusinessInnerServiceLIZLLL.LIZ();
        }
    }
}
