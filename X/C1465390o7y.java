package X;

import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.h5.LinkMicGameApi;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0o7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465390o7y implements InterfaceC1467020oAb, C07VH {
    public final C1464610o6i a;
    public final C1461840o2F b;
    public final InterfaceC651700PaX c;
    public final XplayMonitorSession d;
    public final C1464420o6P e;
    public boolean f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1467020oAb
    public final void LIZ(String stopReason) {
        IInteractService iInteractService;
        InterfaceC644650PAe linkMicGameTraceUtils;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        if (!this.f) {
            this.f = true;
            C1464420o6P c1464420o6P = this.e;
            c1464420o6P.getClass();
            Map<String, String> mapLIZ = c1464420o6P.LIZ();
            mapLIZ.put("end_type", "abnormal");
            mapLIZ.put("miniplugin_live_scene_type", String.valueOf(C1951107dq.LIZ()));
            mapLIZ.put("stop_reason", stopReason);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_game_end", mapLIZ, Room.class, C274780Aj3.class);
            C1464420o6P c1464420o6P2 = this.e;
            c1464420o6P2.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - c1464420o6P2.d;
            Map<String, String> mapLIZ2 = c1464420o6P2.LIZ();
            mapLIZ2.put("source", c1464420o6P2.c);
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = 0;
            }
            mapLIZ2.put("duration", String.valueOf(jCurrentTimeMillis));
            mapLIZ2.put("stop_reason", stopReason);
            C2359291HGy.LIZLLL().sendLog("livesdk_game_duration", mapLIZ2, Room.class, C274780Aj3.class);
            if (this.a.LIZLLL) {
                C1461840o2F c1461840o2F = this.b;
                C951570alE c951570alE = c1461840o2F.c;
                KProperty<?>[] kPropertyArr = C1461840o2F.j;
                Object value = ((InterfaceC1162304Zu) c951570alE.LIZ(c1461840o2F, kPropertyArr[1])).getValue();
                ConcurrentHashMap<String, String> concurrentHashMapLIZ = LivePluginProperties.LIVE_INTERACTIVE_GAME_STATUS.LIZ();
                if (concurrentHashMapLIZ == null) {
                    str = "";
                    str2 = "";
                } else {
                    str = concurrentHashMapLIZ.get("xplay_game_id");
                    if (str == null) {
                        str = "";
                    }
                    str2 = concurrentHashMapLIZ.get("xplay_room_id");
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (((CharSequence) value).length() == 0 && (value = (String) concurrentHashMapLIZ.get("start_id")) == null) {
                        value = "";
                    }
                }
                if (((CharSequence) value).length() != 0) {
                    Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                    C1464610o6i c1464610o6i = this.a;
                    String str3 = c1464610o6i.LJII.LIZIZ;
                    long j = c1464610o6i.LIZIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Constants.APP_ID, this.a.LJII.LIZIZ);
                    jSONObject.put("room_id", this.a.LIZIZ);
                    jSONObject.put("schema", this.a.LJII.LJFF);
                    jSONObject.put("business_type", this.a.LJII.LJI);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("need_stop_xplay", ProfileManager.VERSION);
                    jSONObject2.put("xplay_game_id", str);
                    jSONObject2.put("xplay_room_id", str2);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                    Observable<C1430760nE7<C1475840oOp, OpenPlatformRespExtra>> observableDoFinally = ((AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class)).sendAppStop((String) value, str3, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).doFinally(new AActionS591S0100000_30(this, 29));
                    Intrinsics.checkNotNullExpressionValue(observableDoFinally, "doFinally(...)");
                    C21080117Um c21080117UmLIZLLL = RxUtil.LIZLLL(3);
                    Intrinsics.checkNotNullExpressionValue(c21080117UmLIZLLL, "rxRetryHelper(...)");
                    RxUtilKt.LJ(RxCompatKt.LIZJ(observableDoFinally, c21080117UmLIZLLL)).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(154), 316), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(155), 316));
                    C1461840o2F c1461840o2F2 = this.b;
                    ((InterfaceC1162304Zu) c1461840o2F2.c.LIZ(c1461840o2F2, kPropertyArr[1])).setValue("");
                }
            }
            XplayScene value2 = this.b.Zk1().getValue();
            XplayScene xplayScene = XplayScene.TalkRoom;
            if (value2 == xplayScene && this.a.LIZLLL) {
                LinkMicGameApi linkMicGameApi = (LinkMicGameApi) LiveClient.get().getService(LinkMicGameApi.class);
                C1464610o6i c1464610o6i2 = this.a;
                Single<C12M5<C2526609oT>> singleDoFinally = linkMicGameApi.stopGame(c1464610o6i2.LIZIZ, c1464610o6i2.LJII.LIZIZ, "danmu").doFinally(new Action() { // from class: X.0nzp
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
                        InteractGameContext.o.getClass();
                        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
                        if (interactGameContextLIZJ != null && (interfaceC1162204ZtHl1 = interactGameContextLIZJ.hl1()) != null) {
                            interfaceC1162204ZtHl1.setValue(Boolean.FALSE);
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleDoFinally, "doFinally(...)");
                RxUtilKt.LJFF(singleDoFinally).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(156), 316), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(157), 316));
            }
            InteractGameContext.o.getClass();
            InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ.bl1()) != null) {
                interfaceC1162704ZyBl1.setValue(null);
            }
            InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
            if (interactGameContextLIZJ2 != null && (interfaceC1162204ZtGl1 = interactGameContextLIZJ2.gl1()) != null) {
                interfaceC1162204ZtGl1.setValue(Boolean.FALSE);
            }
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462970o44LIZ.N.LIZ(c1462970o44LIZ, C1462970o44.Q[25])) != null) {
                interfaceC1162304Zu.setValue(null);
            }
            C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
            if (c1462970o44LIZ2 != null && (interfaceC1162704ZyEl1 = c1462970o44LIZ2.el1()) != null) {
                interfaceC1162704ZyEl1.setValue(C1465100o7V.LIZ);
            }
            RxBus rxBusLIZJ = RxBus.LIZJ();
            C1461840o2F c1461840o2F3 = this.b;
            rxBusLIZJ.LIZ(new C1463170o4O((String) ((InterfaceC1162304Zu) c1461840o2F3.d.LIZ(c1461840o2F3, C1461840o2F.j[2])).getValue(), ReloadPanelType.FROM_CAHCE, false, false, 4));
            InteractGameLocalStatusUtils.LIZJ("open_app_status", String.valueOf(0L));
            InteractGameLocalStatusUtils.LIZ();
            if (C1464450o6S.LIZ.getValue().booleanValue()) {
                ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).notifyLowPriorityDownloadTask(Boolean.TRUE);
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramStop();
            }
            this.d.getClass();
            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("open_platform_xplay");
            this.c.stop();
            this.f = false;
            C0QFP.f.getClass();
            C0QFP c0qfpLIZ = C0QFO.LIZ();
            if (c0qfpLIZ != null && (interfaceC1162204ZtBl1 = c0qfpLIZ.bl1()) != null) {
                interfaceC1162204ZtBl1.setValue(Boolean.FALSE);
            }
            DataCenter dataCenter = this.a.LJIIIIZZ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("xplay_run_status_change", Boolean.FALSE);
            }
            C1464610o6i c1464610o6i3 = this.a;
            if (c1464610o6i3.LJFF != xplayScene || c1464610o6i3.LIZLLL) {
                ToastUtil.centerToast(R.string.__res_0x7f11b3f2);
            }
            if (this.b.Zk1().getValue() == xplayScene && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameTraceUtils = iInteractService.getLinkMicGameTraceUtils()) != null) {
                boolean z = this.a.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopReason: ");
                sb.append(stopReason);
                linkMicGameTraceUtils.LIZ(0, "xplayTerminate", StringBuilderCache.release(sb), z);
            }
        }
    }

    public C1465390o7y(C1464610o6i newEnv, C1461840o2F xplayInternalContext, InterfaceC651700PaX instance, XplayMonitorSession xplayMonitorSession, C1464420o6P xplayLogService) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(xplayMonitorSession, "xplayMonitorSession");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        this.a = newEnv;
        this.b = xplayInternalContext;
        this.c = instance;
        this.d = xplayMonitorSession;
        this.e = xplayLogService;
    }
}
