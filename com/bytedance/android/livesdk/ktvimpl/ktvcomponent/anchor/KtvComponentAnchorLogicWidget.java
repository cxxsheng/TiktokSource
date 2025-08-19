package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor;

import X.AbstractC1443570nYm;
import X.C04YF;
import X.C063G;
import X.C066Q;
import X.C066R;
import X.C066S;
import X.C078W;
import X.C0AYX;
import X.C0AYY;
import X.C0C07;
import X.C0C5U;
import X.C0C62;
import X.C0CIP;
import X.C0CKT;
import X.C0PK2;
import X.C0PR0;
import X.C0PR1;
import X.C0PR3;
import X.C0PRG;
import X.C0PSC;
import X.C0PWP;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1673506aA;
import X.C183P;
import X.C183Q;
import X.C1944507cm;
import X.C2585809y1;
import X.C268680AYd;
import X.C269530Aaa;
import X.C269730Aau;
import X.C269750Aaw;
import X.C269780Aaz;
import X.C269830Ab4;
import X.C270180Abd;
import X.C270760AcZ;
import X.C271180AdF;
import X.C282380AvJ;
import X.C289910BHu;
import X.C300370BjE;
import X.C307620Buv;
import X.C307640Bux;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C310440BzT;
import X.C312290C5w;
import X.C313670CBe;
import X.C648970PQu;
import X.C650330PWa;
import X.C668970Q5s;
import X.C844603Bp;
import X.C936650aNA;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC15853062m;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC267380ATd;
import X.InterfaceC269540Aab;
import X.InterfaceC269770Aay;
import X.InterfaceC312270C5u;
import X.InterfaceC655010Pfs;
import X.InterfaceC918970Zue;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.AnchorInteractionData;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvConflictScene;
import com.bytedance.android.livesdk.ktvapi.model.PanelType;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.OpenKtvComponentResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class KtvComponentAnchorLogicWidget extends C0PR3 implements OnMessageListener {
    public final InterfaceC269770Aay d;
    public boolean e;
    public final IRoom f;
    public C650330PWa g;
    public final CompositeDisposable h;
    public final C1944507cm i;
    public boolean j;
    public final C1944507cm k;
    public KtvComponentUIWidget l;

    /* renamed from: m, reason: collision with root package name */
    public MultiChorusWidget f6715m;
    public long n;
    public boolean o;
    public final C844603Bp p;

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CloseSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseSource[] $VALUES;
        public static final CloseSource MANUAL;
        public static final CloseSource NOTHING;
        public static final CloseSource NOT_MANUAL;
        public final int value;

        public static EnumEntries<CloseSource> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CloseSource[] values() {
            return (CloseSource[]) $VALUES.clone();
        }

        static {
            CloseSource closeSource = new CloseSource("NOTHING", 0, 0);
            NOTHING = closeSource;
            CloseSource closeSource2 = new CloseSource("MANUAL", 1, 1);
            MANUAL = closeSource2;
            CloseSource closeSource3 = new CloseSource("NOT_MANUAL", 2, 2);
            NOT_MANUAL = closeSource3;
            CloseSource[] closeSourceArr = {closeSource, closeSource2, closeSource3};
            $VALUES = closeSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeSourceArr);
        }

        public static CloseSource valueOf(String str) {
            return (CloseSource) Enum.valueOf(CloseSource.class, str);
        }

        public CloseSource(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OpenSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OpenSource[] $VALUES;
        public static final OpenSource AUTO;
        public static final OpenSource CHORUS;
        public static final OpenSource NORMAL;
        public static final OpenSource UNKNOW;
        public final int value;

        public static EnumEntries<OpenSource> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static OpenSource[] values() {
            return (OpenSource[]) $VALUES.clone();
        }

        static {
            OpenSource openSource = new OpenSource("UNKNOW", 0, 0);
            UNKNOW = openSource;
            OpenSource openSource2 = new OpenSource("NORMAL", 1, 1);
            NORMAL = openSource2;
            OpenSource openSource3 = new OpenSource("AUTO", 2, 2);
            AUTO = openSource3;
            OpenSource openSource4 = new OpenSource("CHORUS", 3, 3);
            CHORUS = openSource4;
            OpenSource[] openSourceArr = {openSource, openSource2, openSource3, openSource4};
            $VALUES = openSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(openSourceArr);
        }

        public static OpenSource valueOf(String str) {
            return (OpenSource) Enum.valueOf(OpenSource.class, str);
        }

        public OpenSource(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean th() {
        C269730Aau c269730Aau;
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LJ) {
            return true;
        }
        return false;
    }

    public final void Ah() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLl1;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        KtvContext.L1.getClass();
        C0PWP.LJIIJJI(1);
        C650330PWa c650330PWa = this.g;
        if (c650330PWa != null && (interfaceC1162704ZyDl1 = c650330PWa.dl1()) != null) {
            interfaceC1162704ZyDl1.setValue(0);
        }
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtLl1 = ktvContextLJI.ll1()) != null) {
            interfaceC1162204ZtLl1.setValue(0);
        }
        Dh("auto");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ch() {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl12;
        Integer value2;
        MutableLiveData mutableLiveDataLIZIZ;
        C269730Aau c269730Aau;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyDl12 = c650330PWaLIZ.dl1()) != null && (value2 = interfaceC1162704ZyDl12.getValue()) != null && value2.intValue() == 1 && (mutableLiveDataLIZIZ = C268680AYd.LIZIZ()) != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && !c269730Aau.LJ) {
            Lg();
            return;
        }
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyDl1 = c650330PWaLIZ2.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.intValue() == 1) {
            return;
        }
        Kg(new C269780Aaz(1, null, "webcast_open_live", null, Boolean.FALSE, "webcast_open_live", null, Boolean.TRUE, 74));
    }

    public final void Lg() {
        if (th()) {
            return;
        }
        Observable<C12M5<C2585809y1>> observableUpdateRealTimeChorusSwitch = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).updateRealTimeChorusSwitch(C309490Bxw.LIZ().getRoomId(), true);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableUpdateRealTimeChorusSwitch.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(88), 35), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(89), 35));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget.onDestroy():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zContains;
        InterfaceC1162704Zy<Pair<Integer, String>> interfaceC1162704ZyLJJII;
        Pair<Integer, String> value;
        Integer first;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ;
        ArrayList<Integer> value2;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLJJI;
        List<Long> playModes;
        InterfaceC1616790s4A<C269750Aaw> interfaceC1616790s4AMl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        C0C5U pkServiceExternal;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent2;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1;
        Observable<AbstractC1443570nYm<C269780Aaz>> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue2;
        C0C62 c0c62LJI;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value3;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe3;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value4;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe4;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(KtvComponentAnchorLogicWidget$initDataContext$pair$1.INSTANCE);
        C650330PWa c650330PWa = (C650330PWa) pairLIZ.getFirst();
        this.h.add((Disposable) pairLIZ.getSecond());
        C183Q.LIZ(C650330PWa.class, c650330PWa);
        this.g = c650330PWa;
        InterfaceC1162704Zy<C0AYX> interfaceC1162704ZyBl1 = c650330PWa.bl1();
        if (interfaceC1162704ZyBl1 != null) {
            interfaceC1162704ZyBl1.setValue(new ViewModelProvider(this).get(KSongSettingViewModel.class));
        }
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$initDataContext$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C269730Aau) obj).LIZ);
                }
            }, new Observer() { // from class: X.0AYR
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
                    if (obj != null) {
                        C650330PWa.n.getClass();
                        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null) {
                            interfaceC1162704ZyJl1.setValue(obj);
                        }
                    }
                }
            });
        }
        MutableLiveData mutableLiveDataLIZIZ2 = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ2 != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ2, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$initDataContext$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C269730Aau) obj).LIZLLL);
                }
            }, new AObjectS145S0100000_5(this, 13));
        }
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.KTV_MESSAGE.getIntType(), this);
        }
        KtvContext.L1.getClass();
        Bh(!C270180Abd.LIZ(C0PWP.LJI().il1().getValue().intValue(), 8));
        Lazy lazy = KtvSettingHelper.LIZ;
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1702406epLJJ2 = c0c62LJI2.LJJ()) != null && (value4 = interfaceC1702406epLJJ2.getValue()) != null && (behaviorSubjectLJJIIJ2 = value4.LJJIIJ()) != null && (disposableSubscribe4 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, BalanceExecutionNormalLow.ID), 35))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.h);
        }
        if (LiveComponentStrategySwitch.enableAnchorStrategy()) {
            KtvContext ktvContextLJI = C0PWP.LJI();
            C951570alE c951570alE = ktvContextLJI.H1;
            KProperty<?>[] kPropertyArr = KtvContext.P1;
            C269780Aaz c269780Aaz = (C269780Aaz) ((InterfaceC1162304Zu) c951570alE.LIZ(ktvContextLJI, kPropertyArr[50])).getValue();
            if (c269780Aaz != null) {
                Kg(c269780Aaz);
            }
            KtvContext ktvContextLJI2 = C0PWP.LJI();
            ((InterfaceC1162304Zu) ktvContextLJI2.H1.LIZ(ktvContextLJI2, kPropertyArr[50])).setValue(null);
        }
        if (C668970Q5s.LJIIJ() && (c0c62LJI = C309360Bxj.LJI(this)) != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value3 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value3.LJJIIJ()) != null && (disposableSubscribe3 = behaviorSubjectLJJIIJ.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 161), 35))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.h);
        }
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyCl1 = c650330PWaLIZ.cl1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyCl1.onValueChanged()) != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableOnValueChanged2.as(autoDispose())) != null) {
            interfaceC918970Zue2.LIZ(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 162), 35));
        }
        KtvContext ktvContextLJI3 = C0PWP.LJI();
        if (ktvContextLJI3 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) ktvContextLJI3.g.LIZ(ktvContextLJI3, KtvContext.P1[0])) != null && (publishSubjectOnEvent2 = interfaceC1616790s4A.onEvent()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) publishSubjectOnEvent2.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS93S0100000_5((Function1) new KtvComponentAnchorLogicWidget$subscribeAll$6(this), 35));
        }
        IMultiLinkServiceExternal iMultiLinkServiceExternal = (IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class);
        if (iMultiLinkServiceExternal != null && (pkServiceExternal = iMultiLinkServiceExternal.getPkServiceExternal()) != null) {
            pkServiceExternal.LJI(this.p);
        }
        KtvContext ktvContextLJI4 = C0PWP.LJI();
        if (ktvContextLJI4 != null && (interfaceC1616790s4AMl1 = ktvContextLJI4.ml1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AMl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 163), 35))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.h);
        }
        MultiChorusWidget multiChorusWidget = new MultiChorusWidget();
        this.f6715m = multiChorusWidget;
        InterfaceC269770Aay interfaceC269770Aay = this.d;
        AbsKtvControlWidget.WidgetType widgetType = AbsKtvControlWidget.WidgetType.MULTI_CHORUS;
        Intrinsics.checkNotNull(multiChorusWidget);
        interfaceC269770Aay.LIZ(widgetType, multiChorusWidget);
        MultiChorusWidget multiChorusWidget2 = this.f6715m;
        Intrinsics.checkNotNull(multiChorusWidget2);
        multiChorusWidget2.Lg(this, new AObjectS145S0100000_5(this, 14));
        ILinkerDetail linkerDetail = this.f.getLinkerDetail();
        if (linkerDetail != null && (playModes = linkerDetail.getPlayModes()) != null) {
            zContains = playModes.contains(21L);
        } else {
            zContains = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentAnchorLogicWidget:getSettingIfNeed, linkerDetail.playModes contains = ");
        sb.append(zContains);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        if (zContains) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            CompositeDisposable compositeDisposable = this.h;
            Observable<C12M5<KtvComponentSetting>> audienceSingEnableSetting = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).getAudienceSingEnableSetting(this.f.getRoomId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            compositeDisposable.add(audienceSingEnableSetting.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 76), 35), new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 9), 35)));
        }
        if (KtvCommonSettingHelper.LIZIZ() && !this.f.isLiveTypeAudio() && C282380AvJ.LIZ() == 0 && (interfaceC1162204ZtLJJI = C309360Bxj.LJI(this).LJJI()) != null && interfaceC1162204ZtLJJI.getValue().intValue() == 36) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS836S0100000_5(this, 6));
        } else {
            C0CIP c0cipLIZ = C313670CBe.LIZ();
            if (c0cipLIZ != null && (interfaceC1162704ZyLIZIZ = c0cipLIZ.LIZIZ()) != null && (value2 = interfaceC1162704ZyLIZIZ.getValue()) != null && value2.contains(21)) {
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS836S0100000_5(this, 7));
            } else {
                C0C62 c0c62LJI3 = C309360Bxj.LJI(this);
                if (c0c62LJI3 != null && (interfaceC1162704ZyLJJII = c0c62LJI3.LJJII()) != null && (value = interfaceC1162704ZyLJJII.getValue()) != null && (first = value.getFirst()) != null && first.intValue() > 0) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS836S0100000_5(this, 8));
                }
            }
        }
        MutableLiveData mutableLiveDataLIZIZ3 = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ3 != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ3, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget.onCreate.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C269730Aau) obj).LJ);
                }
            }, new AObjectS145S0100000_5(this, 12));
        }
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c650330PWaLIZ2.d.LIZ(c650330PWaLIZ2, C650330PWa.o[2])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 154), 35))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
    }

    public final void xh(MusicPanel musicPanel) {
        KtvComponentUIWidget ktvComponentUIWidget = this.l;
        if (ktvComponentUIWidget != null) {
            Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
            KtvComponentOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                Context context = ktvComponentUIWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                interfaceC655010PfsLIZ.Oa0(context, musicPanel, null, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.07cm] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.07cm] */
    public KtvComponentAnchorLogicWidget(InterfaceC269770Aay loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.d = loader;
        this.f = C309490Bxw.LIZJ();
        this.h = new CompositeDisposable();
        final KtvComponentAnchorLogicWidget$moreAccessBehavior$1 ktvComponentAnchorLogicWidget$moreAccessBehavior$1 = new KtvComponentAnchorLogicWidget$moreAccessBehavior$1(this);
        final String str = "more";
        this.i = new C078W(str, ktvComponentAnchorLogicWidget$moreAccessBehavior$1) { // from class: X.07cm
            public final String a;
            public final Function1<String, Unit> b;
            public DataCenter c;
            public View d;

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // X.C078W
            public final void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1944507cm.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void qd(AbstractC1128204Mr command) {
                DataCenter dataCenter;
                Intrinsics.checkNotNullParameter(command, "command");
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
                if (command instanceof C07BP) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open bgm panel, ");
                    C07BP c07bp = (C07BP) command;
                    sb.append(c07bp.LIZ);
                    ALogger.d("ANCHOR_TASK", StringBuilderCache.release(sb));
                    Object obj = c07bp.LIZ;
                    if ((obj instanceof DataCenter) && (dataCenter = (DataCenter) obj) != null) {
                        this.c = dataCenter;
                        onClick(null);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str, "function");
                this.a = str;
                this.b = ktvComponentAnchorLogicWidget$moreAccessBehavior$1;
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                String ownerUserIdString;
                long roomId;
                String currentFunctionType;
                String str2;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value;
                InterfaceC1162204Zt<IRoom> room2;
                IRoom value2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                this.c = dataCenter;
                this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                if (C06BI.LIZ.getValue().booleanValue()) {
                    if (C0C07.LJJJJL.LIZ().booleanValue()) {
                        UIUtils.setViewVisibility(this.d, 0);
                    } else {
                        UIUtils.setViewVisibility(this.d, 8);
                    }
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ == null || (room2 = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value2 = room2.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value = room.getValue()) != null) {
                    roomId = value.getRoomId();
                } else {
                    roomId = 0;
                }
                String currentFunctionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
                if (currentFunctionType2 != null && currentFunctionType2.length() != 0) {
                    currentFunctionType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
                } else {
                    currentFunctionType = "live";
                }
                if (Intrinsics.areEqual(this.a, "more")) {
                    str2 = "more_panel";
                } else {
                    str2 = "interaction_button";
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_music_icon_show", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", ownerUserIdString), TuplesKt.to("room_id", String.valueOf(roomId)), TuplesKt.to("live_type", KtvLoggerHelper.LJJIIZI()), TuplesKt.to("function_type", currentFunctionType), TuplesKt.to("source", str2)), IRoom.class);
            }

            public static void LIZ(C1944507cm c1944507cm, View view) {
                String str2;
                String ownerUserIdString;
                long roomId;
                String str3;
                String simpleName;
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
                InterfaceC312270C5u value;
                C312290C5w c312290C5wLJJIII;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value2;
                InterfaceC1162204Zt<IRoom> room2;
                IRoom value3;
                c1944507cm.getClass();
                if (C06BI.LIZ.getValue().booleanValue()) {
                    PluginProperty<Boolean> pluginProperty = C0C07.LJJJJL;
                    Boolean bool = Boolean.FALSE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    UIUtils.setViewVisibility(c1944507cm.d, 8);
                }
                if (Intrinsics.areEqual(c1944507cm.a, "more")) {
                    str2 = "more";
                } else {
                    str2 = "interact";
                }
                KtvLoggerHelper.LJJIJLIJ(C270760AcZ.LIZIZ(c1944507cm.c), C270760AcZ.LJ(c1944507cm.c), C270760AcZ.LIZ(c1944507cm.c), str2, c1944507cm.a);
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ == null || (room2 = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value3 = room2.getValue()) == null || (ownerUserIdString = value3.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value2 = room.getValue()) != null) {
                    roomId = value2.getRoomId();
                } else {
                    roomId = 0;
                }
                if (Intrinsics.areEqual(c1944507cm.a, "more")) {
                    str3 = "more_panel";
                } else {
                    str3 = "interaction_button";
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_music_icon_click", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", ownerUserIdString), TuplesKt.to("room_id", String.valueOf(roomId)), TuplesKt.to("live_type", KtvLoggerHelper.LJJIIZI()), TuplesKt.to("source", str3)), IRoom.class);
                C0C62 c0c62LJFF = C309360Bxj.LJFF();
                if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 10) {
                    ToastUtil.centerToast(R.string.__res_0x7f11638b);
                } else if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).requestConflictCheck(KtvConflictScene.SCENE_KSONG) && c1944507cm.c != null) {
                    Function1<String, Unit> function1 = c1944507cm.b;
                    if (function1 != null) {
                        function1.invoke(c1944507cm.a);
                    }
                    LivePluginSPIManager.LJFF.getClass();
                    C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IMiddlewareBroadcastService.class);
                    c2320471Fla.LJ(new C04QC<IMiddlewareBroadcastService>() { // from class: X.07cn
                        @Override // X.C04QC
                        public final void onSuccess(IMiddlewareBroadcastService iMiddlewareBroadcastService, String track) {
                            IMiddlewareBroadcastService service = iMiddlewareBroadcastService;
                            Intrinsics.checkNotNullParameter(service, "service");
                            Intrinsics.checkNotNullParameter(track, "track");
                            service.justReportRoomEvent(9, 0L, 14, "");
                        }
                    });
                    c2320471Fla.LIZ.LIZ();
                    c2320471Fla.LJI();
                    c2320471Fla.requireByUser("ToolbarKtvComponentBehavior");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1944507cm.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.an.access.ToolbarKtvComponentBehavior", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_anchor_access_ToolbarKtvComponentBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        final KtvComponentAnchorLogicWidget$interactAccessBehavior$1 ktvComponentAnchorLogicWidget$interactAccessBehavior$1 = new KtvComponentAnchorLogicWidget$interactAccessBehavior$1(this);
        final String str2 = "interact";
        this.k = new C078W(str2, ktvComponentAnchorLogicWidget$interactAccessBehavior$1) { // from class: X.07cm
            public final String a;
            public final Function1<String, Unit> b;
            public DataCenter c;
            public View d;

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // X.C078W
            public final void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1944507cm.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void qd(AbstractC1128204Mr command) {
                DataCenter dataCenter;
                Intrinsics.checkNotNullParameter(command, "command");
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
                if (command instanceof C07BP) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open bgm panel, ");
                    C07BP c07bp = (C07BP) command;
                    sb.append(c07bp.LIZ);
                    ALogger.d("ANCHOR_TASK", StringBuilderCache.release(sb));
                    Object obj = c07bp.LIZ;
                    if ((obj instanceof DataCenter) && (dataCenter = (DataCenter) obj) != null) {
                        this.c = dataCenter;
                        onClick(null);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str2, "function");
                this.a = str2;
                this.b = ktvComponentAnchorLogicWidget$interactAccessBehavior$1;
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                String ownerUserIdString;
                long roomId;
                String currentFunctionType;
                String str22;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value;
                InterfaceC1162204Zt<IRoom> room2;
                IRoom value2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                this.c = dataCenter;
                this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                if (C06BI.LIZ.getValue().booleanValue()) {
                    if (C0C07.LJJJJL.LIZ().booleanValue()) {
                        UIUtils.setViewVisibility(this.d, 0);
                    } else {
                        UIUtils.setViewVisibility(this.d, 8);
                    }
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ == null || (room2 = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value2 = room2.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value = room.getValue()) != null) {
                    roomId = value.getRoomId();
                } else {
                    roomId = 0;
                }
                String currentFunctionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
                if (currentFunctionType2 != null && currentFunctionType2.length() != 0) {
                    currentFunctionType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType();
                } else {
                    currentFunctionType = "live";
                }
                if (Intrinsics.areEqual(this.a, "more")) {
                    str22 = "more_panel";
                } else {
                    str22 = "interaction_button";
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_music_icon_show", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", ownerUserIdString), TuplesKt.to("room_id", String.valueOf(roomId)), TuplesKt.to("live_type", KtvLoggerHelper.LJJIIZI()), TuplesKt.to("function_type", currentFunctionType), TuplesKt.to("source", str22)), IRoom.class);
            }

            public static void LIZ(C1944507cm c1944507cm, View view) {
                String str22;
                String ownerUserIdString;
                long roomId;
                String str3;
                String simpleName;
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
                InterfaceC312270C5u value;
                C312290C5w c312290C5wLJJIII;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value2;
                InterfaceC1162204Zt<IRoom> room2;
                IRoom value3;
                c1944507cm.getClass();
                if (C06BI.LIZ.getValue().booleanValue()) {
                    PluginProperty<Boolean> pluginProperty = C0C07.LJJJJL;
                    Boolean bool = Boolean.FALSE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    UIUtils.setViewVisibility(c1944507cm.d, 8);
                }
                if (Intrinsics.areEqual(c1944507cm.a, "more")) {
                    str22 = "more";
                } else {
                    str22 = "interact";
                }
                KtvLoggerHelper.LJJIJLIJ(C270760AcZ.LIZIZ(c1944507cm.c), C270760AcZ.LJ(c1944507cm.c), C270760AcZ.LIZ(c1944507cm.c), str22, c1944507cm.a);
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ == null || (room2 = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value3 = room2.getValue()) == null || (ownerUserIdString = value3.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value2 = room.getValue()) != null) {
                    roomId = value2.getRoomId();
                } else {
                    roomId = 0;
                }
                if (Intrinsics.areEqual(c1944507cm.a, "more")) {
                    str3 = "more_panel";
                } else {
                    str3 = "interaction_button";
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_music_icon_click", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", ownerUserIdString), TuplesKt.to("room_id", String.valueOf(roomId)), TuplesKt.to("live_type", KtvLoggerHelper.LJJIIZI()), TuplesKt.to("source", str3)), IRoom.class);
                C0C62 c0c62LJFF = C309360Bxj.LJFF();
                if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 10) {
                    ToastUtil.centerToast(R.string.__res_0x7f11638b);
                } else if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).requestConflictCheck(KtvConflictScene.SCENE_KSONG) && c1944507cm.c != null) {
                    Function1<String, Unit> function1 = c1944507cm.b;
                    if (function1 != null) {
                        function1.invoke(c1944507cm.a);
                    }
                    LivePluginSPIManager.LJFF.getClass();
                    C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IMiddlewareBroadcastService.class);
                    c2320471Fla.LJ(new C04QC<IMiddlewareBroadcastService>() { // from class: X.07cn
                        @Override // X.C04QC
                        public final void onSuccess(IMiddlewareBroadcastService iMiddlewareBroadcastService, String track) {
                            IMiddlewareBroadcastService service = iMiddlewareBroadcastService;
                            Intrinsics.checkNotNullParameter(service, "service");
                            Intrinsics.checkNotNullParameter(track, "track");
                            service.justReportRoomEvent(9, 0L, 14, "");
                        }
                    });
                    c2320471Fla.LIZ.LIZ();
                    c2320471Fla.LJI();
                    c2320471Fla.requireByUser("ToolbarKtvComponentBehavior");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1944507cm.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.an.access.ToolbarKtvComponentBehavior", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_anchor_access_ToolbarKtvComponentBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.p = C844603Bp.a;
    }

    public final void Bh(boolean z) {
        Lazy lazy = KtvSettingHelper.LIZ;
        if (((Boolean) KtvSettingHelper.LJII.getValue()).booleanValue() && z) {
            C1673506aA.LIZJ().LIZJ(this.k, ToolbarButton.KTV);
            C1673506aA.LIZJ().LIZJ(this.i, ToolbarButton.BGM);
            return;
        }
        C1673506aA.LIZJ().LJFF(this.k, ToolbarButton.KTV);
        C1673506aA.LIZJ().LJFF(this.i, ToolbarButton.BGM);
    }

    public final void Eh(boolean z) {
        Disposable disposableLIZ = C0AYY.LIZ.LIZ(System.currentTimeMillis(), this.f.getRoomId(), z, AFLambdaS357S0000000_5.get$arr$(94), AFLambdaS357S0000000_5.get$arr$(95));
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.h);
        }
    }

    public final void Dh(String str) {
        KtvCoreController value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unloadComponentUIWidget, source=");
        sb.append(str);
        ALogger.i("KtvComponentAnchorLogicWidget", StringBuilderCache.release(sb));
        boolean zAreEqual = Intrinsics.areEqual(str, "open_video_chorus");
        this.e = zAreEqual;
        if (zAreEqual) {
            KtvContext.L1.getClass();
            InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1 = C0PWP.LJI().nl1();
            if (interfaceC1162704ZyNl1 != null && (value = interfaceC1162704ZyNl1.getValue()) != null) {
                value.LJIJJ();
                value.LJIIJJI();
                value.LJIIIZ();
            }
            InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl12 = C0PWP.LJI().nl1();
            if (interfaceC1162704ZyNl12 != null) {
                interfaceC1162704ZyNl12.setValue(null);
            }
        }
        KtvComponentUIWidget ktvComponentUIWidget = this.l;
        if (ktvComponentUIWidget != null) {
            this.d.LLILLIZIL(ktvComponentUIWidget);
            zh(false);
        }
        this.l = null;
    }

    public final void uh(String str) {
        String str2;
        String str3;
        InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1;
        if (th()) {
            RxBus.LIZJ().LIZ(new C0PK2(PanelType.ORDER_SONG_PANEL.getValue(), 14));
            return;
        }
        if (Intrinsics.areEqual(str, "more")) {
            str2 = "more";
        } else {
            str2 = "interact";
        }
        if (Intrinsics.areEqual(str, "more")) {
            str3 = "more_panel";
        } else {
            str3 = "interaction_button";
        }
        C650330PWa c650330PWa = this.g;
        if (c650330PWa != null && (interfaceC1162704ZyCl1 = c650330PWa.cl1()) != null) {
            interfaceC1162704ZyCl1.setValue(new C269780Aaz(1, null, str3, null, Boolean.TRUE, str2, null, null, 202));
        }
    }

    public final void zh(boolean z) {
        C066R c066r;
        InterfaceC1702406ep<C063G> interfaceC1702406epCl1;
        C063G value;
        C04YF c04yf = MiddlewareRoomContext.y8;
        DataCenter dataCenter = this.dataCenter;
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        InterfaceC15853062m interfaceC15853062m = null;
        if (middlewareRoomContextLIZ != null && (interfaceC1702406epCl1 = middlewareRoomContextLIZ.cl1()) != null && (value = interfaceC1702406epCl1.getValue()) != null) {
            interfaceC15853062m = (InterfaceC15853062m) value.L41(InterfaceC15853062m.class);
        }
        if (z) {
            c066r = C066Q.LIZ;
        } else {
            c066r = C066S.LIZ;
        }
        if (interfaceC15853062m != null) {
            interfaceC15853062m.LIZ(new AnchorInteractionData("", 6L, 20L, ""), c066r);
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [T, android.app.Dialog, com.bytedance.android.livesdk.widget.LiveDialog] */
    public final void Kg(C269780Aaz c269780Aaz) {
        boolean z;
        String str;
        KtvComponentUIWidget ktvComponentUIWidget;
        String str2;
        KtvComponentUIWidget ktvComponentUIWidget2;
        final long j;
        final boolean zBooleanValue;
        int value;
        C650330PWa c650330PWa;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        InterfaceC267380ATd adventureService;
        C650330PWa c650330PWa2;
        InterfaceC1162704Zy<String> interfaceC1162704ZyAl1;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl12;
        Integer value2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl13;
        Integer value3;
        Integer num;
        C650330PWa c650330PWa3 = this.g;
        if (c650330PWa3 != null && (interfaceC1162704ZyDl13 = c650330PWa3.dl1()) != null && (value3 = interfaceC1162704ZyDl13.getValue()) != null && value3.intValue() == 2 && (num = c269780Aaz.LIZ) != null && num.intValue() == 1) {
            return;
        }
        Integer num2 = c269780Aaz.LIZ;
        Boolean bool = c269780Aaz.LIZIZ;
        Boolean bool2 = c269780Aaz.LJ;
        C650330PWa c650330PWa4 = this.g;
        if (c650330PWa4 != null && (interfaceC1162704ZyDl12 = c650330PWa4.dl1()) != null && (value2 = interfaceC1162704ZyDl12.getValue()) != null && value2.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        final MusicPanel musicPanel = c269780Aaz.LIZLLL;
        Integer num3 = c269780Aaz.LJI;
        String str3 = c269780Aaz.LIZJ;
        if (num2 != null && num2.intValue() == 1) {
            C650330PWa c650330PWa5 = this.g;
            if (c650330PWa5 != null && (interfaceC1162704ZyGl1 = c650330PWa5.gl1()) != null) {
                interfaceC1162704ZyGl1.setValue(num3);
            }
            if (!TextUtils.isEmpty(str3) && (c650330PWa2 = this.g) != null && (interfaceC1162704ZyAl1 = c650330PWa2.al1()) != null) {
                interfaceC1162704ZyAl1.setValue(str3);
            }
        }
        if (num2 != null) {
            if (num2.intValue() == 1) {
                ArrayList<Integer> arrayList = C269830Ab4.LIZ;
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZJ()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119df6);
                    return;
                }
                if (!z) {
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            j = 1;
                        } else {
                            j = 2;
                        }
                    } else {
                        j = 0;
                    }
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    final String str4 = c269780Aaz.LIZJ;
                    final String str5 = c269780Aaz.LJFF;
                    final Boolean bool3 = c269780Aaz.LJII;
                    if (!this.o) {
                        if (((Boolean) C668970Q5s.o.getValue(null, C668970Q5s.LIZ[247])).booleanValue() && (c650330PWa = this.g) != null && (interfaceC1162704ZyDl1 = c650330PWa.dl1()) != null) {
                            interfaceC1162704ZyDl1.setValue(2);
                        }
                        this.o = true;
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (!LiveComponentStrategySwitch.enableAnchorStrategy()) {
                            LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 2);
                            builder.LIZ.LJIIJ = false;
                            ?? LIZ = builder.LIZ();
                            objectRef.element = LIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LIZ);
                        }
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        CompositeDisposable compositeDisposable = this.h;
                        KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
                        long roomId = this.f.getRoomId();
                        if (num3 != null) {
                            value = num3.intValue();
                        } else {
                            value = OpenSource.NORMAL.getValue();
                        }
                        Observable<C12M5<OpenKtvComponentResponse>> observableOpenKtvComponent = ktvComponentApi.openKtvComponent(roomId, j, value, C0C07.LJLIIIL.LIZ().getChallengeStatus());
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        final long j2 = j;
                        final boolean z2 = zBooleanValue;
                        compositeDisposable.add(observableOpenKtvComponent.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new Function1<C12M5<OpenKtvComponentResponse>, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$openKtvComponent$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C12M5<OpenKtvComponentResponse> c12m5) throws JSONException {
                                boolean zBooleanValue2;
                                LiveDialog liveDialog;
                                C12M5<OpenKtvComponentResponse> c12m52 = c12m5;
                                if (!LiveComponentStrategySwitch.enableAnchorStrategy() && (liveDialog = objectRef.element) != null) {
                                    liveDialog.dismiss();
                                }
                                this.j = true;
                                C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiOpenKtvComponent, System.currentTimeMillis() - jCurrentTimeMillis, c12m52.logId, new JSONObject());
                                String logId = c12m52.logId;
                                Boolean audienceSingEnable = c12m52.LIZJ.getAudienceSingEnable();
                                if (audienceSingEnable != null) {
                                    zBooleanValue2 = audienceSingEnable.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                String str6 = str4;
                                boolean z3 = zBooleanValue;
                                Boolean multiChorusEnable = c12m52.LIZJ.getMultiChorusEnable();
                                Boolean autoOpenChallenge = c12m52.LIZJ.getAutoOpenChallenge();
                                Intrinsics.checkNotNullParameter(logId, "logId");
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("audienceSingEnable", zBooleanValue2);
                                jSONObject.put("logId", logId);
                                jSONObject.put("showMainDialog", z3);
                                if (str6 != null) {
                                    jSONObject.put("source", str6);
                                }
                                if (multiChorusEnable != null) {
                                    jSONObject.put("chorusEnable", multiChorusEnable.booleanValue());
                                }
                                if (autoOpenChallenge != null) {
                                    jSONObject.put("challengeEnable", autoOpenChallenge.booleanValue());
                                }
                                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.KtvFeatureSwitch, "ktvComponentOpen", 0, null, jSONObject, 88);
                                C650330PWa.n.getClass();
                                MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
                                if (mutableLiveDataLIZIZ != null) {
                                    C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(c12m52, (C12M5<KtvComponentSetting>) 159));
                                }
                                this.vh(str4, c12m52.LIZJ.getAudienceSingEnable(), zBooleanValue, str5, musicPanel, bool3);
                                this.o = false;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("openKtvComponent success， success=");
                                sb.append(str4);
                                sb.append(", audienceSingEnable=");
                                sb.append(j);
                                sb.append(", showMainDialog=");
                                sb.append(zBooleanValue);
                                sb.append(", mainDialogEnterFrom=");
                                sb.append(str5);
                                sb.append(", logId=");
                                sb.append(c12m52.logId);
                                ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
                                return Unit.INSTANCE;
                            }
                        }, 35), new AConsumerS93S0100000_5((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$openKtvComponent$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                                LiveDialog liveDialog;
                                InterfaceC1162204Zt<Integer> interfaceC1162204ZtLl1;
                                InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl14;
                                Throwable throwable = th;
                                KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget = this.this$0;
                                ktvComponentAnchorLogicWidget.j = false;
                                C650330PWa c650330PWa6 = ktvComponentAnchorLogicWidget.g;
                                if (c650330PWa6 != null && (interfaceC1162704ZyDl14 = c650330PWa6.dl1()) != null) {
                                    interfaceC1162704ZyDl14.setValue(0);
                                }
                                KtvContext.L1.getClass();
                                KtvContext ktvContextLJI = C0PWP.LJI();
                                if (ktvContextLJI != null && (interfaceC1162204ZtLl1 = ktvContextLJI.ll1()) != null) {
                                    interfaceC1162204ZtLl1.setValue(0);
                                }
                                if (!LiveComponentStrategySwitch.enableAnchorStrategy() && (liveDialog = objectRef.element) != null) {
                                    liveDialog.dismiss();
                                }
                                C0PRG.LIZIZ.LJI(LinkMonitorData.ApiOpenKtvComponent, System.currentTimeMillis() - jCurrentTimeMillis, throwable, new JSONObject());
                                Intrinsics.checkNotNull(throwable);
                                long j3 = j2;
                                String str6 = str4;
                                boolean z3 = z2;
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("audienceSingEnable", j3);
                                jSONObject.put("showMainDialog", z3);
                                if (str6 != null) {
                                    jSONObject.put("source", str6);
                                }
                                Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
                                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.KtvFeatureSwitch, "ktvComponentOpen", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
                                ExceptionUtils.handleException(this.this$0.context, throwable);
                                this.this$0.o = false;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("openKtvComponent failure， source=");
                                sb.append(str4);
                                sb.append(", audienceSingEnable=");
                                sb.append(j2);
                                sb.append(", showMainDialog=");
                                sb.append(z2);
                                sb.append(", mainDialogEnterFrom=");
                                sb.append(str5);
                                sb.append(", logId=");
                                sb.append(C269830Ab4.LIZJ(throwable));
                                ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
                                return Unit.INSTANCE;
                            }
                        }, 35)));
                        return;
                    }
                    return;
                }
                if (bool != null) {
                    Eh(bool.booleanValue());
                }
                if (bool2 != null && bool2.booleanValue() && (str2 = c269780Aaz.LJFF) != null && (ktvComponentUIWidget2 = this.l) != null) {
                    int i = KtvComponentUIWidget.H1;
                    ktvComponentUIWidget2.Wh(null, str2, null);
                }
                if (musicPanel != null) {
                    xh(musicPanel);
                    return;
                }
                return;
            }
            if (num2.intValue() == 0 && z) {
                Jg(c269780Aaz.LIZJ, true);
                return;
            }
            return;
        }
        if (z) {
            if (bool != null) {
                Eh(bool.booleanValue());
            }
            if (bool2 != null && bool2.booleanValue() && (str = c269780Aaz.LJFF) != null && (ktvComponentUIWidget = this.l) != null) {
                int i2 = KtvComponentUIWidget.H1;
                ktvComponentUIWidget.Wh(null, str, null);
            }
            if (musicPanel != null) {
                xh(musicPanel);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0112  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r14) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [T, android.app.Dialog, com.bytedance.android.livesdk.widget.LiveDialog] */
    public final void Jg(final String str, boolean z) {
        final boolean z2;
        CloseSource closeSource;
        C0C62 c0c62LJI;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (z) {
            LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 2);
            builder.LIZ.LJIIJ = false;
            ?? LIZ = builder.LIZ();
            objectRef.element = LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LIZ);
        }
        if (((Boolean) C668970Q5s.f1995m.getValue(null, C668970Q5s.LIZ[245])).booleanValue() && (c0c62LJI = C309360Bxj.LJI(this)) != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 9) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (Intrinsics.areEqual(str, "function_switch") && C668970Q5s.LJIIJ() && !this.j) {
            ALogger.i("KtvComponentAnchorLogicWidget", "close return");
            return;
        }
        if (z2) {
            Ah();
        }
        this.j = false;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = this.h;
        KtvComponentApi ktvComponentApi = (KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class);
        long roomId = this.f.getRoomId();
        if (Intrinsics.areEqual(str, "click")) {
            closeSource = CloseSource.MANUAL;
        } else {
            closeSource = CloseSource.NOT_MANUAL;
        }
        Observable<C12M5<Object>> observableCloseKtvComponent = ktvComponentApi.closeKtvComponent(roomId, closeSource.getValue());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableCloseKtvComponent.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new Function1<C12M5<Object>, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$closeKtvComponent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<Object> c12m5) throws JSONException {
                Boolean value2;
                String str2;
                String value3;
                InterfaceC1162704Zy<String> interfaceC1162704ZyAl1;
                InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
                InterfaceC269540Aab interfaceC269540AabLIZJ;
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
                C310440BzT value4;
                InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
                C12M5<Object> c12m52 = c12m5;
                KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget = this.this$0;
                ktvComponentAnchorLogicWidget.j = false;
                C650330PWa c650330PWa = ktvComponentAnchorLogicWidget.g;
                if (c650330PWa != null && (interfaceC1162704ZyJl1 = c650330PWa.jl1()) != null) {
                    value2 = interfaceC1162704ZyJl1.getValue();
                } else {
                    value2 = null;
                }
                C0C62 c0c62LJI2 = C309360Bxj.LJI(this.this$0);
                if (c0c62LJI2 != null && (interfaceC1702406epLJIJ = c0c62LJI2.LJIJ()) != null && (value4 = interfaceC1702406epLJIJ.getValue()) != null) {
                    value4.cl1(21);
                }
                C0PRG.LIZIZ.LJIIJ(LinkMonitorData.APICloseKtvComponent, System.currentTimeMillis() - jCurrentTimeMillis, c12m52.logId, new JSONObject());
                String logId = c12m52.logId;
                String str3 = str;
                Intrinsics.checkNotNullParameter(logId, "logId");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("logId", logId);
                if (str3 != null) {
                    jSONObject.put("source", str3);
                }
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.KtvFeatureSwitch, "ktvComponentClose", 0, null, jSONObject, 88);
                LiveDialog liveDialog = objectRef.element;
                if (liveDialog != null) {
                    liveDialog.dismiss();
                }
                if (!z2) {
                    this.this$0.Ah();
                }
                this.this$0.getClass();
                C307620Buv.f.getClass();
                if (C269530Aaa.LIZLLL() && ((Boolean) C0Q6W.Q0.getValue(null, C0Q6W.LIZ[326])).booleanValue() && (interfaceC269540AabLIZJ = C269530Aaa.LIZJ()) != null) {
                    interfaceC269540AabLIZJ.m5(1, ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId());
                }
                if (Intrinsics.areEqual(value2, Boolean.TRUE)) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget2 = this.this$0;
                long j = (jCurrentTimeMillis2 - ktvComponentAnchorLogicWidget2.n) / 1000;
                String str4 = str;
                C650330PWa c650330PWa2 = ktvComponentAnchorLogicWidget2.g;
                if (c650330PWa2 == null || (value3 = c650330PWa2.il1()) == null) {
                    C650330PWa c650330PWa3 = this.this$0.g;
                    if (c650330PWa3 != null && (interfaceC1162704ZyAl1 = c650330PWa3.al1()) != null) {
                        value3 = interfaceC1162704ZyAl1.getValue();
                    } else {
                        value3 = null;
                    }
                }
                C271180AdF.LIZJ(j, str4, str2, null, null, C269830Ab4.LJI(value3));
                C650330PWa c650330PWa4 = this.this$0.g;
                if (c650330PWa4 != null && (interfaceC1162704ZyGl1 = c650330PWa4.gl1()) != null) {
                    interfaceC1162704ZyGl1.setValue(null);
                }
                C650330PWa.n.getClass();
                MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
                if (mutableLiveDataLIZIZ != null) {
                    C307640Bux.LIZIZ(mutableLiveDataLIZIZ, AFLambdaS357S0000000_5.get$arr$(87));
                }
                return Unit.INSTANCE;
            }
        }, 35), new AConsumerS93S0100000_5((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$closeKtvComponent$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable throwable = th;
                this.this$0.j = true;
                C0PRG.LIZIZ.LJI(LinkMonitorData.APICloseKtvComponent, System.currentTimeMillis() - jCurrentTimeMillis, throwable, new JSONObject());
                Intrinsics.checkNotNull(throwable);
                String str2 = str;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                JSONObject jSONObject = new JSONObject();
                if (str2 != null) {
                    jSONObject.put("source", str2);
                }
                Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.KtvFeatureSwitch, "ktvComponentClose", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
                LiveDialog liveDialog = objectRef.element;
                if (liveDialog != null) {
                    liveDialog.dismiss();
                }
                ExceptionUtils.handleException(this.this$0.context, throwable);
                return Unit.INSTANCE;
            }
        }, 35)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vh(final String str, final Boolean bool, final boolean z, final String str2, final MusicPanel musicPanel, Boolean bool2) {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        MutableLiveData mutableLiveDataLIZIZ;
        C269730Aau c269730Aau;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLl1;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl12;
        this.n = System.currentTimeMillis();
        KtvContext.L1.getClass();
        C0PWP.LIZ(1);
        C650330PWa c650330PWa = this.g;
        if (c650330PWa != null && (interfaceC1162704ZyDl12 = c650330PWa.dl1()) != null) {
            interfaceC1162704ZyDl12.setValue(1);
        }
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtLl1 = ktvContextLJI.ll1()) != null) {
            interfaceC1162204ZtLl1.setValue(1);
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1702406epLJIJ = c0c62LJI.LJIJ()) != null && (value2 = interfaceC1702406epLJIJ.getValue()) != null) {
            value2.Zk1(21);
        }
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool2, bool3)) {
            Lg();
            ALogger.i("KtvComponentAnchorLogicWidget", "openComponentSuccess, scheme to openVideoChorus");
            return;
        }
        if (th()) {
            ALogger.i("KtvComponentAnchorLogicWidget", "openComponentSuccess, isOpenVideoChorus = true return");
            return;
        }
        KtvComponentUIWidget ktvComponentUIWidget = new KtvComponentUIWidget(new ALambdaS889S0100000_5(this, 158), str, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget$openComponentSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                String str3;
                if (z) {
                    KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget = this;
                    String str4 = str2;
                    if (str4 != null) {
                        KtvComponentUIWidget ktvComponentUIWidget2 = ktvComponentAnchorLogicWidget.l;
                        if (ktvComponentUIWidget2 != null) {
                            int i = KtvComponentUIWidget.H1;
                            ktvComponentUIWidget2.Wh(null, str4, null);
                        }
                    } else {
                        ktvComponentAnchorLogicWidget.getClass();
                    }
                }
                this.getClass();
                PluginProperty<Boolean> pluginProperty = C0C07.LJJJI;
                if (!pluginProperty.LIZ().booleanValue()) {
                    Boolean bool4 = bool;
                    Boolean bool5 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool4, bool5)) {
                        KtvComponentUIWidget ktvComponentUIWidget3 = this.l;
                        if (ktvComponentUIWidget3 != null) {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dc8);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            ktvComponentUIWidget3.V.LIZJ(3L, strLJJIII);
                        }
                        C289910BHu.LJ(pluginProperty, bool5);
                    }
                }
                MusicPanel musicPanel2 = musicPanel;
                if (musicPanel2 != null) {
                    this.xh(musicPanel2);
                }
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    str3 = "on";
                } else {
                    str3 = "off";
                }
                C271180AdF.LJFF(str, str3, null, null);
                C0PRG.LIZIZ.getClass();
                JSONObject jSONObjectPut = new JSONObject().put("play_mode", "ktv_component_merge_mode");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                C0PRG.LJJIIZI(LinkMonitorData.BusinessOpenPlayMode, jSONObjectPut);
                return Unit.INSTANCE;
            }
        });
        this.l = ktvComponentUIWidget;
        zh(true);
        this.d.LIZ(AbsKtvControlWidget.WidgetType.KTV_COMPONENT_V2_UI_WIDGET, ktvComponentUIWidget);
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null) {
            c0pscLIZIZ.ZY();
        }
        PluginProperty<Boolean> pluginProperty = C0C07.LLJLILLLLZIIL;
        if (!pluginProperty.LIZ().booleanValue() && !this.f.isLiveTypeAudio() && C282380AvJ.LIZ() == 0 && C270760AcZ.LJIIIIZZ() && KtvCommonSettingHelper.LIZIZ()) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.intValue() == 1 && (mutableLiveDataLIZIZ = C268680AYd.LIZIZ()) != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && !c269730Aau.LJ) {
                C289910BHu.LJ(pluginProperty, bool3);
                C648970PQu.LIZIZ("video_chorus");
            }
        }
    }
}
