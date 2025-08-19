package com.bytedance.android.livesdk.ktvimpl.base;

import X.AbstractC1419370mvk;
import X.AbstractC1443570nYm;
import X.AbstractC650700PXl;
import X.C04O3;
import X.C04YF;
import X.C063P;
import X.C0AYH;
import X.C0AYI;
import X.C0C5M;
import X.C0C62;
import X.C0CCE;
import X.C0PMM;
import X.C0PVR;
import X.C0PVX;
import X.C0PWP;
import X.C0PYS;
import X.C0Q6W;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C269830Ab4;
import X.C269880Ab9;
import X.C270180Abd;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C312290C5w;
import X.C438120Gzv;
import X.C649510PSw;
import X.C650040PUx;
import X.C650710PXm;
import X.C650730PXo;
import X.C650740PXp;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1573305z6;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC2359281HGx;
import X.InterfaceC269770Aay;
import X.InterfaceC312270C5u;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.jsbridge.base.AbsAddSongMethod;
import com.bytedance.android.live.browser.jsbridge.base.AddSongParamModel;
import com.bytedance.android.live.browser.jsbridge.base.AddSongResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvEchoChecker;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.chorus.ChorusWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.KtvChallengeWidget;
import com.bytedance.android.livesdk.ktvimpl.speech.LyricsRecognitionWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvControlWidget extends AbsKtvControlWidget implements C0PVX, Observer<KVData> {
    public final InterfaceC269770Aay d;
    public final String e;
    public Pair<C650040PUx, ? extends Disposable> f;
    public int g;
    public final KtvSeiProcessor h;
    public String i;
    public KtvChallengeWidget j;
    public LyricsRecognitionWidget k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C438120Gzv f6679m;
    public final C650710PXm n;
    public final C650730PXo o;
    public C650740PXp p;
    public final boolean q;
    public boolean r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public Pair<? extends C1627510sLS, ? extends Disposable> f6680t;
    public Disposable u;

    @Override // com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget, X.AbstractC650720PXn, X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    public final void Jg() {
        C0C62 c0c62LJI;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        if (isAnchor()) {
            return;
        }
        KtvContext.L1.getClass();
        if (C0PWP.LIZJ(1) && !C0PWP.LJIIIZ()) {
            List<String> interactive_scene = C668970Q5s.LJJL().getInteractive_scene();
            if (interactive_scene != null && (c0c62LJI = C309360Bxj.LJI(this)) != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
                this.r = interactive_scene.contains(String.valueOf(c312290C5wLJJIII.LIZ));
            }
        } else if (C0PWP.LJIIIZ() && C668970Q5s.LJJL().getReceiver_handle_enabled()) {
            this.r = true;
        }
        if (this.r) {
            if (this.p == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                this.p = new C650740PXp(dataCenter, this.n);
                return;
            }
            return;
        }
        this.p = null;
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        WidgetManager widgetManager;
        WidgetManager widgetManager2;
        C650710PXm c650710PXm;
        Integer num;
        int iIntValue;
        Disposable second;
        Disposable second2;
        LiveRoomState value;
        String str;
        InterfaceC1162204Zt<LiveRoomState> interfaceC1162204ZtHl1;
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), InterfaceC1573305z6.class);
        Disposable disposable = this.u;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        ALogger.i(this.e, "onDestroy");
        Integer num2 = this.s;
        if (num2 != null && num2.intValue() == 9) {
            KtvLoggerHelper.LJJJZ("close_live");
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
            if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtHl1 = middlewareRoomContextLIZ.hl1()) != null) {
                value = interfaceC1162204ZtHl1.getValue();
            } else {
                value = null;
            }
            if (value == LiveRoomState.LIVE_FINISHED) {
                str = "live_end";
            } else {
                str = "user_left";
            }
            KtvLoggerHelper.LJJJLZIJ(str);
        }
        Pair<C650040PUx, ? extends Disposable> pair = this.f;
        if (pair != null && (second2 = pair.getSecond()) != null) {
            second2.dispose();
        }
        Pair<? extends C1627510sLS, ? extends Disposable> pair2 = this.f6680t;
        if (pair2 != null && (second = pair2.getSecond()) != null && !second.isDisposed()) {
            second.dispose();
            this.f6680t = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.context, this.f6679m);
        if (!isAnchor() && (num = (c650710PXm = this.n).LJIIIZ) != null && c650710PXm.LJIIIIZZ - num.intValue() >= 30) {
            Pair[] pairArr = new Pair[13];
            int i = c650710PXm.LJIIIIZZ + 1;
            Integer num3 = c650710PXm.LJIIIZ;
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = 0;
            }
            pairArr[0] = TuplesKt.to("total_sync_index", String.valueOf(i - iIntValue));
            pairArr[1] = TuplesKt.to("total_sync_index_end", String.valueOf(c650710PXm.LJIIIIZZ));
            pairArr[2] = TuplesKt.to("im_receive_times", String.valueOf(c650710PXm.LJII));
            pairArr[3] = TuplesKt.to("stream_receive_times", String.valueOf(c650710PXm.LJI));
            pairArr[4] = TuplesKt.to("useLessImIndex", String.valueOf(c650710PXm.LJIILIIL));
            pairArr[5] = TuplesKt.to("useLessSeiIndex", String.valueOf(c650710PXm.LJIIL));
            pairArr[6] = TuplesKt.to("firstSeiIndex", String.valueOf(c650710PXm.LJIIJ));
            pairArr[7] = TuplesKt.to("firstImIndex", String.valueOf(c650710PXm.LJIIJJI));
            pairArr[8] = TuplesKt.to("lastImIndex", String.valueOf(c650710PXm.LJIILL));
            pairArr[9] = TuplesKt.to("lastSeiIndex", String.valueOf(c650710PXm.LJIILJJIL));
            pairArr[10] = TuplesKt.to("total_miss_times", String.valueOf(c650710PXm.LJIIZILJ));
            pairArr[11] = TuplesKt.to("totalReportIndexStart", String.valueOf(c650710PXm.LJIIIZ));
            pairArr[12] = TuplesKt.to("totalReportIndex", String.valueOf(c650710PXm.LJIIIIZZ));
            MiddlewareLiveLogger.inst().sendLog("ttlive_sei_receiver_im_stream", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
        }
        C650740PXp c650740PXp = this.p;
        if (c650740PXp != null) {
            c650740PXp.LIZIZ();
        }
        KtvChallengeWidget ktvChallengeWidget = this.j;
        if (ktvChallengeWidget != null && (widgetManager2 = this.subWidgetManager) != null) {
            widgetManager2.unload(ktvChallengeWidget);
        }
        LyricsRecognitionWidget lyricsRecognitionWidget = this.k;
        if (lyricsRecognitionWidget != null && (widgetManager = this.subWidgetManager) != null) {
            widgetManager.unload(lyricsRecognitionWidget);
        }
        KtvContext.L1.getClass();
        C0PWP.LJI().d = null;
        C0PYS.LJ = false;
        super.onDestroy();
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LIZLLL();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyKtvCardState;
        Observable<AbstractC1443570nYm<Integer>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        Observable<Boolean> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue2;
        PublishSubject publishSubjectOnEvent;
        InterfaceC918970Zue interfaceC918970Zue3;
        int i;
        int i2;
        boolean z;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        Observable<Boolean> observableOnValueChanged3;
        InterfaceC918970Zue interfaceC918970Zue4;
        C0CCE value3;
        BehaviorSubject behaviorSubjectLJJIIJ;
        InterfaceC918970Zue interfaceC918970Zue5;
        InterfaceC312270C5u value4;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        InterfaceC918970Zue interfaceC918970Zue6;
        Observable<Integer> observableOnValueChanged4;
        InterfaceC918970Zue interfaceC918970Zue7;
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1;
        KtvSeiProcessor value5;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LJIIIZ();
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1702306eoCl1 = ktvContextLJI.Cl1()) != null && (value5 = interfaceC1702306eoCl1.getValue()) != null) {
            C650710PXm c650710PXm = this.n;
            c650710PXm.getClass();
            ALogger.i(c650710PXm.LIZLLL, "addStreamInfoReciever");
            c650710PXm.LIZ.add(value5);
        }
        if (this.r && !isAnchor()) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init IMStreamInfoCatcher");
            sb.append(", invoke class :");
            sb.append(KtvControlWidget.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            this.p = new C650740PXp(dataCenter, this.n);
        }
        KtvContext ktvContextLJI2 = C0PWP.LJI();
        ktvContextLJI2.d = this.dataCenter;
        if (((Boolean) C668970Q5s.LLF.getValue(null, C668970Q5s.LIZ[100])).booleanValue()) {
            InterfaceC1162704Zy<C0AYH> interfaceC1162704ZyAl1 = ktvContextLJI2.al1();
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            interfaceC1162704ZyAl1.setValue(new C0AYH(dataCenter2));
        }
        if (KtvContext.T1 && ktvContextLJI2.sl1().getValue() == null) {
            C0PVR c0pvr = new C0PVR();
            ktvContextLJI2.sl1().setValue(c0pvr);
            ktvContextLJI2.Cl1().getValue().LIZJ(c0pvr, 1.0f);
        }
        this.d.LIZ(AbsKtvControlWidget.WidgetType.CHORUS, new ChorusWidget());
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIl1 = ktvContextLJI2.il1();
        if (interfaceC1162204ZtIl1 != null && (observableOnValueChanged4 = interfaceC1162204ZtIl1.onValueChanged()) != null && (interfaceC918970Zue7 = (InterfaceC918970Zue) observableOnValueChanged4.as(autoDispose())) != null) {
            interfaceC918970Zue7.LIZ(new AConsumerS102S0100000_15((Function1) new AnonymousClass3(this), 178));
        }
        final InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (interfaceC1591810rPsLJIIJJI != null && c0c62LJI != null) {
            ((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).registerExternalMethodFactory(new AbstractC1419370mvk(interfaceC1591810rPsLJIIJJI) { // from class: X.0BsV
                public final InterfaceC1591810rPs LIZ;

                {
                    Intrinsics.checkNotNullParameter(interfaceC1591810rPsLJIIJJI, "roomContext");
                    this.LIZ = interfaceC1591810rPsLJIIJJI;
                }

                @Override // X.AbstractC1419370mvk
                public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("addSong", new BaseStatefulMethod.Provider() { // from class: X.0Ach
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new AbsAddSongMethod<AddSongParamModel, AddSongResultModel>() { // from class: X.0Acd
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void invoke(Object obj, CallContext context) {
                                    KtvMusic ktvMusic;
                                    InterfaceC1616790s4A interfaceC1616790s4A;
                                    C269780Aaz c269780Aaz;
                                    IInteractService iInteractService;
                                    InterfaceC308780Bwn interfaceC308780BwnTeamFightService;
                                    InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
                                    Integer value6;
                                    AddSongParamModel params = (AddSongParamModel) obj;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    try {
                                        ktvMusic = (KtvMusic) GsonHelper.get().fromJson(params.getSong(), KtvMusic.class);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.j.ktv12", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                        ktvMusic = new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null);
                                    }
                                    String fromRequestType = params.getFromRequestType();
                                    if (fromRequestType == null) {
                                        fromRequestType = "mark";
                                    }
                                    String requestType = params.getRequestType();
                                    if (requestType == null) {
                                        requestType = "request";
                                    }
                                    Comparable queryUserId = params.getQueryUserId();
                                    if (queryUserId == null) {
                                        queryUserId = 0L;
                                    }
                                    String enterFrom = params.getEnterFrom();
                                    if (enterFrom == null) {
                                        enterFrom = "";
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("request_type", requestType);
                                    linkedHashMap.put("to_user_id", queryUserId);
                                    linkedHashMap.put("enter_from", enterFrom);
                                    Intrinsics.checkNotNull(ktvMusic);
                                    MusicPanel musicPanel = new MusicPanel(ktvMusic, 0, fromRequestType, false, null, null, linkedHashMap, 536870390);
                                    AddMusicControlNode addMusicControlNode = new AddMusicControlNode(musicPanel, (C0PZY) null, 6);
                                    C652340PbZ.LJ(addMusicControlNode, context.getContext(), "ksong_mark_panel", null, true, 12);
                                    KtvContext.L1.getClass();
                                    if (!C0PWP.LIZJ(8) && !C0PWP.LIZJ(32)) {
                                        C650330PWa.n.getClass();
                                        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                                        if (c650330PWaLIZ == null || (interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1()) == null || (value6 = interfaceC1162704ZyDl1.getValue()) == null || value6.intValue() != 1) {
                                            if (((Boolean) C0Q6W.i0.getValue(null, C0Q6W.LIZ[292])).booleanValue() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (interfaceC308780BwnTeamFightService = iInteractService.teamFightService()) != null && interfaceC308780BwnTeamFightService.isTeamFightShowing()) {
                                                c269780Aaz = new C269780Aaz(1, Boolean.FALSE, fromRequestType, musicPanel, null, null, null, null, ReportExperiment.MASK_REPORT);
                                            } else {
                                                c269780Aaz = new C269780Aaz(1, null, fromRequestType, musicPanel, null, null, null, null, 242);
                                            }
                                            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).sendKtvComponentV2Command(c269780Aaz);
                                            return;
                                        }
                                    }
                                    C650040PUx.o.getClass();
                                    C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                                    if (c650040PUxLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c650040PUxLIZ.d.LIZ(c650040PUxLIZ, C650040PUx.p[2])) != null) {
                                        Context context2 = context.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                        interfaceC1616790s4A.LIZ(new C270270Abm(context2, addMusicControlNode));
                                    }
                                }
                            };
                        }
                    }));
                }

                @Override // X.AbstractC1419370mvk
                public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    final InterfaceC1591810rPs interfaceC1591810rPs = this.LIZ;
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("orderSongSuccess", new BaseStatelessMethod<C267310ASw, Object>(this.LIZ) { // from class: X.0ASv
                        public final InterfaceC1591810rPs a;

                        {
                            Intrinsics.checkNotNullParameter(roomContext, "roomContext");
                            this.a = roomContext;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:49:0x00c6  */
                        /* JADX WARN: Removed duplicated region for block: B:58:0x0113  */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x012e  */
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invoke(X.C267310ASw r10, com.bytedance.ies.web.jsbridge2.CallContext r11) {
                            /*
                                Method dump skipped, instructions count: 309
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C267300ASv.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):java.lang.Object");
                        }
                    }), TuplesKt.to("openSongDialog", new BaseStatelessMethod<C308180Bvp, Object>(interfaceC1591810rPs) { // from class: X.0Bvq
                        public final InterfaceC1591810rPs a;

                        {
                            Intrinsics.checkNotNullParameter(interfaceC1591810rPs, "roomContext");
                            this.a = interfaceC1591810rPs;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final Object invoke(C308180Bvp c308180Bvp, CallContext p1) {
                            InterfaceC1616790s4A<C0PU0> interfaceC1616790s4AZl1;
                            C308180Bvp p0 = c308180Bvp;
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            Intrinsics.checkNotNullParameter(p1, "p1");
                            KtvContext.L1.getClass();
                            KtvContext ktvContextLJI3 = C0PWP.LJI();
                            if (ktvContextLJI3 != null && (interfaceC1616790s4AZl1 = ktvContextLJI3.zl1()) != null) {
                                interfaceC1616790s4AZl1.LIZ(new C0PU0(p0.LIZ(), false, p0.LIZIZ()));
                            }
                            return Boolean.TRUE;
                        }
                    }));
                }
            }).as(autoDispose())).LIZIZ();
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJI.LJJ();
            if (interfaceC1702406epLJJ != null && (value4 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value4.LJJIIJ()) != null && (interfaceC918970Zue6 = (InterfaceC918970Zue) behaviorSubjectLJJIIJ2.as(autoDispose())) != null) {
                interfaceC918970Zue6.LIZ(new AConsumerS102S0100000_15((Function1) new KtvControlWidget$onCreate$4$1(this), 178));
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = c0c62LJI.LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value3.LJJIIJ()) != null && (interfaceC918970Zue5 = (InterfaceC918970Zue) behaviorSubjectLJJIIJ.as(autoDispose())) != null) {
                interfaceC918970Zue5.LIZ(new AConsumerS102S0100000_15((Function1) new KtvControlWidget$onCreate$4$2(this), 178));
            }
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 406), 178));
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C649510PSw.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 407), 178));
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNb = interfaceC1591810rPsLJIIJJI.nb();
            if (interfaceC1162204ZtNb != null && (observableOnValueChanged3 = interfaceC1162204ZtNb.onValueChanged()) != null && (interfaceC918970Zue4 = (InterfaceC918970Zue) observableOnValueChanged3.as(autoDispose())) != null) {
                interfaceC918970Zue4.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 408), 178));
            }
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = c0c62LJI.LJJ();
            boolean z2 = false;
            if (interfaceC1702406epLJJ2 != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null) {
                i = c312290C5wLJJIII2.LIZ;
            } else {
                i = 0;
            }
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ3 = c0c62LJI.LJJ();
            if (interfaceC1702406epLJJ3 != null && (value = interfaceC1702406epLJJ3.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
                i2 = c312290C5wLJJIII.LIZIZ;
            } else {
                i2 = 0;
            }
            if (i == 9 && i2 == 0) {
                z = true;
            } else {
                z = false;
                if (i == 9 && i2 == 61) {
                    z2 = true;
                }
            }
            KtvUtilsKt.LJIIL(z, z2);
        }
        InterfaceC1616790s4A interfaceC1616790s4A = (InterfaceC1616790s4A) ktvContextLJI2.Q.LIZ(ktvContextLJI2, KtvContext.P1[30]);
        if (interfaceC1616790s4A != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (interfaceC918970Zue3 = (InterfaceC918970Zue) publishSubjectOnEvent.as(autoDispose())) != null) {
            interfaceC918970Zue3.LIZJ(new AConsumerS102S0100000_15(this, 177), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(98), 178));
        }
        ArrayList<Integer> arrayList = C269830Ab4.LIZ;
        C309490Bxw.LIZJ();
        ALogger.w("KtvComponent_MergeMode", "KtvControl onCreate, isEnableKtvComponentV2=true");
        if (isAnchor()) {
            this.d.LIZ(AbsKtvControlWidget.WidgetType.KTV_COMPONENT_V2_ANCHOR_LOGIC, new KtvComponentAnchorLogicWidget(this.d));
        } else if (!C269830Ab4.LJ()) {
            this.d.LIZ(AbsKtvControlWidget.WidgetType.KTV_COMPONENT_V2_ANCHOR_LOGIC, new KtvComponentAudienceLogicWidget(this.d));
        }
        enableSubWidgetManager();
        this.j = new KtvChallengeWidget();
        WidgetManager widgetManager = this.subWidgetManager;
        if (widgetManager != null) {
            widgetManager.load(this.j);
        }
        if (isAnchor()) {
            enableSubWidgetManager();
            this.k = new LyricsRecognitionWidget();
            WidgetManager widgetManager2 = this.subWidgetManager;
            if (widgetManager2 != null) {
                widgetManager2.load(this.k);
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.context, this.f6679m, intentFilter);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ktv.ba.ktv9", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("KtvcontrolWidget", "register usb Receiver fail");
        }
        this.dataCenter.observe("cmd_open_ktv_component_with_link_check", this);
        this.dataCenter.observe("cmd_open_play_mode_after_linkin", this);
        this.dataCenter.observe("cmd_open_play_mode_direct", this);
        if (C063P.LIZIZ(getComponentContext())) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKa = C309360Bxj.LJIIJJI(this).Ka();
            if (interfaceC1162204ZtKa != null && (observableOnValueChanged2 = interfaceC1162204ZtKa.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged2.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue2.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS887S0100000_3(this, 810), 178));
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null && (interfaceC1162704ZyKtvCardState = iKtvService.ktvCardState()) != null && (observableOnValueChanged = interfaceC1162704ZyKtvCardState.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS887S0100000_3(this, 811), 178));
            }
            C063P.LIZJ(getComponentContext(), InterfaceC1573305z6.class, this);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.ktvimpl.base.KtvControlWidget$onCreate$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, KtvControlWidget.class, "handleKtvAllStateChanged", "handleKtvAllStateChanged(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            android.util.Pair<String, InterfaceC2359281HGx> pairProvideStageModeLogInjector;
            Disposable second;
            Object obj;
            C650040PUx first;
            String relevantLiveEnterRoomExtraParams;
            InterfaceC1162304Zu interfaceC1162304Zu;
            InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
            KtvControlWidget ktvControlWidget = (KtvControlWidget) this.receiver;
            ktvControlWidget.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleKtvAllStateChanged:newState");
            sb.append(i);
            sb.append(",curState:");
            sb.append(ktvControlWidget.g);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(KtvControlWidget.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            int i2 = ktvControlWidget.g;
            if (i != i2) {
                if (C270180Abd.LIZ(i2, 8) != C270180Abd.LIZ(i, 8)) {
                    boolean zLIZ = C270180Abd.LIZ(i, 8);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("toggleAudioKtv,openAudioKtv:");
                    sb3.append(zLIZ);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    String strLIZIZ2 = C269880Ab9.LIZIZ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease2);
                    sb4.append(", invoke class :");
                    sb4.append(KtvControlWidget.class.getSimpleName());
                    ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
                    IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                    if (iKtvService != null) {
                        pairProvideStageModeLogInjector = iKtvService.provideStageModeLogInjector();
                    } else {
                        pairProvideStageModeLogInjector = null;
                    }
                    if (zLIZ) {
                        Pair<C650040PUx, ? extends Disposable> pair = ktvControlWidget.f;
                        if (pair != null) {
                            first = pair.getFirst();
                        } else {
                            first = null;
                        }
                        try {
                            C0C62 c0c62LJI = C309360Bxj.LJI(ktvControlWidget);
                            if (c0c62LJI != null && (relevantLiveEnterRoomExtraParams = c0c62LJI.getRelevantLiveEnterRoomExtraParams()) != null) {
                                JSONObject jSONObject = new JSONObject(relevantLiveEnterRoomExtraParams);
                                long jOptLong = jSONObject.optLong("linkmic_ktv_song_id");
                                if (jOptLong != 0 && first != null && (interfaceC1162204ZtEl1 = first.el1()) != null) {
                                    interfaceC1162204ZtEl1.setValue(Long.valueOf(jOptLong));
                                }
                                String strOptString = jSONObject.optString("linkmic_ktv_song_name");
                                if (strOptString != null && strOptString.length() > 0 && first != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) first.g.LIZ(first, C650040PUx.p[5])) != null) {
                                    interfaceC1162304Zu.setValue(strOptString);
                                }
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ktv9", "hrel4livex", "org/json/JSONException", ProfileManager.VERSION);
                            ALogger.e(ktvControlWidget.e, "handle relevant live extra failed", e);
                        }
                        if (pairProvideStageModeLogInjector != null) {
                            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                            Object obj2 = pairProvideStageModeLogInjector.first;
                            Object obj3 = pairProvideStageModeLogInjector.second;
                            Intrinsics.checkNotNull(obj3);
                            middlewareLiveLoggerInst.addSendLogFilter(obj2, (InterfaceC2359281HGx) obj3);
                        }
                    } else {
                        if (pairProvideStageModeLogInjector != null && (obj = pairProvideStageModeLogInjector.first) != null) {
                            MiddlewareLiveLogger.inst().removeSendLogFilter(obj);
                        }
                        Pair<C650040PUx, ? extends Disposable> pair2 = ktvControlWidget.f;
                        if (pair2 != null && (second = pair2.getSecond()) != null) {
                            second.dispose();
                        }
                    }
                    boolean z = !zLIZ;
                    if (!ktvControlWidget.isAnchor() && z) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("KtvControl toggleAudienceWidget, isEnableKtvComponentV2=");
                        ArrayList<Integer> arrayList = C269830Ab4.LIZ;
                        C309490Bxw.LIZJ();
                        sb5.append(true);
                        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb5));
                    }
                    if (zLIZ) {
                        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                        if (iPerformanceManager != null) {
                            iPerformanceManager.onModuleStart("multi_audio_ktv", null);
                        }
                    } else {
                        IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                        if (iPerformanceManager2 != null) {
                            iPerformanceManager2.onModuleStop("multi_audio_ktv");
                        }
                    }
                    C0PYS.LJ = zLIZ;
                }
                ktvControlWidget.g = i;
            }
            ktvControlWidget.Jg();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Gzv] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0PXo] */
    public KtvControlWidget(InterfaceC269770Aay loader) {
        KtvSeiProcessor value;
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1;
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.d = loader;
        this.e = "KtvControlWidget";
        KtvContext.L1.getClass();
        this.g = C0PWP.LJ();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1702306eoCl1 = ktvContextLJI.Cl1()) != null) {
            value = interfaceC1702306eoCl1.getValue();
        } else {
            value = null;
        }
        this.h = value;
        this.i = "";
        this.f6679m = new BroadcastReceiver() { // from class: X.0Gzv
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public static void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                if (Intrinsics.areEqual("android.hardware.usb.action.USB_DEVICE_ATTACHED", intent.getAction())) {
                    KtvEchoChecker.LIZ(context);
                }
            }
        };
        final C650710PXm c650710PXm = new C650710PXm();
        this.n = c650710PXm;
        this.o = new AbstractC650700PXl(c650710PXm) { // from class: X.0PXo
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c650710PXm);
                Intrinsics.checkNotNullParameter(c650710PXm, "processor");
            }
        };
        this.q = !((Boolean) C0Q6W.LJIIJ.getValue(null, C0Q6W.LIZ[9])).booleanValue();
        this.r = C668970Q5s.LJJL().getReceiver_handle_enabled();
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // X.AbstractC650720PXn, X.InterfaceC1573305z6
    public final void onSei(String sei) {
        KtvSeiProcessor ktvSeiProcessor;
        String str;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!this.isViewValid || this.l) {
            return;
        }
        if (!this.q || ((ktvSeiProcessor = this.h) != null && (str = (String) ktvSeiProcessor.i.invoke(sei)) != null && LiveSeiUtil.INSTANCE.isJSONType(str))) {
            if (this.r) {
                C650730PXo c650730PXo = this.o;
                c650730PXo.getClass();
                if (((Boolean) C0Q6W.LJIIJ.getValue(null, C0Q6W.LIZ[9])).booleanValue() && !LiveSeiUtil.INSTANCE.checkSeiValid(sei)) {
                    return;
                }
                try {
                    JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(sei);
                    if (rawSeiJsonObject == null) {
                        return;
                    }
                    c650730PXo.LIZ(2, sei, rawSeiJsonObject);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.pla4.ut.sei2", "osei", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("SeiStreamInfoCatcher", "to jsonObject fail");
                    return;
                }
            }
            KtvSeiProcessor ktvSeiProcessor2 = this.h;
            if (ktvSeiProcessor2 == null) {
                return;
            }
            ktvSeiProcessor2.LIZLLL(this, sei);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair pair;
        Pair pair2;
        int i;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -2016471229) {
                if (iHashCode != -141909622) {
                    if (iHashCode == 1811180216 && key.equals("cmd_open_ktv_component_with_link_check") && (pair2 = (Pair) kVData.getData()) != null && ((Boolean) pair2.getFirst()).booleanValue()) {
                        String str = (String) pair2.getSecond();
                        if (C0PMM.LIZ(this.dataCenter)) {
                            C0PWP c0pwp = KtvContext.L1;
                            c0pwp.getClass();
                            if (!C0PWP.LIZJ(1)) {
                                C0C62 c0c62LJI = C309360Bxj.LJI(this);
                                if (c0c62LJI != null && (interfaceC1702406epLLIIZ = c0c62LJI.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                                    i = c0c5mLJJIII.LIZ;
                                } else {
                                    i = 0;
                                }
                                C0CCE.LIZ.getClass();
                                if (!C0AYI.LIZIZ.contains(Integer.valueOf(i))) {
                                    this.i = str;
                                    this.dataCenter.lambda$put$1("data_room_video_talk_log_open_success_for_enter_from", str);
                                    this.dataCenter.lambda$put$1("cmd_init_video_talk_room_with_pending_play_mode", 10);
                                    return;
                                } else {
                                    c0pwp.getClass();
                                    C0PWP.LIZ(1);
                                    return;
                                }
                            }
                            return;
                        }
                        this.dataCenter.lambda$put$1("cmd_init_video_ktv", Boolean.TRUE);
                        return;
                    }
                    return;
                }
                if (!key.equals("cmd_open_play_mode_direct")) {
                    return;
                }
                String str2 = (String) kVData.getData();
                C0PWP c0pwp2 = KtvContext.L1;
                c0pwp2.getClass();
                boolean zLIZJ = C0PWP.LIZJ(1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CMD_OPEN_PLAY_MODE_DIRECT, ");
                sb.append(str2);
                sb.append(",isKtvOpened:");
                sb.append(zLIZJ);
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(KtvControlWidget.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                if (zLIZJ) {
                    return;
                }
                c0pwp2.getClass();
                C0PWP.LIZ(1);
                return;
            }
            if (!key.equals("cmd_open_play_mode_after_linkin") || (pair = (Pair) kVData.getData()) == null) {
                return;
            }
            Integer num = (Integer) pair.getFirst();
            pair.getSecond();
            if (num == null || num.intValue() != 10) {
                return;
            }
            KtvContext.L1.getClass();
            C0PWP.LIZ(1);
        }
    }
}
