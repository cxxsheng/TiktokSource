package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui;

import X.AbstractC1443570nYm;
import X.C0C62;
import X.C0C7H;
import X.C0C8G;
import X.C0CCE;
import X.C0CLA;
import X.C0PQQ;
import X.C0PQY;
import X.C0PR0;
import X.C0PR1;
import X.C0PR2;
import X.C0PR6;
import X.C0PRG;
import X.C0PS0;
import X.C0PSC;
import X.C0PSE;
import X.C0PSP;
import X.C0PSQ;
import X.C0PSR;
import X.C0PT0;
import X.C0PTJ;
import X.C0PV8;
import X.C0PV9;
import X.C0PVC;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWA;
import X.C0PWB;
import X.C0PWD;
import X.C0PWP;
import X.C0PWV;
import X.C0PWW;
import X.C0PWX;
import X.C0PWZ;
import X.C0PXP;
import X.C0PY2;
import X.C0PYA;
import X.C0PYB;
import X.C0PYI;
import X.C0PYJ;
import X.C0PYK;
import X.C0PYO;
import X.C0PYR;
import X.C0PYW;
import X.C0PZ2;
import X.C0Q6W;
import X.C0QBB;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C268680AYd;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269750Aaw;
import X.C269760Aax;
import X.C269790Ab0;
import X.C269830Ab4;
import X.C269880Ab9;
import X.C269950AbG;
import X.C270280Abn;
import X.C270390Aby;
import X.C270760AcZ;
import X.C270770Aca;
import X.C270790Acc;
import X.C270860Acj;
import X.C271010Acy;
import X.C271360AdX;
import X.C282380AvJ;
import X.C291160BMp;
import X.C291170BMq;
import X.C296220BcX;
import X.C302910BnK;
import X.C307620Buv;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C310010Bym;
import X.C315160CGx;
import X.C648180PNt;
import X.C648360POl;
import X.C649390PSk;
import X.C649690PTo;
import X.C649740PTt;
import X.C650030PUw;
import X.C650040PUx;
import X.C650070PVa;
import X.C650170PVk;
import X.C650180PVl;
import X.C650240PVr;
import X.C650320PVz;
import X.C650330PWa;
import X.C650340PWb;
import X.C650350PWc;
import X.C650370PWe;
import X.C650400PWh;
import X.C651070PYw;
import X.C651350PZy;
import X.C652110PbC;
import X.C652160PbH;
import X.C652170PbI;
import X.C652780PcH;
import X.C652880PcR;
import X.C653970PeC;
import X.C654710PfO;
import X.C656340Pi1;
import X.C661500PqL;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1698806eF;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC271200AdH;
import X.InterfaceC271390Ada;
import X.InterfaceC312270C5u;
import X.InterfaceC313400CAd;
import X.InterfaceC639450Ovs;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC650200PVn;
import X.InterfaceC650470PWo;
import X.InterfaceC650530PWu;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC659110PmU;
import X.InterfaceC661600PqV;
import X.InterfaceC918970Zue;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS102S0100000_15;
import Y.ADListenerS425S0200000_6;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.midi.KSongToneLinesView;
import com.bytedance.android.live.ktv.common.midi.KtvComponentProgressView;
import com.bytedance.android.live.ktv.common.midi.KtvHitAnimationView;
import com.bytedance.android.live.ktv.common.midi.KtvMidiView;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongHandler;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.manager.KtvComponentFirstLevelTabManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvListenerLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvSingAndListenerLyricViewV2;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.LyricComponentListenerPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.KtvListenerLyricTimer;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvSingerViewModel;
import com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.topcontrol.KtvComponentControlTopBarWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.topcontrol.TopChallengeFunctionItem;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.anchor.AnchorKtvComponentStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.audience.AudienceKtvComponentStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.behavior.KtvRoomViewWrapper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvComponentChallengeProgressView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentCountDownView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentEmptyView;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.component.lyric.LyricComponentImplManager;
import com.bytedance.component.lyric.ViewPainter;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvComponentUIWidget extends C0PR2 implements InterfaceC650470PWo, C0PXP, Observer<KVData> {
    public static final TokenCert C1 = TokenCert.Companion.with("bpea-ktvroomcardwidget_get_network_type");
    public static final /* synthetic */ int H1 = 0;
    public final C270390Aby A;
    public C0PY2 B;
    public long C;
    public long D;
    public final int E;
    public final int F;
    public final int G;
    public final boolean H;
    public final AObjectS153S0100000_15 H0;
    public AbsKSongScoreFinishFragment I;

    /* renamed from: J, reason: collision with root package name */
    public int f6718J;
    public boolean K;
    public final boolean L;
    public final C0PWX L0;
    public C0PWV M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public KtvComponentMidiViewModel f6719O;
    public final C650340PWb P;
    public final C648180PNt P0;
    public final C0PSR Q;
    public boolean R;
    public final KtvContext S;
    public C0PYR T;
    public final C650350PWc U;
    public final KtvComponentMusicReportInfoManager V;
    public final LiveNetworkBroadcastReceiver V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public final int f6720X;

    /* renamed from: Y, reason: collision with root package name */
    public final C650320PVz f6721Y;
    public final Lazy Z;
    public final C650030PUw b1;
    public final Function0<Unit> d;
    public final Function1<Long, Unit> e;
    public boolean f;
    public boolean g;
    public final KtvComponentUIWidget$mKtvCoreListener$1 g1;
    public boolean h;
    public boolean i;
    public Pair<? extends C0PS0, ? extends Disposable> j;
    public Pair<? extends C1627510sLS, ? extends Disposable> k;
    public Pair<? extends C1627510sLS, ? extends Disposable> l;

    /* renamed from: m, reason: collision with root package name */
    public KSongOrderSongDialog f6722m;
    public InterfaceC649360PSh n;
    public InterfaceC649820PUb o;
    public KtvComponentControlTopBarWidget p;
    public boolean p1;
    public LyricComponentListenerPresenter q;
    public final Lazy r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C0PWW f6723t;
    public C0PWZ u;
    public C0PYJ u1;
    public C0PYI v;
    public boolean v1;
    public KtvListenerLyricPresenter w;
    public final CompositeDisposable x;
    public int x1;
    public Pair<C650040PUx, ? extends Disposable> y;
    public final Lazy y1;
    public final C0PR6 z;

    @Override // X.InterfaceC650470PWo
    public final void fa(C0PYK lyricsChangeEvent) {
        Intrinsics.checkNotNullParameter(lyricsChangeEvent, "lyricsChangeEvent");
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    @Override // X.C0PR2, X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0PS0 first;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectFj;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe3;
        Disposable disposableLl1;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged2;
        Disposable disposableSubscribe4;
        BaseCoreViewModel baseCoreViewModel;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        C271010Acy value2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value3;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value4;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe5;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
        Observable<Integer> observableOnValueChanged3;
        Disposable disposableSubscribe6;
        Object obj;
        InterfaceC1162704Zy interfaceC1162704Zy2;
        Observable observableOnValueChanged4;
        Disposable disposableSubscribe7;
        InterfaceC1616790s4A<C269750Aaw> interfaceC1616790s4AMl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe8;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        Observable<AbstractC1443570nYm<KtvCoreController>> observableOnValueChanged5;
        Disposable disposableSubscribe9;
        MutableLiveData<List<C653970PeC>> mutableLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value5;
        MutableLiveData<Boolean> mutableLiveData2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value6;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<C0PV8> mutableLiveData4;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1162704Zy<Pair<Integer, String>> interfaceC1162704ZyLJJII;
        Pair<Integer, String> value7;
        InterfaceC1162704Zy<Pair<Integer, String>> interfaceC1162704ZyLJJII2;
        Observable<AbstractC1443570nYm<Pair<Integer, String>>> observableOnValueChanged6;
        InterfaceC918970Zue interfaceC918970Zue;
        Disposable disposableLIZ;
        InterfaceC1162704Zy interfaceC1162704Zy3;
        Observable observableOnValueChanged7;
        Disposable disposableSubscribe10;
        InterfaceC649360PSh interfaceC649360PSh;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC1162304Zu interfaceC1162304ZuEl1;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData6;
        KtvMidiView ktvMidiView;
        KtvComponentMidiView ktvComponentMidiView;
        InterfaceC1162704Zy<Float> interfaceC1162704ZyZk1;
        C0PSC c0pscLIZIZ;
        Disposable disposableKl1;
        View view;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl13;
        RoomContext roomContextMa;
        super.onCreate();
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LJIIIZ();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
        if ((interfaceC1591810rPsLJIIJJI == null || ((roomContextMa = interfaceC1591810rPsLJIIJJI.Ma()) != null && roomContextMa.isCleared())) && ((Boolean) C668970Q5s.LL.getValue(null, C668970Q5s.LIZ[98])).booleanValue()) {
            ALogger.w("KtvComponentUIWidget", "roomcontext is null");
            return;
        }
        Fh();
        Pair<? extends C0PS0, ? extends Disposable> pair = this.j;
        if (pair == null || pair.getFirst() == null) {
            Pair<? extends C0PS0, ? extends Disposable> pairLIZ = C183P.LIZ(KtvComponentUIWidget$initKtvComponentOrderedSongDataContextIfNeed$1.INSTANCE);
            this.j = pairLIZ;
            if (pairLIZ != null && (first = pairLIZ.getFirst()) != null) {
                C183Q.LIZ(C648360POl.class, first);
            }
        }
        C654710PfO.LIZ.getClass();
        this.f6723t = (C0PWW) C654710PfO.LIZ(this, null).get(C0PWW.class);
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl13 = c650330PWaLIZ.el1()) != null) {
            interfaceC1162704ZyEl13.setValue(this.f6723t);
        }
        this.y = C183P.LIZ(AnonymousClass1.INSTANCE);
        C0PWP c0pwp = KtvContext.L1;
        c0pwp.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtHl12 = ktvContextLJI.Hl1()) != null) {
            interfaceC1162204ZtHl12.setValue(Boolean.TRUE);
        }
        Dh();
        Eh(this.z.LJIIIIZZ(C270760AcZ.LJIIIIZZ()));
        C0C7H.LJIIJ().LJI((InterfaceC1698806eF) this.Z.getValue());
        if (((Boolean) C668970Q5s.LLD.getValue(null, C668970Q5s.LIZ[99])).booleanValue() && !C270760AcZ.LJIIIIZZ()) {
            Lazy lazy = KtvSettingHelper.LIZ;
            C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
            if (c0c8g != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
                interfaceC313400CAdMw.LJIJJ(new C0CLA() { // from class: X.0PPI
                    @Override // X.C0CA4
                    public final /* synthetic */ void A2() {
                    }

                    @Override // X.C0CLA
                    public final void A3(ILinkerMessageBridge msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.C0CLA
                    public final /* synthetic */ void B() {
                    }

                    @Override // X.InterfaceC316060CKj
                    public final void C2(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.InterfaceC313320C9v
                    public final void Fb(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.C0CLA
                    public final void K9(ILinkMicMessage msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC316280CLf
                    public final void L2(Client client, int i, long j, Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C0CLA
                    public final /* synthetic */ void LJJJJ() {
                    }

                    @Override // X.InterfaceC316050CKi
                    public final void LLFII(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.C0CLA
                    public final void LLIIII(ILinkMicMessageBridge msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC299950BiY
                    public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                        C299920BiV.LIZ(operateType, baseCheckException);
                    }

                    @Override // X.InterfaceC299950BiY
                    public final void LLLLLLLLL(long j, OperateType operationType) {
                        Intrinsics.checkNotNullParameter(operationType, "operationType");
                    }

                    @Override // X.C0CLA
                    public final /* synthetic */ void LLLLLLLZIL() {
                    }

                    @Override // X.C0CLA
                    public final void LLLZIL(ILinkMicMessageBridge msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.C0CLA
                    public final void LLZLL(C0CLR error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                    }

                    @Override // X.InterfaceC316050CKi
                    public final void LLZZ(long j, C12M5 response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                    }

                    @Override // X.InterfaceC316350CLm
                    public final void T8(int i, int i2, Exception exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                    }

                    @Override // X.C0CLA
                    public final void W2(ILinkMicMessageBridge msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.C0CA3
                    public final /* synthetic */ void W4() {
                    }

                    @Override // X.InterfaceC313320C9v
                    public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                        Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                        return null;
                    }

                    @Override // X.InterfaceC316070CKk
                    public final void Z1(long j, C12M5 response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                    }

                    @Override // X.InterfaceC316070CKk
                    public final void Z6(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.InterfaceC316080CKl
                    public final void ab(long j, C12M5 response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                    }

                    @Override // X.InterfaceC316060CKj
                    public final void e5(long j, C12M5 response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                    }

                    @Override // X.InterfaceC316260CLd
                    public final /* synthetic */ void g1(Client client, String str) {
                        C0C93.LIZIZ(client, str);
                    }

                    @Override // X.InterfaceC316350CLm
                    public final /* synthetic */ void ha(int i, int i2, int i3) {
                    }

                    @Override // X.InterfaceC316040CKh
                    public final void ja(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.InterfaceC316260CLd
                    public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                        C0C93.LIZ(interfaceC316240CLb, str);
                    }

                    @Override // X.InterfaceC316040CKh
                    public final void n7(long j, C12M5 response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                    }

                    @Override // X.InterfaceC316260CLd
                    public final /* synthetic */ void o0() {
                    }

                    @Override // X.InterfaceC316080CKl
                    public final void oe(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.InterfaceC316290CLg
                    public final void p3(long j, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.InterfaceC316260CLd
                    public final /* synthetic */ void q0() {
                    }

                    @Override // X.InterfaceC316290CLg
                    public final void q1(long j, Client client) {
                        Intrinsics.checkNotNullParameter(client, "client");
                    }

                    @Override // X.C0CLA
                    public final /* synthetic */ void q9() {
                    }

                    @Override // X.C0CLA
                    public final void u(ILinkMicMessageBridge msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC316280CLf
                    public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
                    }

                    @Override // X.InterfaceC313320C9v
                    public final void cb(long j, InterfaceC316240CLb client) {
                        C0CDJ c0cdj;
                        Intrinsics.checkNotNullParameter(client, "client");
                        if (KSongTuningPanelHelperKt.LIZLLL() == null) {
                            InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ = this.a.z.LJIIIIZZ(C270760AcZ.LJIIIIZZ());
                            if (interfaceC639450OvsLJIIIIZZ == null) {
                                interfaceC639450OvsLJIIIIZZ = null;
                                if ((client instanceof C0CDJ) && (c0cdj = (C0CDJ) client) != null) {
                                    interfaceC639450OvsLJIIIIZZ = c0cdj.getLiveStream();
                                }
                            }
                            this.a.Eh(interfaceC639450OvsLJIIIIZZ);
                        }
                    }
                }, false);
            }
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStart("ktv", null);
        }
        DataCenter dataCenter = this.dataCenter;
        Object obj2 = dataCenter != null ? (IKtvComponentFeedView) dataCenter.get("live_ktv_comp_feed_view", (String) null) : null;
        if ((obj2 instanceof View) && (view = (View) obj2) != null) {
            view.setAlpha(0.0f);
        }
        View view2 = this.contentView;
        if (!(view2 instanceof ViewGroup)) {
            view2 = null;
        }
        if (C269830Ab4.LJ() && view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        this.U.LIZ = (ViewGroup) findViewById(R.id.n0w);
        this.U.LIZIZ = (KtvSingAndListenerLyricViewV2) findViewById(R.id.n2a);
        this.U.LIZJ = (ViewPainter) findViewById(R.id._4ps_res_0x7f0ac723);
        KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2 = this.U.LIZIZ;
        if (ktvSingAndListenerLyricViewV2 != null) {
            C650340PWb listener = this.P;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!((ArrayList) ktvSingAndListenerLyricViewV2.L).contains(listener)) {
                ((ArrayList) ktvSingAndListenerLyricViewV2.L).add(listener);
            }
        }
        this.U.LJIILJJIL = (KtvComponentCountDownView) findViewById(R.id.n1__res_0x7f0a5de9);
        this.U.LJIILL = (KtvComponentCountDownView) findViewById(R.id.n1__res_0x7f0a5dea);
        if (this.s) {
            this.B = C0PWP.LJI().f;
            int i = C648360POl.g;
            C648360POl c648360POlLIZ = C269790Ab0.LIZ();
            if (c648360POlLIZ != null && (disposableKl1 = c648360POlLIZ.kl1(null, true, new AConsumerS102S0100000_15(this, 250))) != null) {
                RxUtilKt.LIZIZ(disposableKl1, this.x);
            }
            C0PY2 c0py2 = this.B;
            if (c0py2 != null) {
                c0py2.LJIIZILJ = AFLambdaS369S0000000_15.get$arr$(210);
            }
            ViewPainter viewPainter = this.U.LIZJ;
            if (viewPainter != null) {
                C282380AvJ.LIZIZ(viewPainter);
            }
            C650350PWc c650350PWc = this.U;
            c650350PWc.LIZJ = null;
            KtvComponentCountDownView ktvComponentCountDownView = c650350PWc.LJIILL;
            if (ktvComponentCountDownView != null) {
                C282380AvJ.LIZIZ(ktvComponentCountDownView);
            }
            C650350PWc c650350PWc2 = this.U;
            c650350PWc2.LJIILL = null;
            KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV22 = c650350PWc2.LIZIZ;
            if (ktvSingAndListenerLyricViewV22 != null) {
                ktvSingAndListenerLyricViewV22.E = false;
                C0PYJ c0pyj = new C0PYJ(ktvSingAndListenerLyricViewV22, AFLambdaS369S0000000_15.get$arr$(211));
                this.u1 = c0pyj;
                c0pyj.LIZIZ();
                C0PYJ c0pyj2 = this.u1;
                C0PYI c0pyi = c0pyj2 != null ? c0pyj2.c : null;
                this.v = c0pyi;
                KtvListenerLyricPresenter ktvListenerLyricPresenter = c0pyj2 != null ? c0pyj2.d : null;
                this.w = ktvListenerLyricPresenter;
                if (ktvListenerLyricPresenter != null) {
                    ktvListenerLyricPresenter.j = false;
                }
                if (c0pyi != null) {
                    c0pyi.e = this.U.LJIILJJIL;
                }
            }
        } else {
            ViewPainter viewPainter2 = this.U.LIZJ;
            if (viewPainter2 != null) {
                viewPainter2.setVisibility(0);
                LyricsDisplayConfig lyricsDisplayConfig = new LyricsDisplayConfig();
                lyricsDisplayConfig.LIZ();
                C649740PTt c649740PTt = new C649740PTt();
                c649740PTt.LIZ = lyricsDisplayConfig;
                c649740PTt.LIZIZ = viewPainter2;
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                LyricComponentImplManager lyricComponentImplManagerLIZ = c649740PTt.LIZ(context);
                this.T = lyricComponentImplManagerLIZ;
                lyricComponentImplManagerLIZ.LJFF = new C0PYW() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$initView$4$1
                    @Override // X.C0PYW
                    public final C652110PbC LIZ(final String url, final String savePath, final String fileName, final LyricsDisplayConfig config) {
                        final long musicId;
                        C0PVZ curState;
                        C0PWA c0pwa;
                        C0PWD c0pwd;
                        C0PVZ curState2;
                        MusicPanel musicPanelLIZIZ;
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(savePath, "savePath");
                        Intrinsics.checkNotNullParameter(fileName, "fileName");
                        Intrinsics.checkNotNullParameter(config, "config");
                        InterfaceC649360PSh interfaceC649360PSh2 = this.LIZ.n;
                        if (interfaceC649360PSh2 != null && (curState2 = interfaceC649360PSh2.getCurState()) != null && (musicPanelLIZIZ = curState2.LIZIZ()) != null) {
                            musicId = musicPanelLIZIZ.getMusicId();
                        } else {
                            musicId = 0;
                        }
                        this.LIZ.getClass();
                        List<C652880PcR> list = null;
                        if (KtvComponentUIWidget.Kg()) {
                            InterfaceC649360PSh interfaceC649360PSh3 = this.LIZ.n;
                            if (interfaceC649360PSh3 != null) {
                                curState = interfaceC649360PSh3.getCurState();
                            } else {
                                curState = null;
                            }
                            if ((curState instanceof C0PWA) && (c0pwa = (C0PWA) curState) != null && (c0pwd = c0pwa.LIZLLL) != null) {
                                list = c0pwd.LIZJ;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initRequest:");
                        sb.append(musicId);
                        C652170PbI.LIZLLL(StringBuilderCache.release(sb));
                        final KtvComponentUIWidget ktvComponentUIWidget = this.LIZ;
                        C650370PWe c650370PWe = new C650370PWe(musicId, url, savePath, fileName, config) { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$initView$4$1$initRequest$1
                            @Override // X.C652110PbC
                            public final void LIZLLL(C652110PbC request) {
                                Intrinsics.checkNotNullParameter(request, "request");
                                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(request, ktvComponentUIWidget, 49));
                            }

                            @Override // X.C652110PbC, X.InterfaceC652200PbL
                            public final void LIZJ(C652110PbC c652110PbC, int i2, String errorMsg) {
                                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                if (i2 == 100) {
                                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(ktvComponentUIWidget, c652110PbC, 48));
                                }
                            }
                        };
                        if (list != null && !list.isEmpty()) {
                            c650370PWe.LJI = list;
                        }
                        return c650370PWe;
                    }
                };
                this.q = new LyricComponentListenerPresenter(lyricComponentImplManagerLIZ, this.P);
            }
            KtvComponentCountDownView ktvComponentCountDownView2 = this.U.LJIILJJIL;
            if (ktvComponentCountDownView2 != null) {
                C282380AvJ.LIZIZ(ktvComponentCountDownView2);
            }
            C650350PWc c650350PWc3 = this.U;
            c650350PWc3.LJIILJJIL = c650350PWc3.LJIILL;
            KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV23 = c650350PWc3.LIZIZ;
            if (ktvSingAndListenerLyricViewV23 != null) {
                C282380AvJ.LIZIZ(ktvSingAndListenerLyricViewV23);
            }
            this.U.LIZIZ = null;
        }
        C650400PWh c650400PWh = this.V.LJFF;
        c650400PWh.LIZ = (KtvComponentEmptyView) findViewById(R.id.n2f);
        c650400PWh.LIZIZ = (KtvComponentEmptyView) findViewById(R.id.n3f);
        c650400PWh.LIZJ = (TextView) findViewById(R.id.nza);
        c650400PWh.LIZLLL = (TextView) findViewById(R.id.i__);
        C651070PYw c651070PYw = new C651070PYw();
        View viewFindViewById = findViewById(R.id.q___res_0x7f0a7233);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        c651070PYw.LIZ((ConstraintLayout) viewFindViewById);
        c650400PWh.LJ = c651070PYw;
        c650400PWh.LJFF = (TextView) findViewById(R.id.qbn);
        this.U.LIZLLL = findViewById(R.id.nzb);
        new C652780PcH();
        C1621630sBy.LJJIJ(C1621630sBy.LJJI() - ((int) UtilityKotlinExtentionsKt.LJIIIZ(100.0f)));
        Intrinsics.checkNotNullParameter(Paint.Align.RIGHT, "<set-?>");
        Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f062035));
        Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f061d90));
        Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f06202f));
        this.U.LJ = findViewById(R.id.nz6);
        this.U.LJFF = (ViewGroup) findViewById(R.id.n3e);
        this.U.LJI = (KtvComponentProgressView) findViewById(R.id.n2h);
        this.U.LJII = (ImageView) findViewById(R.id.n0r);
        this.U.LJIIIZ = (HSImageView) findViewById(R.id.n0q);
        this.U.LJIIJ = (KtvMidiView) findViewById(R.id.q_c);
        this.U.LJIIJJI = (KtvComponentMidiView) findViewById(R.id.ny__res_0x7f0a5d71);
        KtvComponentMidiView ktvComponentMidiView2 = this.U.LJIIJJI;
        if (ktvComponentMidiView2 != null) {
            ktvComponentMidiView2.ra(this.Q);
        }
        this.U.LJIIL = (ImageView) findViewById(R.id.gq0);
        this.U.LJIIIIZZ = (TextView) findViewById(R.id.n25);
        View view3 = this.U.LJ;
        if (view3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, this.L0);
        }
        View view4 = this.U.LJ;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ViewOnClickListenerC1274604s1(new KtvComponentUIWidget$initView$6(this), 500L));
        }
        LiveAccessibilityHelper.LIZIZ(this.U.LJ, C1621630sBy.LJJIII(R.string.__res_0x7f119f26), true);
        this.U.LJIILIIL = (KtvHitAnimationView) findViewById(R.id.kom);
        KtvComponentProgressView ktvComponentProgressView = this.U.LJI;
        if (ktvComponentProgressView != null) {
            ktvComponentProgressView.setProgress(100.0f);
        }
        C0PWV c0pwv = new C0PWV();
        this.M = c0pwv;
        View view5 = this.contentView;
        KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager = this.V;
        C650350PWc c650350PWc4 = this.U;
        ImageView imageView = c650350PWc4.LJII;
        KtvComponentMidiView ktvComponentMidiView3 = c650350PWc4.LJIIJJI;
        KtvComponentUIWidget$initView$7 ktvComponentUIWidget$initView$7 = new KtvComponentUIWidget$initView$7(this);
        Intrinsics.checkNotNullParameter(ktvComponentMusicReportInfoManager, "ktvComponentMusicReportInfoManager");
        c0pwv.a = view5 != null ? (KtvComponentChallengeProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ny1) : null;
        c0pwv.b = view5 != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.nz6) : null;
        c0pwv.c = view5 != null ? (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.nyz) : null;
        if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null) {
            c0pscLIZIZ.ZM0(c0pwv);
        }
        c0pwv.d = imageView;
        c0pwv.g = ktvComponentMusicReportInfoManager;
        c0pwv.f = ktvComponentMidiView3;
        c0pwv.e = ktvComponentUIWidget$initView$7;
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyZk1 = c650330PWaLIZ2.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(Float.valueOf(vh()));
        }
        this.V0.bind(this.context, C1);
        this.V0.addChangeListener(this.b1, C1);
        C183Q.LIZ(C0PSP.class, (C1627510sLS) C183P.LIZ(KtvComponentUIWidget$initViewModel$pair$1.INSTANCE).getFirst());
        C0PSP.e.getClass();
        C0PSQ.LIZLLL(null);
        KtvComponentMidiViewModel ktvComponentMidiViewModel = (KtvComponentMidiViewModel) C654710PfO.LIZ(this, null).get(KtvComponentMidiViewModel.class);
        this.f6719O = ktvComponentMidiViewModel;
        if (ktvComponentMidiViewModel != null && (ktvComponentMidiView = this.U.LJIIJJI) != null) {
            ktvComponentMidiView.eb(ktvComponentMidiViewModel, null);
        }
        KtvComponentMidiViewModel ktvComponentMidiViewModel2 = this.f6719O;
        if (ktvComponentMidiViewModel2 != null && (ktvMidiView = this.U.LJIIJ) != null) {
            ktvMidiView.c = ktvComponentMidiViewModel2;
        }
        KtvComponentMidiViewModel ktvComponentMidiViewModel3 = this.f6719O;
        if (ktvComponentMidiViewModel3 != null && (mutableLiveData6 = ktvComponentMidiViewModel3.v) != null) {
            mutableLiveData6.observe(this, new AObjectS153S0100000_15(this, 156));
        }
        KtvComponentMidiViewModel ktvComponentMidiViewModel4 = this.f6719O;
        if (ktvComponentMidiViewModel4 != null && (mutableLiveData5 = ktvComponentMidiViewModel4.w) != null) {
            mutableLiveData5.observe(this, new AObjectS153S0100000_15(this, 157));
        }
        C0PWP.LJI().tl1().setValue(this.z);
        C270390Aby c270390Aby = this.A;
        if (c270390Aby != null) {
            C0PWP.LJI().ul1().setValue(c270390Aby);
        }
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            InterfaceC1591810rPs interfaceC1591810rPsLJIIL = C309360Bxj.LJIIL(this, dataCenter2);
            this.z.LJ = (interfaceC1591810rPsLJIIL == null || (liveStream = interfaceC1591810rPsLJIIL.getLiveStream()) == null) ? null : liveStream.getValue();
            KtvContext ktvContextLJI2 = C0PWP.LJI();
            if (ktvContextLJI2 != null && (interfaceC1162304ZuEl1 = ktvContextLJI2.El1()) != null) {
                interfaceC1162304ZuEl1.setValue(this.dataCenter.get("live_stream_info_sender_manager", (String) null));
            }
        }
        if (C309360Bxj.LJIIJJI(this) != null) {
            KtvContext ktvContextLJI3 = C0PWP.LJI();
            if (ktvContextLJI3 != null) {
                final C0PR6 ktvRoomProvider = this.z;
                KtvContext ktvContextLJI4 = C0PWP.LJI();
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI2 = C309360Bxj.LJIIJJI(this);
                DataCenter dataCenter3 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                final C296220BcX c296220BcX = new C296220BcX(ktvContextLJI4, interfaceC1591810rPsLJIIJJI2, dataCenter3);
                c296220BcX.LJ = this.context;
                Intrinsics.checkNotNullParameter(ktvRoomProvider, "ktvRoomProvider");
                c0pwp.getClass();
                final KtvContext ktvContextLJI5 = C0PWP.LJI();
                BaseCoreViewModel baseCoreViewModel2 = new BaseCoreViewModel(ktvRoomProvider, c296220BcX, ktvContextLJI5) { // from class: X.0PVS
                    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
                    @Override // com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel, X.C0PXP
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void ad(X.C650240PVr r8) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "result"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            X.0PVq r6 = r8.LIZIZ
                            boolean r0 = r6 instanceof X.C0PV8
                            if (r0 == 0) goto Lb4
                            X.0PY2 r0 = r7.l
                            X.0PV8 r6 = (X.C0PV8) r6
                            r0.LIZLLL(r6)
                            boolean r0 = r6.LJJIJ()
                            java.lang.String r5 = "iterator(...)"
                            r4 = 1
                            if (r0 != 0) goto L46
                            boolean r0 = r6.LJJIJIIJI()
                            if (r0 != 0) goto L46
                            boolean r0 = r6.LJJIJIIJIL()
                            if (r0 != 0) goto L46
                            X.0AYd r0 = X.C650330PWa.n
                            r0.getClass()
                            X.0PWa r0 = X.C268680AYd.LIZ()
                            if (r0 == 0) goto L92
                            X.04Zy r0 = r0.dl1()
                            if (r0 == 0) goto L92
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Integer r0 = (java.lang.Integer) r0
                            if (r0 == 0) goto L92
                            int r0 = r0.intValue()
                            if (r0 != r4) goto L92
                        L46:
                            int r0 = r6.LIZLLL()
                            if (r0 == r4) goto L92
                            java.util.List r0 = r6.LJIIJJI()
                            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
                            if (r0 != 0) goto L78
                            r7.r = r8
                        L58:
                            java.util.concurrent.CopyOnWriteArrayList<X.0PVD> r0 = r7.q
                            java.util.Iterator r3 = r0.iterator()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
                        L61:
                            boolean r0 = r3.hasNext()
                            if (r0 == 0) goto L92
                            java.lang.Object r2 = r3.next()
                            X.0PVD r2 = (X.C0PVD) r2
                            org.json.JSONObject r1 = new org.json.JSONObject
                            java.lang.String r0 = r8.LIZ
                            r1.<init>(r0)
                            r2.LJI(r6, r1)
                            goto L61
                        L78:
                            java.util.List r0 = r6.LJIIJJI()
                            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
                            if (r0 == 0) goto L58
                            java.lang.String r0 = r6.LJIILL()
                            if (r0 == 0) goto L8e
                            int r0 = r0.length()
                            if (r0 != 0) goto L58
                        L8e:
                            r0 = 0
                            r7.r = r0
                            goto L58
                        L92:
                            int r0 = r6.LIZLLL()
                            if (r0 != r4) goto Lb1
                            java.util.concurrent.CopyOnWriteArrayList<X.0PVD> r0 = r7.q
                            java.util.Iterator r1 = r0.iterator()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                        La1:
                            boolean r0 = r1.hasNext()
                            if (r0 == 0) goto Lb1
                            java.lang.Object r0 = r1.next()
                            X.0PVD r0 = (X.C0PVD) r0
                            r0.LJFF(r6)
                            goto La1
                        Lb1:
                            r7.hl1(r6)
                        Lb4:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0PVS.ad(X.0PVr):void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ktvRoomProvider, c296220BcX, ktvContextLJI5);
                        Intrinsics.checkNotNullParameter(ktvRoomProvider, "ktvRoomProvider");
                        Intrinsics.checkNotNullParameter(c296220BcX, "dataEntity");
                        Intrinsics.checkNotNullParameter(ktvContextLJI5, "ktvContext");
                    }
                };
                baseCoreViewModel2.d = new InterfaceC650200PVn() { // from class: X.0PVT
                    @Override // X.InterfaceC650200PVn
                    public final boolean LIZ(C650240PVr result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        String strLIZ = c296220BcX.getRoomEntity().LIZ();
                        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
                        if ((abstractC650230PVq instanceof C0PV8) && !Intrinsics.areEqual(abstractC650230PVq.LIZ(), c296220BcX.currentUidString())) {
                            if (!((C0PV8) result.LIZIZ).LJJIJIL(strLIZ)) {
                                if (((C0PV8) result.LIZIZ).LJJIJL()) {
                                    C307620Buv.f.getClass();
                                    if (C269530Aaa.LIZLLL() && !C269530Aaa.LJ()) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return true;
                        }
                        return false;
                    }
                };
                ktvContextLJI3.ol1().setValue(baseCoreViewModel2);
                ktvContextLJI3.vl1().setValue(new KtvSingerViewModel(ktvRoomProvider, c296220BcX, baseCoreViewModel2));
                ktvContextLJI3.fl1().LIZLLL(c296220BcX);
            }
            KtvContext ktvContextLJI6 = C0PWP.LJI();
            this.n = (ktvContextLJI6 == null || (interfaceC1162704ZyOl1 = ktvContextLJI6.ol1()) == null) ? null : interfaceC1162704ZyOl1.getValue();
            KtvContext ktvContextLJI7 = C0PWP.LJI();
            this.o = (ktvContextLJI7 == null || (interfaceC1162704ZyVl1 = ktvContextLJI7.vl1()) == null) ? null : interfaceC1162704ZyVl1.getValue();
            KtvComponentOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                interfaceC655010PfsLIZ.if0(true);
            }
            if (!KtvSettingHelper.LJ() && (interfaceC649360PSh = this.n) != null) {
                interfaceC649360PSh.aQ(C650180PVl.LIZJ, "");
            }
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).setKtvCoreViewModel(this.n);
            new KtvRoomViewWrapper(this, this.n, this);
            InterfaceC649360PSh interfaceC649360PSh2 = this.n;
            if (interfaceC649360PSh2 != null) {
                interfaceC649360PSh2.tl(this, new KtvComponentUIWidget$initViewModel$6$2(this));
            }
            if (this.n instanceof BaseCoreViewModel) {
                boolean zLJ = KtvSettingHelper.LJ();
                InterfaceC649360PSh interfaceC649360PSh3 = this.n;
                Intrinsics.checkNotNull(interfaceC649360PSh3, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel");
                BaseCoreViewModel baseCoreViewModel3 = (BaseCoreViewModel) interfaceC649360PSh3;
                if (baseCoreViewModel3 != null) {
                    baseCoreViewModel3.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "sing_progress", "core_data_model"), this.g1, zLJ);
                }
            }
            InterfaceC649820PUb interfaceC649820PUb = this.o;
            if (interfaceC649820PUb != null) {
                interfaceC649820PUb.onPageCreate();
            }
            this.S.Cl1().getValue().LIZJ(this, 5.0f);
        }
        C0PWW c0pww = this.f6723t;
        if (c0pww != null && (interfaceC1162704Zy3 = (InterfaceC1162704Zy) c0pww.q.LIZ(c0pww, C0PWW.f1950t[0])) != null && (observableOnValueChanged7 = interfaceC1162704Zy3.onValueChanged()) != null && (disposableSubscribe10 = observableOnValueChanged7.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 556), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe10, this.x);
        }
        RxUtilKt.LIZIZ(C0PWP.LJI().zl1().onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 557), 244)), this.x);
        ALambdaS889S0100000_5 aLambdaS889S0100000_5 = new ALambdaS889S0100000_5(this, 182);
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1162704ZyLJJII2 = c0c62LJI.LJJII()) != null && (observableOnValueChanged6 = interfaceC1162704ZyLJJII2.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged6.as(autoDispose())) != null && (disposableLIZ = interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS886S0100000_2(aLambdaS889S0100000_5, (Function1<? super Bitmap, Unit>) 142), 244))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.x);
        }
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1162704ZyLJJII = c0c62LJI2.LJJII()) != null && (value7 = interfaceC1162704ZyLJJII.getValue()) != null) {
            aLambdaS889S0100000_5.invoke(value7);
        }
        C0PWW c0pww2 = this.f6723t;
        if (c0pww2 != null && (nextLiveData = c0pww2.f1951m) != null) {
            nextLiveData.observe(this, new AObjectS153S0100000_15(this, 158));
        }
        C0PWW c0pww3 = this.f6723t;
        if (c0pww3 != null && (mutableLiveData4 = c0pww3.s) != null) {
            mutableLiveData4.observe(this, new AObjectS153S0100000_15(this, 152));
        }
        C650330PWa c650330PWaLIZ3 = C268680AYd.LIZ();
        if (c650330PWaLIZ3 != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ3.el1()) != null && (value6 = interfaceC1162704ZyEl12.getValue()) != null && (mutableLiveData3 = value6.n) != null) {
            mutableLiveData3.observe(this, new AObjectS153S0100000_15(this, 153));
        }
        C650330PWa c650330PWaLIZ4 = C268680AYd.LIZ();
        if (c650330PWaLIZ4 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ4.el1()) != null && (value5 = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData2 = value5.p) != null) {
            mutableLiveData2.observe(this, new AObjectS153S0100000_15(this, 154));
        }
        KtvComponentMidiViewModel ktvComponentMidiViewModel5 = this.f6719O;
        if (ktvComponentMidiViewModel5 != null && (mutableLiveData = ktvComponentMidiViewModel5.s) != null) {
            mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 155));
        }
        KtvContext ktvContextLJI8 = C0PWP.LJI();
        if (ktvContextLJI8 != null && (interfaceC1162704ZyNl1 = ktvContextLJI8.nl1()) != null && (observableOnValueChanged5 = interfaceC1162704ZyNl1.onValueChanged()) != null && (disposableSubscribe9 = observableOnValueChanged5.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 553), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe9, this.x);
        }
        KtvContext ktvContextLJI9 = C0PWP.LJI();
        if (ktvContextLJI9 != null && (interfaceC1616790s4AMl1 = ktvContextLJI9.ml1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AMl1.onEvent()) != null && (disposableSubscribe8 = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS889S0100000_5(this, 184), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe8, this.x);
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704Zy2 = (InterfaceC1162704Zy) c307620BuvLIZIZ.e.LIZ(c307620BuvLIZIZ, C307620Buv.g[3])) != null && (observableOnValueChanged4 = interfaceC1162704Zy2.onValueChanged()) != null && (disposableSubscribe7 = observableOnValueChanged4.subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(212), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe7, this.x);
        }
        C0PWW c0pww4 = this.f6723t;
        if (c0pww4 != null) {
            DataCenter dataCenter4 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
            if (C0Q6W.LJLJJI().LJI() && UserIdCompat.Companion.isValidUid((String) dataCenter4.get("video_ktv_current_sing_user_id", "")) && ((ArrayList) dataCenter4.get("feed_live_seat_list_model", (String) new ArrayList())).size() != 0) {
                ArrayList arrayList = (ArrayList) dataCenter4.get("feed_live_seat_list_model", (String) new ArrayList());
                Intrinsics.checkNotNull(arrayList);
                Iterator it = arrayList.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    LinkPlayerInfo linkPlayerInfo = (LinkPlayerInfo) it.next();
                    UserIdCompat.Companion companion = UserIdCompat.Companion;
                    IBaseUser user = linkPlayerInfo.getUser();
                    if (companion.compareEqual(user != null ? user.getIdString() : null, (String) dataCenter4.get("video_ktv_current_sing_user_id", ""))) {
                        z = true;
                    }
                }
                if (z && (obj = dataCenter4.get("video_ktv_sei_model")) != null && (obj instanceof C0PV8)) {
                    c0pww4.s.setValue(obj);
                }
            }
        }
        KtvContext.L1.getClass();
        RxUtilKt.LIZIZ(C0PWP.LJI().Jl1(new AConsumerS102S0100000_15(this, 251)), this.x);
        InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ = this.z.LJIIIIZZ(C270760AcZ.LJIIIIZZ());
        if (C270760AcZ.LJIIIIZZ() && interfaceC639450OvsLJIIIIZZ != null) {
            C0PWP.LJI().nl1().setValue(new KtvCoreController(interfaceC639450OvsLJIIIIZZ, C0PWP.LJI().tl1().getValue()));
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ5 = C268680AYd.LIZ();
        if (c650330PWaLIZ5 != null && (interfaceC1162204ZtHl1 = c650330PWaLIZ5.hl1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtHl1.onValueChanged()) != null && (disposableSubscribe6 = observableOnValueChanged3.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 551), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe6, this.x);
        }
        KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager2 = this.V;
        ktvComponentMusicReportInfoManager2.LJI.observeForever(ktvComponentMusicReportInfoManager2.LJII);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI3 = C309360Bxj.LJIIJJI(this);
        if (interfaceC1591810rPsLJIIJJI3 != null && (room = interfaceC1591810rPsLJIIJJI3.getRoom()) != null && (value3 = room.getValue()) != null && value3.isLiveTypeAudio()) {
            C0C62 c0c62LJI3 = C309360Bxj.LJI(this);
            if (c0c62LJI3 != null && (interfaceC1702406epLJJ = c0c62LJI3.LJJ()) != null && (value4 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value4.LJJIIJ()) != null && (disposableSubscribe5 = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 554), 244))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe5, this.x);
            }
        } else {
            C0C62 c0c62LJI4 = C309360Bxj.LJI(this);
            if (c0c62LJI4 != null && (interfaceC1702406epLLIIZ = c0c62LJI4.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectFj = value.fj()) != null && (disposableSubscribe = behaviorSubjectFj.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 555), 244))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.x);
            }
        }
        KtvComponentOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ2 = KtvComponentOrderSongDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ2 != null && (mutableLiveDataFe1 = interfaceC655010PfsLIZ2.fe1()) != null && (value2 = mutableLiveDataFe1.getValue()) != null && !value2.LJIIIZ) {
            InterfaceC655010Pfs interfaceC655010PfsLIZ3 = KtvComponentOrderSongDataContext.Companion.LIZ();
            if ((interfaceC655010PfsLIZ3 instanceof KtvComponentOrderSongViewModel) && interfaceC655010PfsLIZ3 != null) {
                KtvComponentOrderSongViewModel.sl1(false);
            }
        }
        C0PWZ c0pwz = this.u;
        if (c0pwz != null) {
            c0pwz.LIZLLL(this, this.f6723t, this.U, new ALambdaS952S0100000_15(this, 37));
        }
        Function0<Unit> function0 = this.d;
        if (function0 != null) {
            function0.invoke();
        }
        Jh();
        Kh();
        InterfaceC649360PSh interfaceC649360PSh4 = this.n;
        if ((interfaceC649360PSh4 instanceof BaseCoreViewModel) && (baseCoreViewModel = (BaseCoreViewModel) interfaceC649360PSh4) != null) {
            baseCoreViewModel.o = new ALambdaS952S0100000_15(this, 38);
        }
        bi();
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ2 = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ2 != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ2.al1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyAl1.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS889S0100000_5(this, 183), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.x);
        }
        int i2 = C648360POl.g;
        C648360POl c648360POlLIZ2 = C269790Ab0.LIZ();
        if (c648360POlLIZ2 != null && (disposableLl1 = c648360POlLIZ2.ll1(null, false, new AConsumerS102S0100000_15(this, 249))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, this.x);
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe3 = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 558), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.x);
        }
        C307620Buv c307620BuvLIZIZ3 = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ3 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c307620BuvLIZIZ3.e.LIZ(c307620BuvLIZIZ3, C307620Buv.g[3])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS889S0100000_5(this, 185), 244))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.x);
        }
        this.dataCenter.observe("data_promotion_right_card_container_show", this, true);
        this.dataCenter.observe("data_ksong_unread_count", this);
    }

    public KtvComponentUIWidget() {
        this(null, null, null);
    }

    /* renamed from: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<C650040PUx> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, C650040PUx.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final C650040PUx invoke() {
            return new C650040PUx();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        C0PWZ c0pwz = this.u;
        if (c0pwz != null) {
            return c0pwz.getLayoutId();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        InterfaceC649820PUb interfaceC649820PUb = this.o;
        if (interfaceC649820PUb != null) {
            interfaceC649820PUb.onPageResume();
        }
        Fh();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        InterfaceC649820PUb interfaceC649820PUb = this.o;
        if (interfaceC649820PUb != null) {
            interfaceC649820PUb.LLJ();
        }
    }

    public final void Bh() {
        ViewPainter viewPainter = this.U.LIZJ;
        if (viewPainter != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewPainter);
        }
        KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2 = this.U.LIZIZ;
        if (ktvSingAndListenerLyricViewV2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(ktvSingAndListenerLyricViewV2);
        }
    }

    public final void Fh() {
        C271360AdX ktvCommonInject = C271360AdX.LIZ;
        Intrinsics.checkNotNullParameter(ktvCommonInject, "ktvCommonInject");
        C269880Ab9.LIZ = ktvCommonInject;
        KtvLoggerHelper ktvLogger = KtvLoggerHelper.LIZ;
        Intrinsics.checkNotNullParameter(ktvLogger, "ktvLogger");
        C651350PZy.LIZ = ktvLogger;
        C0PRG c0prg = C0PRG.LIZIZ;
        c0prg.getClass();
        C649390PSk.LIZ = c0prg;
    }

    public final void Kh() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0PWk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Kh();
                }
            }, 1000L);
        } else {
            dataCenter.observe("cmd_video_talkroom_state_change", this.H0);
        }
    }

    public final float vh() {
        float y;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            y = viewGroup.getY();
        } else {
            y = this.W;
        }
        return (y - this.W) / (this.f6720X - r1);
    }

    public static boolean Kg() {
        KtvContext.L1.getClass();
        if (!C0PWP.LJI().Fl1()) {
            C307620Buv.f.getClass();
            if (C269530Aaa.LIZLLL() && C269530Aaa.LJ()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void Ch() {
        ImageView imageView;
        TextView textView = this.U.LJIIIIZZ;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (!C0PSE.LIZ() && (imageView = this.U.LJII) != null) {
            imageView.setVisibility(0);
        }
        C0PWZ c0pwz = this.u;
        if (c0pwz != null) {
            c0pwz.LJI();
        }
    }

    public final void bi() {
        if (Th()) {
            ai();
        } else {
            Zh();
        }
        KtvContext.L1.getClass();
        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS102S0100000_15(this, 245));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, this.x);
        }
    }

    public final void ci() {
        if (Th()) {
            if (!this.p1) {
                this.p1 = true;
                uh(new ALambdaS846S0100000_15(this, 430));
                return;
            }
            return;
        }
        if (!this.p1) {
            return;
        }
        this.p1 = false;
        uh(new ALambdaS846S0100000_15(this, 431));
    }

    public final boolean Ih() {
        KtvMusic music;
        String title;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        InterfaceC649360PSh interfaceC649360PSh = this.n;
        Boolean value = null;
        if (interfaceC649360PSh != null && (curState = interfaceC649360PSh.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
            music = musicPanelLIZIZ.getMusic();
        } else {
            music = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needHideLyricsViewAndMidi music:");
        if (music != null) {
            title = music.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append('_');
        C0PV9.LIZ.getClass();
        sb.append(C0PV9.LIZLLL(music));
        sb.append(", showLyricsViewAndMidi:");
        C0PWW c0pww = this.f6723t;
        if (c0pww != null && (nextLiveData2 = c0pww.f1951m) != null) {
            value = nextLiveData2.getValue();
        }
        sb.append(value);
        ALogger.i("KtvComponentUIWidget", StringBuilderCache.release(sb));
        C0PWW c0pww2 = this.f6723t;
        if ((c0pww2 == null || (nextLiveData = c0pww2.f1951m) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.FALSE)) && C0PV9.LIZLLL(music)) {
            return false;
        }
        return true;
    }

    public final void Vh() {
        NextLiveData<Boolean> nextLiveData;
        if (this.g && !(this.V.LJI.getValue() instanceof C0PZ2)) {
            if (Ih()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showLyricsView=");
                C0PWW c0pww = this.f6723t;
                if (c0pww != null) {
                    nextLiveData = c0pww.f1951m;
                } else {
                    nextLiveData = null;
                }
                sb.append(nextLiveData);
                ALogger.i("KtvComponentUIWidget", StringBuilderCache.release(sb));
                Bh();
                return;
            }
            KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2 = this.U.LIZIZ;
            if (ktvSingAndListenerLyricViewV2 != null) {
                ktvSingAndListenerLyricViewV2.setVisibility(0);
            }
            ViewPainter viewPainter = this.U.LIZJ;
            if (viewPainter != null) {
                viewPainter.setVisibility(0);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setLyricViewVisibleCheck ;; isShowingPrepareSongInfo == ");
        sb2.append(this.V.LJI.getValue() instanceof C0PZ2);
        sb2.append(" ;; hasFirstPrepareSongInfoShown == ");
        sb2.append(this.g);
        ALogger.i("KtvComponentUIWidget", StringBuilderCache.release(sb2));
    }

    public final void ei() {
        List<C270860Acj> listZi1;
        ModeType modeTypeN41;
        KtvComponentOrderSongDataContext.f.getClass();
        InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvComponentOrderSongDataContext.Companion.LIZIZ();
        if (interfaceC271390AdaLIZIZ != null && (listZi1 = interfaceC271390AdaLIZIZ.Zi1(FirstLevelTab.MySongTab.getValue())) != null && (!listZi1.isEmpty())) {
            KSongOrderSongUtilKt.LIZIZ(this.context, CloseOrderSongDialogSource.SWITCH_SCENE);
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                modeTypeN41 = interfaceC655010PfsLIZ.n41();
            } else {
                modeTypeN41 = null;
            }
            KSongOrderSongUtilKt.LJIILJJIL(modeTypeN41, KtvComponentOrderSongDataContext.Companion.LIZIZ(), FirstLevelTab.MySongTab, null, true, null, 32);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean Th() {
        /*
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            java.util.List r0 = X.C269950AbG.LIZJ(r0)
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L45
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto L45
            boolean r0 = X.C270760AcZ.LJIIIIZZ()
            if (r0 != 0) goto L3a
            X.0PV9 r0 = X.C0PV9.LIZ
            r0.getClass()
            boolean r0 = X.C0PV9.LIZ()
            if (r0 != 0) goto L30
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIIZ()
            if (r0 != 0) goto L3a
        L30:
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            boolean r0 = r0.Fl1()
            if (r0 == 0) goto L45
        L3a:
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            boolean r0 = X.C269530Aaa.LIZLLL()
            if (r0 == 0) goto L6f
        L45:
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            int r1 = X.C269530Aaa.LIZ()
            r0 = 2
            if (r1 == r0) goto L57
            int r0 = X.C269530Aaa.LIZ()
            if (r0 != r2) goto L8d
        L57:
            X.0Buv r0 = X.C269530Aaa.LIZIZ()
            if (r0 == 0) goto L8d
            java.util.List r0 = r0.Zk1()
            if (r0 == 0) goto L8d
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8d
            boolean r0 = X.C269530Aaa.LIZLLL()
            if (r0 == 0) goto L8d
        L6f:
            X.0AYd r0 = X.C650330PWa.n
            r0.getClass()
            X.0PWa r0 = X.C268680AYd.LIZ()
            if (r0 == 0) goto L8d
            X.04Zt r0 = r0.hl1()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L8d
            r3 = 1
        L8d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.Th():boolean");
    }

    public final void Dh() {
        ViewModel viewModel;
        InterfaceC1702506eq interfaceC1702506eq;
        KtvComponentOrderSongDataContext.f.getClass();
        if (KtvComponentOrderSongDataContext.Companion.LIZLLL() == null) {
            Pair<? extends C1627510sLS, ? extends Disposable> pairLIZ = C183P.LIZ(KtvComponentUIWidget$initKSongOrderSongDataContextIfNeed$1.INSTANCE);
            this.l = pairLIZ;
            KtvComponentOrderSongDataContext ktvComponentOrderSongDataContext = null;
            if (pairLIZ != null) {
                viewModel = (C1627510sLS) pairLIZ.getFirst();
            } else {
                viewModel = null;
            }
            if ((viewModel instanceof KtvComponentOrderSongDataContext) && (ktvComponentOrderSongDataContext = (KtvComponentOrderSongDataContext) viewModel) != null) {
                C183Q.LIZ(KtvComponentUIWidget$initKSongOrderSongDataContextIfNeed$2.INSTANCE, ktvComponentOrderSongDataContext);
            }
            KSongOrderSongHandler kSongOrderSongHandler = new KSongOrderSongHandler();
            if (ktvComponentOrderSongDataContext != null) {
                InterfaceC1702506eq interfaceC1702506eq2 = (InterfaceC1702506eq) ktvComponentOrderSongDataContext.b.LIZ(ktvComponentOrderSongDataContext, KtvComponentOrderSongDataContext.g[0]);
                if (interfaceC1702506eq2 != null) {
                    interfaceC1702506eq2.LIZLLL(C291170BMq.LIZ(this, kSongOrderSongHandler));
                }
                InterfaceC1702506eq interfaceC1702506eq3 = (InterfaceC1702506eq) ktvComponentOrderSongDataContext.d.LIZ(ktvComponentOrderSongDataContext, KtvComponentOrderSongDataContext.g[2]);
                if (interfaceC1702506eq3 != null) {
                    interfaceC1702506eq3.LIZLLL(C291160BMp.LIZ(this, kSongOrderSongHandler));
                }
                InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk1 = ktvComponentOrderSongDataContext.Zk1();
                if (interfaceC1702406epZk1 != null) {
                    InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvComponentOrderSongDataContext.Companion.LIZIZ();
                    InterfaceC655600Pgp interfaceC655600PgpLIZJ = KtvComponentOrderSongDataContext.Companion.LIZJ();
                    int i = C648360POl.g;
                    InterfaceC655010Pfs interfaceC655010Pfs = (InterfaceC655010Pfs) new ViewModelProvider(this, new C0PTJ(interfaceC271390AdaLIZIZ, interfaceC655600PgpLIZJ, C269790Ab0.LIZ())).get(KtvComponentOrderSongViewModel.class);
                    interfaceC655010Pfs.initData();
                    interfaceC1702406epZk1.LIZLLL(interfaceC655010Pfs);
                }
            }
            kSongOrderSongHandler.LIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
            kSongOrderSongHandler.LIZIZ = KtvComponentOrderSongDataContext.Companion.LIZIZ();
            if (ktvComponentOrderSongDataContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvComponentOrderSongDataContext.e.LIZ(ktvComponentOrderSongDataContext, KtvComponentOrderSongDataContext.g[3])) != null) {
                interfaceC1702506eq.LIZLLL(C269760Aax.LIZ(this));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0091 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jh() {
        /*
            r7 = this;
            X.0C62 r0 = X.C309360Bxj.LJI(r7)
            r6 = 0
            if (r0 == 0) goto Lc8
            X.06ep r0 = r0.LLIIZ()
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r0.getValue()
            X.0CCE r0 = (X.C0CCE) r0
            if (r0 == 0) goto Lc8
            X.0C5M r5 = r0.LJJIII()
        L19:
            X.0C62 r0 = X.C309360Bxj.LJI(r7)
            if (r0 == 0) goto Lc5
            X.06ep r0 = r0.LJJ()
            if (r0 == 0) goto Lc5
            java.lang.Object r0 = r0.getValue()
            X.0C5u r0 = (X.InterfaceC312270C5u) r0
            if (r0 == 0) goto Lc5
            X.0C5w r1 = r0.LJJIII()
        L31:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt.LIZIZ()
            r4 = 0
            r2 = 1
            if (r0 == 0) goto Lba
            boolean r0 = r0.isLiveTypeAudio()
            if (r0 != r2) goto Lba
            if (r1 == 0) goto Lc3
            int r0 = r1.LIZ
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L47:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt.LIZIZ()
            if (r0 == 0) goto Lb1
            boolean r0 = r0.isLiveTypeAudio()
            if (r0 != r2) goto Lb1
            if (r1 == 0) goto L5b
            int r0 = r1.LIZIZ
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L5b:
            if (r3 == 0) goto La0
            int r1 = r3.intValue()
            r0 = 8
            if (r0 != r1) goto Lad
            if (r6 == 0) goto L74
            int r0 = r6.intValue()
            if (r0 == r2) goto L89
            int r1 = r6.intValue()
            r0 = 7
            if (r1 == r0) goto L89
        L74:
            kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
            r1 = 109(0x6d, float:1.53E-43)
            r0 = 112(0x70, float:1.57E-43)
            r2.<init>(r1, r0)
            if (r6 == 0) goto Lad
            int r0 = r6.intValue()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto Lad
        L89:
            r2 = 1
        L8a:
            int r1 = r3.intValue()
            r0 = 5
            if (r0 != r1) goto L9c
            if (r6 == 0) goto L9c
            int r1 = r6.intValue()
            r0 = 29
            if (r1 != r0) goto L9c
            r4 = 1
        L9c:
            if (r2 != 0) goto Lcb
            if (r4 != 0) goto Lcb
        La0:
            java.lang.Throwable r2 = new java.lang.Throwable
            r2.<init>()
            java.lang.String r1 = "KtvComponentUIWidget"
            java.lang.String r0 = "observeFullMicSeat just observe in VideoTalkRoom."
            com.bytedance.android.live.core.log.ALogger.e(r1, r0, r2)
            return
        Lad:
            r2 = 0
            if (r3 != 0) goto L8a
            goto L9c
        Lb1:
            if (r5 == 0) goto L5b
            int r0 = r5.LIZJ
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            goto L5b
        Lba:
            if (r5 == 0) goto Lc3
            int r0 = r5.LIZ
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L47
        Lc3:
            r3 = r6
            goto L47
        Lc5:
            r1 = r6
            goto L31
        Lc8:
            r5 = r6
            goto L19
        Lcb:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto Le5
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r1 = r0.getLinkUserInfoCenter()
            if (r1 == 0) goto Le5
            X.0PNt r0 = r7.P0
            r1.B(r0)
            X.0PNt r0 = r7.P0
            r1.K(r0)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.Jh():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zh() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        int i;
        int i2;
        ViewGroup viewGroup = this.U.LIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.get("cmd_video_talkroom_state_change");
        }
        ConstraintLayout.LayoutParams layoutParams3 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams;
        int i3 = R.id.ny__res_0x7f0a5d71;
        if (viewGroup != null) {
            if (layoutParams4 != null) {
                layoutParams4.bottomToBottom = R.id.nz6;
                layoutParams4.endToStart = R.id.nz6;
                layoutParams4.leftToLeft = 0;
                layoutParams4.startToStart = 0;
                C0PSP.e.getClass();
                if (C0PSQ.LJ()) {
                    if (C0PSE.LIZLLL()) {
                        i2 = R.id.ny1;
                    } else {
                        i2 = R.id.ny__res_0x7f0a5d71;
                    }
                    layoutParams4.topToBottom = i2;
                    layoutParams4.topToTop = -1;
                } else {
                    layoutParams4.topToTop = 0;
                    if (C0PSE.LIZLLL()) {
                        i = R.id.ny1;
                    } else {
                        i = -1;
                    }
                    layoutParams4.topToBottom = i;
                }
                layoutParams4.rightToRight = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(5.0f);
            } else {
                layoutParams4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams4);
        }
        View view = this.U.LJ;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams2;
        if (view != null) {
            if (layoutParams5 != null) {
                C0PSP.e.getClass();
                if (C0PSQ.LJ()) {
                    if (C0PSE.LIZLLL()) {
                        i3 = R.id.ny1;
                    }
                    layoutParams5.topToBottom = i3;
                    layoutParams5.topToTop = -1;
                } else {
                    layoutParams5.topToTop = 0;
                    layoutParams5.topToBottom = -1;
                }
                layoutParams3 = layoutParams5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
        }
        View view2 = this.U.LIZLLL;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        this.p1 = false;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
            Lh(linkUserInfoCenter);
        }
    }

    public final void wh() {
        List<C653970PeC> value;
        C650330PWa c650330PWaLIZ;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value2;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value3;
        KtvComponentMidiView ktvComponentMidiView;
        MutableLiveData<List<C653970PeC>> mutableLiveData2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value4;
        MutableLiveData<Boolean> mutableLiveData3;
        Boolean value5;
        MutableLiveData<List<C653970PeC>> mutableLiveData4;
        KtvComponentMidiViewModel ktvComponentMidiViewModel = this.f6719O;
        List<C653970PeC> value6 = null;
        if (ktvComponentMidiViewModel == null || (mutableLiveData4 = ktvComponentMidiViewModel.s) == null || (value = mutableLiveData4.getValue()) == null) {
            value = null;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        int iMax = 0;
        if (((c650330PWaLIZ2 != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ2.el1()) != null && (value4 = interfaceC1162704ZyEl12.getValue()) != null && (mutableLiveData3 = value4.n) != null && (value5 = mutableLiveData3.getValue()) != null && value5.booleanValue()) || ((c650330PWaLIZ = C268680AYd.LIZ()) != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value2 = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value2.p) != null && (value3 = mutableLiveData.getValue()) != null && value3.booleanValue())) && value != null) {
            KtvComponentMidiViewModel ktvComponentMidiViewModel2 = this.f6719O;
            if (ktvComponentMidiViewModel2 != null && (mutableLiveData2 = ktvComponentMidiViewModel2.s) != null) {
                value6 = mutableLiveData2.getValue();
            }
            int iMin = 100;
            if (value6 != null) {
                for (C653970PeC c653970PeC : value6) {
                    iMin = Math.min(iMin, c653970PeC.LIZIZ);
                    iMax = Math.max(iMax, c653970PeC.LIZIZ);
                }
            }
            Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(iMin), Integer.valueOf(iMax));
            C0PSP.e.getClass();
            if (C0PSQ.LJ()) {
                C650350PWc c650350PWc = this.U;
                if (c650350PWc != null && (ktvComponentMidiView = c650350PWc.LJIIJJI) != null) {
                    ktvComponentMidiView.xa(pair);
                    return;
                }
                return;
            }
            KtvMidiView ktvMidiView = this.U.LJIIJ;
            if (ktvMidiView != null) {
                int iIntValue = pair.getFirst().intValue();
                int iIntValue2 = pair.getSecond().intValue();
                ktvMidiView.f = iIntValue;
                ktvMidiView.g = iIntValue2;
                KSongToneLinesView kSongToneLinesView = (KSongToneLinesView) ktvMidiView.LIZ(R.id._0tk_res_0x7f0aae8b);
                kSongToneLinesView.g = iIntValue;
                kSongToneLinesView.h = iIntValue2;
                kSongToneLinesView.f5813m = kSongToneLinesView.n / (iIntValue2 - iIntValue);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ai() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        KtvComponentControlTopBarWidget ktvComponentControlTopBarWidget;
        ImageView imageView;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Widget.WidgetCallback widgetCallback;
        WidgetManager widgetManager;
        ConstraintLayout.LayoutParams layoutParams3 = null;
        if (this.p != null || (((widgetCallback = this.widgetCallback) != null && (widgetManager = widgetCallback.getWidgetManager()) != null && widgetManager.isAdded()) || !((Boolean) C668970Q5s.LJZI.getValue(null, C668970Q5s.LIZ[96])).booleanValue())) {
            ViewGroup viewGroup = this.U.LIZ;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.get("cmd_video_talkroom_state_change");
            }
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            } else {
                layoutParams = null;
            }
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams;
            if (viewGroup != null) {
                if (layoutParams4 != null) {
                    layoutParams4.rightToRight = 0;
                    layoutParams4.endToEnd = 0;
                    layoutParams4.leftToLeft = 0;
                    layoutParams4.startToStart = 0;
                    C0PSP.e.getClass();
                    boolean zLJ = C0PSQ.LJ();
                    int i = R.id.ny1;
                    if (zLJ) {
                        if (!C0PSE.LIZLLL()) {
                            i = R.id.ny__res_0x7f0a5d71;
                        }
                        layoutParams4.topToBottom = i;
                        layoutParams4.topToTop = -1;
                    } else {
                        layoutParams4.topToTop = 0;
                        if (!C0PSE.LIZLLL()) {
                            i = -1;
                        }
                        layoutParams4.topToBottom = i;
                    }
                    layoutParams4.bottomToBottom = -1;
                    layoutParams4.endToStart = -1;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(20.0f);
                } else {
                    layoutParams4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams4);
            }
            View view = this.U.LJ;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams2;
            if (view != null) {
                if (layoutParams5 != null) {
                    layoutParams5.topToBottom = R.id.n2e;
                    layoutParams5.topToTop = -1;
                    layoutParams3 = layoutParams5;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
            }
            if (this.p == null) {
                enableSubWidgetManager();
                this.p = new KtvComponentControlTopBarWidget(this.n);
                WidgetManager widgetManager2 = this.subWidgetManager;
                if (widgetManager2 != null) {
                    widgetManager2.load(R.id.nzb, this.p);
                }
            }
            View view2 = this.U.LIZLLL;
            if ((view2 == null || view2.getVisibility() != 0) && (ktvComponentControlTopBarWidget = this.p) != null) {
                TopChallengeFunctionItem topChallengeFunctionItem = ktvComponentControlTopBarWidget.l;
                if (topChallengeFunctionItem.a && (imageView = topChallengeFunctionItem.b) != null && imageView.getVisibility() == 0) {
                    KtvLoggerHelper.LJJJLIIL("shortcut");
                }
            }
            View view3 = this.U.LIZLLL;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIL(view3);
            }
            this.p1 = true;
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
                Lh(linkUserInfoCenter);
            }
        }
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Object obj;
        InterfaceC649820PUb value;
        InterfaceC649360PSh value2;
        C650040PUx first;
        C0PSC c0pscLIZIZ;
        C0PSC c0pscLIZIZ2;
        DataCenter dataCenter;
        Disposable second;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view;
        Disposable second2;
        InterfaceC1162704Zy<Float> interfaceC1162704ZyZk1;
        Disposable second3;
        Disposable second4;
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentUIWidget onDestroy");
        sb.append(", invoke class :");
        sb.append(KtvComponentUIWidget.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        this.g = false;
        KSongOrderSongUtilKt.LIZIZ(this.context, CloseOrderSongDialogSource.BUSINESS_WIDGET_DESTROY);
        Pair<? extends C1627510sLS, ? extends Disposable> pair = this.k;
        if (pair != null && (second4 = pair.getSecond()) != null && !second4.isDisposed()) {
            second4.dispose();
            this.k = null;
        }
        Pair<? extends C1627510sLS, ? extends Disposable> pair2 = this.l;
        if (pair2 != null && (second3 = pair2.getSecond()) != null && !second3.isDisposed()) {
            second3.dispose();
            this.l = null;
        }
        this.f6722m = null;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyZk1 = c650330PWaLIZ.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(null);
        }
        Pair<? extends C0PS0, ? extends Disposable> pair3 = this.j;
        if (pair3 != null && (second2 = pair3.getSecond()) != null && !second2.isDisposed()) {
            second2.dispose();
            this.j = null;
        }
        C0C7H.LJIIJ().LJIIIZ((InterfaceC1698806eF) this.Z.getValue());
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            obj = (IKtvComponentFeedView) dataCenter2.get("live_ktv_comp_feed_view", (String) null);
        } else {
            obj = null;
        }
        if ((obj instanceof View) && (view = (View) obj) != null) {
            view.setAlpha(1.0f);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("live_ktv_comp_feed_view", null);
        }
        KtvSeiProcessor value3 = this.S.Cl1().getValue();
        if (value3 != null) {
            value3.LJI(this.f6721Y);
        }
        KtvSeiProcessor value4 = this.S.Cl1().getValue();
        if (value4 != null) {
            value4.LJI(this);
        }
        this.W = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c39);
        LyricComponentListenerPresenter lyricComponentListenerPresenter = this.q;
        if (lyricComponentListenerPresenter != null) {
            lyricComponentListenerPresenter.LIZIZ();
        }
        C0PYR c0pyr = this.T;
        if (c0pyr != null) {
            c0pyr.release();
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null && (((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) || ((layoutParams instanceof RelativeLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null))) {
            marginLayoutParams.topMargin = 0;
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
            }
        }
        C0PY2 c0py2 = this.B;
        if (c0py2 != null) {
            c0py2.LJIIZILJ = null;
        }
        C0PWZ c0pwz = this.u;
        if (c0pwz != null) {
            c0pwz.onDestroy();
        }
        KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2 = this.U.LIZIZ;
        if (ktvSingAndListenerLyricViewV2 != null) {
            C650340PWb listener = this.P;
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (((ArrayList) ktvSingAndListenerLyricViewV2.L).contains(listener)) {
                ((ArrayList) ktvSingAndListenerLyricViewV2.L).remove(listener);
            }
        }
        this.V.LIZ();
        C0PYJ c0pyj = this.u1;
        if (c0pyj != null) {
            KtvContext.L1.getClass();
            C0PWP.LJI().R.removeObserver(c0pyj);
            KtvListenerLyricPresenter ktvListenerLyricPresenter = c0pyj.d;
            ktvListenerLyricPresenter.LIZLLL();
            ktvListenerLyricPresenter.b = null;
            ktvListenerLyricPresenter.i.LJFF.removeObserver(ktvListenerLyricPresenter);
            C0PYI c0pyi = c0pyj.c;
            c0pyi.b = 0L;
            c0pyi.a.release();
            c0pyj.f.dispose();
        }
        this.V0.removeChangeListener(this.b1);
        this.V0.unBind();
        InterfaceC649360PSh interfaceC649360PSh = this.n;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.aQ(C650170PVk.LIZJ, "KtvComponentUIWidget");
        }
        InterfaceC649820PUb interfaceC649820PUb = this.o;
        if (interfaceC649820PUb != null) {
            interfaceC649820PUb.clearData();
        }
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl12 = C0PWP.LJI().vl1();
        if (interfaceC1162704ZyVl12 != null) {
            value = interfaceC1162704ZyVl12.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, this.o) && (interfaceC1162704ZyVl1 = C0PWP.LJI().vl1()) != null) {
            interfaceC1162704ZyVl1.setValue(null);
        }
        InterfaceC649360PSh interfaceC649360PSh2 = this.n;
        if (interfaceC649360PSh2 != null) {
            interfaceC649360PSh2.clearData();
        }
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl12 = C0PWP.LJI().ol1();
        if (interfaceC1162704ZyOl12 != null) {
            value2 = interfaceC1162704ZyOl12.getValue();
        } else {
            value2 = null;
        }
        if (Intrinsics.areEqual(value2, this.n) && (interfaceC1162704ZyOl1 = C0PWP.LJI().ol1()) != null) {
            interfaceC1162704ZyOl1.setValue(null);
        }
        if (C0PWP.LJI().tl1().getValue() instanceof C0PR6) {
            C0PWP.LJI().tl1().setValue(null);
        }
        if (C0PWP.LJI().ul1().getValue() instanceof C270390Aby) {
            C0PWP.LJI().ul1().setValue(new C270790Acc());
        }
        InterfaceC649360PSh interfaceC649360PSh3 = this.n;
        if (interfaceC649360PSh3 instanceof BaseCoreViewModel) {
            Intrinsics.checkNotNull(interfaceC649360PSh3, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel");
            ((BaseCoreViewModel) interfaceC649360PSh3).M61(this.g1);
        }
        C0PWP.LJIIJJI(1);
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LIZLLL();
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        C270280Abn.LIZ().LJ();
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ2.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(null);
        }
        this.x.dispose();
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        Pair<C650040PUx, ? extends Disposable> pair4 = this.y;
        if (pair4 != null) {
            first = pair4.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(c650040PUxLIZ, first)) {
            if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null) {
                interfaceC1162704ZyDl1.setValue(null);
            }
            Pair<C650040PUx, ? extends Disposable> pair5 = this.y;
            if (pair5 != null && (second = pair5.getSecond()) != null) {
                second.dispose();
            }
        }
        AbsKSongScoreFinishFragment absKSongScoreFinishFragment = this.I;
        if (absKSongScoreFinishFragment != null && absKSongScoreFinishFragment.isShowing()) {
            AbsKSongScoreFinishFragment absKSongScoreFinishFragment2 = this.I;
            if (absKSongScoreFinishFragment2 != null) {
                absKSongScoreFinishFragment2.dismissAllowingStateLoss();
            }
            this.I = null;
        }
        if (C0Q6W.LJLJJI().LJI()) {
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.lambda$put$1("video_ktv_sei_model", null);
            }
            DataCenter dataCenter5 = this.dataCenter;
            if (dataCenter5 != null) {
                dataCenter5.lambda$put$1("video_ktv_current_sing_user_id", "");
            }
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.removeObserver(this.H0);
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.removeObserver(this);
        }
        KtvComponentOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
        if ((interfaceC655010PfsLIZ instanceof KtvComponentOrderSongViewModel) && interfaceC655010PfsLIZ != null) {
            KtvComponentOrderSongViewModel.sl1(false);
        }
        C0PWV c0pwv = this.M;
        if (c0pwv != null) {
            c0pwv.e = null;
            if (C0PR0.d != null && (c0pscLIZIZ2 = C0PR1.LIZIZ()) != null) {
                c0pscLIZIZ2.Wp(c0pwv);
            }
        }
        if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null) {
            c0pscLIZIZ.VN0();
        }
        super.onDestroy();
        if (C302910BnK.LIZ.getValue().booleanValue()) {
            this.widgetCallback = null;
        }
    }

    public final void Uh(boolean z) {
        if (!this.f) {
            this.f = true;
            this.V.LIZIZ(z);
        }
    }

    public final void Nh(JSONObject jSONObject) {
        String ownerUserIdString = C309490Bxw.LIZJ().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        jSONObject.put("anchor_id", C0PVC.LJI(ownerUserIdString));
        Qh("ktv_score_sei", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 float) = (r1v0 float), (r1v4 float) binds: [B:3:0x0003, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sh(float r4) {
        /*
            r3 = this;
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc
        Lb:
            r4 = r1
        Lc:
            int r2 = r3.W
            float r1 = (float) r2
            int r0 = r3.f6720X
            int r0 = r0 - r2
            float r0 = (float) r0
            float r4 = r4 * r0
            float r1 = r1 + r4
            android.view.ViewGroup r0 = r3.containerView
            r0.setY(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.Sh(float):void");
    }

    public static void th(KtvComponentUIWidget ktvComponentUIWidget) {
        AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(ktvComponentUIWidget.containerView);
        animatorBuilderLIZ.LIZ();
        animatorBuilderLIZ.LIZ.LIZIZ = 200L;
        final Function0 function0 = null;
        animatorBuilderLIZ.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0PWm
            @Override // X.C0QBB
            public final void onStop() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
    }

    public final void Eh(InterfaceC639450Ovs interfaceC639450Ovs) {
        Disposable second;
        Pair<? extends C1627510sLS, ? extends Disposable> pair = this.k;
        if (pair != null && (second = pair.getSecond()) != null && !second.isDisposed()) {
            second.dispose();
            this.k = null;
        }
        this.k = KSongTuningPanelHelperKt.LIZIZ(false, interfaceC639450Ovs, new WeakReference(this.context));
    }

    public final void Hh(MusicPanel musicPanel) {
        boolean z;
        boolean z2 = true;
        if (musicPanel.getMusic().LJIILLIIL() != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        MusicPanel musicPanelLIZ = C269950AbG.LIZ(this.S);
        if (musicPanelLIZ == null || musicPanelLIZ.getMusicId() != musicPanel.getMusicId()) {
            z2 = false;
        }
        if (z || z2) {
            Lg(musicPanel);
        }
    }

    public final void Oh(boolean z) {
        long jLJIILIIL;
        int i;
        C0PW9 c0pw9;
        MusicPanel musicPanel;
        KtvMusic music;
        InterfaceC649360PSh interfaceC649360PSh = this.n;
        C0PVZ curState = null;
        if (interfaceC649360PSh != null) {
            curState = interfaceC649360PSh.getCurState();
        }
        if ((curState instanceof C0PWA) && (c0pw9 = (C0PW9) curState) != null && (musicPanel = c0pw9.LIZIZ) != null && (music = musicPanel.getMusic()) != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        if (z) {
            i = 1000;
        } else {
            i = 1001;
        }
        Nh(C0PVC.LJ(i, jLJIILIIL));
    }

    public final void gi(final MusicPanel musicPanel) throws JSONException {
        KtvComponentCountDownView ktvComponentCountDownView;
        C0PYB.LIZ.getClass();
        final C0PYA c0pyaLIZIZ = C0PYB.LIZIZ(musicPanel);
        ALogger.w("KtvComponentUIWidget", "sendSingerBeginSing, LyricsReaderHelper.parse");
        C0PRG.LIZIZ.LJJJJJL(musicPanel);
        C0PYI c0pyi = this.v;
        if (c0pyi != null && (!c0pyi.a.getCurrentLyrics().isEmpty()) && (ktvComponentCountDownView = c0pyi.e) != null) {
            ktvComponentCountDownView.setVisibility(0);
        }
        View view = this.contentView;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0PW0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C0PQD.LJIILLIIL(Long.valueOf(musicPanel.getMusicId()), musicPanel.getTitle());
                    InterfaceC649360PSh interfaceC649360PSh = this.n;
                    if (interfaceC649360PSh != null) {
                        interfaceC649360PSh.aQ(new C0PVW(c0pyaLIZIZ.LIZJ), "KtvComponentUIWidget");
                    }
                }
            }, 100L);
        }
    }

    public final void uh(final Function0<Unit> function0) {
        AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.containerView);
        animatorBuilderLIZ.LIZIZ();
        animatorBuilderLIZ.LIZ.LIZIZ = 200L;
        animatorBuilderLIZ.LJ().LJIIIIZZ = new C0QBB() { // from class: X.0PWl
            @Override // X.C0QBB
            public final void onStop() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
    }

    public final void xh(Pair<Long, C656340Pi1> pair) {
        KtvComponentMidiView ktvComponentMidiView = this.U.LJIIJJI;
        if (ktvComponentMidiView != null && ktvComponentMidiView.getVisibility() == 0 && pair != null) {
            Long first = pair.getFirst();
            C656340Pi1 second = pair.getSecond();
            if (second != null) {
                KtvComponentMidiView ktvComponentMidiView2 = this.U.LJIIJJI;
                if (ktvComponentMidiView2 != null) {
                    ktvComponentMidiView2.p1(second, first, C0PSE.LIZ());
                }
                if (C0PSE.LIZ()) {
                    C0PR0.d.getClass();
                    C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
                    if (c0pscLIZIZ != null) {
                        c0pscLIZIZ.N00(second);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg(com.bytedance.android.livesdk.message.model.MusicPanel r7) {
        /*
            r6 = this;
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r7.getMusic()
            java.util.List r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L62
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L62
            X.0PV9 r1 = X.C0PV9.LIZ
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r7.getMusic()
            r1.getClass()
            boolean r0 = X.C0PV9.LIZLLL(r0)
            if (r0 == 0) goto L62
        L21:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r7.getMusic()
            long r2 = r0.LJIILIIL()
            java.lang.String r4 = r7.getLrcLocalPath()
            if (r4 == 0) goto L5d
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r0 = r0 ^ 1
            if (r0 == 0) goto L5d
        L37:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doLoadLyric: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ",url:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LyricComponentImplManager"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$doLoadLyric$1 r0 = new com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$doLoadLyric$1
            r0.<init>()
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LIZJ(r6, r0)
            return
        L5d:
            java.lang.String r4 = X.C648540PPd.LJFF(r2, r5)
            goto L37
        L62:
            java.lang.String r5 = ""
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.Lg(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    public final void Mh(MusicPanel musicPanel) {
        long jLJIILJJIL;
        String strLJJJZ;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        C0PQY c0pqy;
        C0PQY c0pqy2;
        C0PWZ c0pwz = this.u;
        if (c0pwz != null) {
            c0pwz.LJ();
        }
        Ah(musicPanel);
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if ((interfaceC650530PWuLIZLLL instanceof C0PQY) && (c0pqy2 = (C0PQY) interfaceC650530PWuLIZLLL) != null) {
            jLJIILJJIL = c0pqy2.LJIILJJIL();
        } else {
            jLJIILJJIL = 0;
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
        if (!(interfaceC650530PWuLIZLLL2 instanceof C0PQY) || (c0pqy = (C0PQY) interfaceC650530PWuLIZLLL2) == null || (strLJJJZ = c0pqy.LJJJZ()) == null) {
            strLJJJZ = "";
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyNl1 = ktvContextLJI.nl1()) != null && interfaceC1162704ZyNl1.getValue() != null) {
            KtvLoggerHelper.LJJLIIIJ(System.currentTimeMillis() - jLJIILJJIL, strLJJJZ, "ksong");
        }
    }

    public final void Rh(final MusicPanel musicPanel) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSingerBeginSing, music=");
        sb.append(musicPanel.getMusic().LJIJJ());
        ALogger.w("KtvComponentUIWidget", StringBuilderCache.release(sb));
        C0PYJ c0pyj = this.u1;
        if (c0pyj != null) {
            c0pyj.g = KtvUtilsKt.LJJIFFI(musicPanel.getMusic());
        }
        if (Kg()) {
            if (((Boolean) KtvSettingHelper.LJLLLLLL.getValue()).booleanValue()) {
                if (KtvUtilsKt.LJIIL(musicPanel)) {
                    gi(musicPanel);
                    return;
                } else {
                    KtvMusicManager.LJ(KtvMusicManager.LIZ, musicPanel, new C0PQQ() { // from class: X.0PSS
                        @Override // X.InterfaceC271070Ad4
                        public final void LIZ(MusicPanel musicPanel2, int i, String str) throws JSONException {
                            this.LIZ.gi(musicPanel);
                        }

                        @Override // X.InterfaceC271070Ad4
                        public final void LIZIZ(MusicPanel musicPanel2, String str, String str2) throws JSONException {
                            this.LIZ.gi(musicPanel);
                        }
                    }, false, null, false, 28);
                    return;
                }
            }
            gi(musicPanel);
        }
    }

    @Override // X.InterfaceC650470PWo
    public final void s8(long j) {
        C0PVZ curState;
        KtvListenerLyricTimer ktvListenerLyricTimer;
        if (this.S.Fl1()) {
            LyricComponentListenerPresenter lyricComponentListenerPresenter = this.q;
            if (lyricComponentListenerPresenter != null) {
                lyricComponentListenerPresenter.LIZIZ();
                return;
            }
            return;
        }
        KtvListenerLyricPresenter ktvListenerLyricPresenter = this.w;
        if (ktvListenerLyricPresenter != null) {
            ktvListenerLyricPresenter.LJFF(j);
        }
        LyricComponentListenerPresenter lyricComponentListenerPresenter2 = this.q;
        if (lyricComponentListenerPresenter2 != null) {
            lyricComponentListenerPresenter2.LJFF.LIZ(j);
        }
        C0PYJ c0pyj = this.u1;
        if (c0pyj != null && (ktvListenerLyricTimer = c0pyj.d.h) != null) {
            ktvListenerLyricTimer.LJ = true;
        }
        InterfaceC649360PSh interfaceC649360PSh = this.n;
        if (interfaceC649360PSh != null) {
            curState = interfaceC649360PSh.getCurState();
        } else {
            curState = null;
        }
        if ((curState instanceof C0PWB) && this.R) {
            this.R = false;
            this.U.getClass();
        } else {
            this.U.getClass();
        }
    }

    public final void zh(boolean z) {
        KtvComponentMidiView ktvComponentMidiView;
        KtvComponentMidiView ktvComponentMidiView2;
        if (Ih()) {
            ALogger.i("KtvComponentUIWidget", "handleScoreOpenForNewStyle dismiss lyrics and midi");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleScoreOpenForNewStyle ");
        sb.append(z);
        C661500PqL.LIZIZ("KtvComponentUIWidget", StringBuilderCache.release(sb));
        if (z) {
            C650350PWc c650350PWc = this.U;
            if (c650350PWc != null && (ktvComponentMidiView2 = c650350PWc.LJIIJJI) != null) {
                ktvComponentMidiView2.setVisibility(0);
            }
            wh();
            return;
        }
        C650350PWc c650350PWc2 = this.U;
        if (c650350PWc2 == null || (ktvComponentMidiView = c650350PWc2.LJIIJJI) == null) {
            return;
        }
        ktvComponentMidiView.setVisibility(8);
    }

    public final void Jg(MusicPanel musicPanel) {
        boolean z;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        MutableLiveData<Boolean> mutableLiveData2;
        Boolean value2;
        String strLJIJJLI;
        boolean z2 = true;
        if (KtvSettingHelper.LJFF().getKtvScoreEnabled() != 1) {
            return;
        }
        if (Ih()) {
            ALogger.i("KtvComponentUIWidget", "checkScoreSwitchState dismiss lyrics and midi");
            return;
        }
        KtvMusic music = musicPanel.getMusic();
        if (music != null && (strLJIJJLI = music.LJIJJLI()) != null && strLJIJJLI.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        C0PWW c0pww = this.f6723t;
        if (c0pww != null && (mutableLiveData2 = c0pww.n) != null && (value2 = mutableLiveData2.getValue()) != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C0PWW c0pww2 = this.f6723t;
        if (c0pww2 != null && (mutableLiveData = c0pww2.p) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue2 = value.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (((zBooleanValue && Kg()) || zBooleanValue2) && z) {
            C0PSP.e.getClass();
            if (C0PSQ.LJ()) {
                KtvComponentMidiView ktvComponentMidiView = this.U.LJIIJJI;
                if (ktvComponentMidiView != null) {
                    ktvComponentMidiView.setVisibility(0);
                }
            } else {
                KtvMidiView ktvMidiView = this.U.LJIIJ;
                if (ktvMidiView != null) {
                    ktvMidiView.setVisibility(0);
                }
            }
        } else {
            KtvMidiView ktvMidiView2 = this.U.LJIIJ;
            if (ktvMidiView2 != null) {
                ktvMidiView2.setVisibility(8);
            }
            KtvComponentMidiView ktvComponentMidiView2 = this.U.LJIIJJI;
            if (ktvComponentMidiView2 != null) {
                ktvComponentMidiView2.setVisibility(8);
            }
        }
        if (Kg()) {
            if (!zBooleanValue || !z) {
                z2 = false;
            }
            Oh(z2);
        }
    }

    public final void Yh(float f) {
        C0PVZ curState;
        InterfaceC649360PSh interfaceC649360PSh = this.n;
        if (interfaceC649360PSh != null) {
            curState = interfaceC649360PSh.getCurState();
        } else {
            curState = null;
        }
        if (!(curState instanceof C0PW9)) {
            return;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentUIWidget");
        sb.append(" :");
        sb.append("showScore");
        sb.append(", invoke class :");
        sb.append(KtvComponentUIWidget.class.getSimpleName());
        ALogger.e(strLIZIZ, StringBuilderCache.release(sb));
        TextView textView = this.U.LJIIIIZZ;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (f == 100.0f) {
            TextView textView2 = this.U.LJIIIIZZ;
            if (textView2 != null) {
                textView2.setText("100");
            }
        } else {
            TextView textView3 = this.U.LJIIIIZZ;
            if (textView3 != null) {
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView3.setText(str);
            }
        }
        ImageView imageView = this.U.LJII;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        C0PWZ c0pwz = this.u;
        if (c0pwz != null) {
            c0pwz.LJIIIIZZ((int) f);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        LiveMode value;
        Handler handlerLIZIZ;
        InterfaceC1702306eo<LiveMode> liveMode;
        Integer num;
        KVData kVData = (KVData) obj;
        if (this.H) {
            Integer numValueOf = null;
            if (kVData != null && (key = kVData.getKey()) != null) {
                int iHashCode = key.hashCode();
                if (iHashCode != -1381247050) {
                    if (iHashCode == 1723882771 && key.equals("data_ksong_unread_count") && (num = (Integer) kVData.getData()) != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue != 0) {
                            View view = this.U.LJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119f26));
                            sb.append(' ');
                            sb.append(iIntValue);
                            sb.append(' ');
                            LiveAccessibilityHelper.LIZIZ(view, StringBuilderCache.release(sb), true);
                            return;
                        }
                        LiveAccessibilityHelper.LIZIZ(this.U.LJ, C1621630sBy.LJJIII(R.string.__res_0x7f119f26), true);
                        return;
                    }
                    return;
                }
                if (!key.equals("data_promotion_right_card_container_show") || (bool = (Boolean) kVData.getData()) == null) {
                    return;
                }
                bool.booleanValue();
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (liveMode = interfaceC1591810rPsLJIIJ.getLiveMode()) != null) {
                    value = liveMode.getValue();
                } else {
                    value = null;
                }
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    numValueOf = Integer.valueOf(iInteractService.getCurrentScene());
                }
                if (C270760AcZ.LJIIIIZZ() || value != LiveMode.VIDEO || numValueOf == null || numValueOf.intValue() != 0 || (handlerLIZIZ = GlobalHandler.LIZIZ()) == null) {
                    return;
                }
                handlerLIZIZ.postDelayed(new Runnable() { // from class: X.0PWd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean zLIZ;
                        InterfaceC652690Pc8 interfaceC652690Pc8CardRecorder;
                        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c39) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c4a);
                        KtvComponentUIWidget ktvComponentUIWidget = this.a;
                        DataCenter dataCenter = ktvComponentUIWidget.dataCenter;
                        ktvComponentUIWidget.getClass();
                        IMiddlewareMsgWindowService iMiddlewareMsgWindowService = (IMiddlewareMsgWindowService) ServiceManager.getService(IMiddlewareMsgWindowService.class);
                        if (iMiddlewareMsgWindowService != null && (interfaceC652690Pc8CardRecorder = iMiddlewareMsgWindowService.cardRecorder()) != null) {
                            zLIZ = interfaceC652690Pc8CardRecorder.LIZ(dataCenter, MsgWindowPosition.TOP_RIGHT);
                        } else {
                            zLIZ = false;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onChange isAnyCardShowing: ");
                        sb2.append(zLIZ);
                        ALogger.i("KtvComponentUIWidget", StringBuilderCache.release(sb2));
                        if (zLIZ) {
                            KtvComponentUIWidget ktvComponentUIWidget2 = this.a;
                            if (ktvComponentUIWidget2.W != iLJIIIIZZ) {
                                ktvComponentUIWidget2.W = iLJIIIIZZ;
                                if (ktvComponentUIWidget2.containerView != null) {
                                    ktvComponentUIWidget2.Sh(ktvComponentUIWidget2.vh());
                                }
                            }
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ah(com.bytedance.android.livesdk.message.model.MusicPanel r9) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.Ah(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e7 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lh(com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r14) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.Lh(com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    @Override // X.C0PXP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ad(X.C650240PVr r8) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.ad(X.0PVr):void");
    }

    public final void Qh(String str, JSONObject jSONObject) {
        InterfaceC271200AdH commonService;
        InterfaceC639450Ovs liveStream;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream2;
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            InterfaceC1591810rPs interfaceC1591810rPsLJIIL = C309360Bxj.LJIIL(this, dataCenter);
            if (interfaceC1591810rPsLJIIL != null && (liveStream2 = interfaceC1591810rPsLJIIL.getLiveStream()) != null) {
                liveStream = liveStream2.getValue();
            } else {
                return;
            }
        } else {
            this.z.getClass();
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService == null || (commonService = iInteractService.getCommonService()) == null) {
                return;
            } else {
                liveStream = commonService.getLiveStream();
            }
        }
        if (liveStream != null) {
            new C650070PVa(liveStream, null).LIZ(str, jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Xh(com.bytedance.android.livesdk.message.model.MusicPanel r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L7a
            java.lang.String r0 = r7.getTitle()
        L7:
            r4 = 1
            if (r0 == 0) goto L10
            int r0 = r0.length()
            if (r0 != 0) goto L46
        L10:
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            boolean r0 = X.C269530Aaa.LIZLLL()
            if (r0 == 0) goto L73
            X.0Buv r0 = X.C269530Aaa.LIZIZ()
            if (r0 == 0) goto L70
            java.util.List r0 = r0.Zk1()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.livesdk.message.model.MusicPanel r3 = (com.bytedance.android.livesdk.message.model.MusicPanel) r3
            if (r3 == 0) goto L71
            long r0 = r3.getMusicId()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L35:
            if (r7 == 0) goto L3f
            long r0 = r7.getMusicId()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L3f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r0 == 0) goto L46
            r7 = r3
        L46:
            boolean r0 = r6.h
            if (r0 != 0) goto L6f
            if (r7 == 0) goto L6f
            java.lang.String r0 = r7.getTitle()
            if (r0 == 0) goto L6f
            int r0 = r0.length()
            if (r0 <= 0) goto L6f
            r6.h = r4
            r6.Bh()
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager r4 = r6.V
            com.bytedance.android.livesdk.message.model.KtvMusic r3 = r7.getMusic()
            kotlin.jvm.internal.ALambdaS289S0300000_15 r2 = new kotlin.jvm.internal.ALambdaS289S0300000_15
            r0 = 18
            r2.<init>(r6, r8, r7, r0)
            r0 = 5000(0x1388, double:2.4703E-320)
            r4.LJ(r3, r0, r2)
        L6f:
            return
        L70:
            r3 = r5
        L71:
            r2 = r5
            goto L35
        L73:
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r6.S
            com.bytedance.android.livesdk.message.model.MusicPanel r7 = X.C269950AbG.LIZ(r0)
            goto L46
        L7a:
            r0 = r5
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget.Xh(com.bytedance.android.livesdk.message.model.MusicPanel, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0PSR] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0PWX] */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0PNt] */
    /* JADX WARN: Type inference failed for: r0v51, types: [com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$mKtvCoreListener$1] */
    public KtvComponentUIWidget(Function1 function1, String str, Function0 function0) {
        int iLJIL;
        int iLJIIIIZZ;
        KtvSeiProcessor value;
        this.d = function0;
        this.e = function1;
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(178));
        ReadOnlyProperty readOnlyProperty = C668970Q5s.LJLLLL;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        boolean zBooleanValue = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[92])).booleanValue();
        this.s = zBooleanValue;
        this.x = new CompositeDisposable();
        this.z = new C0PR6(str, this);
        this.E = ((Number) C668970Q5s.LJLLLLLL.getValue(null, kPropertyArr[93])).intValue();
        this.F = C668970Q5s.LJJIIZ();
        this.G = C668970Q5s.LJJIJIIJI();
        this.H = ((Boolean) C668970Q5s.LJJLIIIIJ.getValue(null, kPropertyArr[58])).booleanValue();
        this.f6718J = -1;
        this.L = C0Q6W.LJJLI();
        this.N = !zBooleanValue;
        this.P = new C650340PWb(this);
        this.Q = new InterfaceC661600PqV() { // from class: X.0PSR
            @Override // X.InterfaceC661600PqV
            public final boolean LIZJ() {
                C0PSP.e.getClass();
                if (C0PSQ.LIZJ() != 1) {
                    KtvContext.L1.getClass();
                    if (!C0PWP.LJI().Fl1()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZ() {
                C0PSP.e.getClass();
                if (C0PSQ.LIZJ() != 1 && C0PSQ.LIZJ() != 3) {
                    KtvContext.L1.getClass();
                    if (!C0PWP.LJI().Fl1()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZIZ() {
                C0PSP.e.getClass();
                if (C0PSQ.LIZJ() != 1 && C0PSQ.LIZJ() != 2) {
                    KtvContext.L1.getClass();
                    if (!C0PWP.LJI().Fl1()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZLLL() {
                C0PSP.e.getClass();
                if (C0PSQ.LIZJ() != 1 && C0PSQ.LIZJ() != 3) {
                    KtvContext.L1.getClass();
                    if (!C0PWP.LJI().Fl1()) {
                        return false;
                    }
                }
                return true;
            }
        };
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        this.S = ktvContextLJI;
        this.U = new C650350PWc();
        this.V = new KtvComponentMusicReportInfoManager();
        this.W = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c39);
        C650320PVz c650320PVz = new C650320PVz(ktvContextLJI);
        this.f6721Y = c650320PVz;
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 428));
        this.H0 = new AObjectS153S0100000_15(this, 159);
        if (DigHoleScreenUtil.LIZIZ(getContext(), true, true)) {
            iLJIL = C1621630sBy.LJIL() - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da7);
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c51);
        } else {
            iLJIL = (C1621630sBy.LJIL() - C1621630sBy.LJJII()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da7);
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c51);
        }
        int i = iLJIL - iLJIIIIZZ;
        C0PSP.e.getClass();
        this.f6720X = C0PSQ.LJ() ? i - (C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c2f) + C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c37)) : i;
        if (C270760AcZ.LJIIIIZZ()) {
            this.u = new AnchorKtvComponentStrategy();
        } else {
            this.u = new AudienceKtvComponentStrategy();
        }
        C0PWZ c0pwz = this.u;
        if (c0pwz != null) {
            c0pwz.LJFF(function1);
        }
        C0PWZ c0pwz2 = this.u;
        if (c0pwz2 != null) {
            this.A = new C270390Aby(c0pwz2);
        }
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1 = ktvContextLJI.Cl1();
        if (interfaceC1702306eoCl1 != null && (value = interfaceC1702306eoCl1.getValue()) != null) {
            value.LIZJ(c650320PVz, 5.0f);
        }
        this.L0 = new View.OnTouchListener() { // from class: X.0PWX
            public float a;
            public float b;

            /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
            
                if (r0 != 3) goto L8;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
                /*
                    Method dump skipped, instructions count: 267
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0PWX.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        };
        this.P0 = new C310010Bym<ILinkPlayerInfoBridge>() { // from class: X.0PNt
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0CAI
            public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null) {
                    this.a.Lh(linkUserInfoCenter);
                }
            }
        };
        this.V0 = new LiveNetworkBroadcastReceiver();
        this.b1 = C650030PUw.LIZ;
        this.g1 = new C649690PTo() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$mKtvCoreListener$1
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LJ(long j) {
                int curShowIndex;
                C652110PbC c652110PbCLJFF;
                C652160PbH c652160PbH;
                MutableLiveData<Boolean> mutableLiveData;
                KtvComponentMidiViewModel ktvComponentMidiViewModel;
                KtvComponentCountDownView ktvComponentCountDownView;
                if (this.LIZ.S.Fl1()) {
                    C0PYI c0pyi = this.LIZ.v;
                    if (c0pyi != null && j - c0pyi.b >= c0pyi.c) {
                        C0PYO c0pyo = c0pyi.a;
                        long j2 = 0;
                        if (j >= 0) {
                            j2 = j;
                        }
                        c0pyo.renderLyricsByPlayTime(j2);
                        c0pyi.b = j;
                        KtvComponentCountDownView ktvComponentCountDownView2 = c0pyi.e;
                        if (ktvComponentCountDownView2 != null) {
                            ktvComponentCountDownView2.LIZ(j);
                        }
                    }
                    KtvComponentUIWidget ktvComponentUIWidget = this.LIZ;
                    if (ktvComponentUIWidget.N && (ktvComponentCountDownView = ktvComponentUIWidget.U.LJIILJJIL) != null) {
                        ktvComponentCountDownView.LIZ(j);
                    }
                    C0PYR c0pyr = this.LIZ.T;
                    if (c0pyr != null) {
                        c0pyr.LJI(j);
                    }
                    KtvComponentUIWidget ktvComponentUIWidget2 = this.LIZ;
                    if (ktvComponentUIWidget2.N) {
                        ktvComponentUIWidget2.P.LIZ(j);
                    }
                    KtvComponentUIWidget ktvComponentUIWidget3 = this.LIZ;
                    KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2 = ktvComponentUIWidget3.U.LIZIZ;
                    if (ktvSingAndListenerLyricViewV2 != null) {
                        curShowIndex = ktvSingAndListenerLyricViewV2.getCurShowIndex();
                    } else {
                        C0PYR c0pyr2 = ktvComponentUIWidget3.T;
                        if (c0pyr2 != null && (c652110PbCLJFF = c0pyr2.LJFF()) != null && (c652160PbH = c652110PbCLJFF.LJIIIZ) != null) {
                            curShowIndex = c652160PbH.LIZ;
                        } else {
                            curShowIndex = 0;
                        }
                    }
                    InterfaceC649820PUb interfaceC649820PUb = this.LIZ.o;
                    if (interfaceC649820PUb != null) {
                        interfaceC649820PUb.B60(curShowIndex);
                    }
                    C0PWW c0pww = this.LIZ.f6723t;
                    if (c0pww != null && (mutableLiveData = c0pww.n) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (ktvComponentMidiViewModel = this.LIZ.f6719O) != null) {
                        ktvComponentMidiViewModel.il1(Long.valueOf(j));
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0152  */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r14) {
                /*
                    Method dump skipped, instructions count: 1088
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$mKtvCoreListener$1.LIZ(X.0ZfY):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x02da  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x030c  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0124  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0144  */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(X.C0PVZ r19, X.C0PVV r20) {
                /*
                    Method dump skipped, instructions count: 927
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget$mKtvCoreListener$1.LIZLLL(X.0PVZ, X.0PVV):void");
            }
        };
        this.y1 = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 429));
    }

    public final void Wh(Integer num, String enterFrom, String str) {
        String str2;
        InterfaceC659110PmU interfaceC659110PmU;
        InterfaceC1702506eq interfaceC1702506eq;
        KSongOrderSongDialog kSongOrderSongDialog;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (this.context == null) {
            return;
        }
        this.z.LIZJ = enterFrom;
        Dh();
        C315160CGx.LJ();
        KtvComponentOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ != null) {
            interfaceC655010PfsLIZ.yY(new C270770Aca(enterFrom, new WeakReference(this.context)));
        }
        if (Intrinsics.areEqual(enterFrom, "sing_song")) {
            str2 = "component_btn_click";
        } else {
            str2 = "other";
        }
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("KSongOrderSongDialog");
        if ((fragmentFindFragmentByTag instanceof KSongOrderSongDialog) && (kSongOrderSongDialog = (KSongOrderSongDialog) fragmentFindFragmentByTag) != null && this.f6722m != null) {
            if (!kSongOrderSongDialog.isAdded()) {
                kSongOrderSongDialog.showNow(supportFragmentManager, "KSongOrderSongDialog");
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJJ(str2, true);
                return;
            } else {
                kSongOrderSongDialog.getFirstLevelTabManager().LIZLLL(num, str);
                kSongOrderSongDialog.getFirstLevelTabManager().LIZ(FirstLevelTab.OrderSongTab.getValue(), "");
                InterfaceC655010Pfs interfaceC655010PfsLIZ2 = KtvComponentOrderSongDataContext.Companion.LIZ();
                if (interfaceC655010PfsLIZ2 != null) {
                    interfaceC655010PfsLIZ2.Jw();
                }
                kSongOrderSongDialog.showDialog(false, str2);
                return;
            }
        }
        KSongOrderSongUtilKt.LIZIZ(this.context, CloseOrderSongDialogSource.AUTO);
        C0PT0 c0pt0 = KSongOrderSongDialog.Companion;
        InterfaceC655010Pfs interfaceC655010PfsLIZ3 = KtvComponentOrderSongDataContext.Companion.LIZ();
        Context context2 = this.context;
        InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvComponentOrderSongDataContext.Companion.LIZIZ();
        InterfaceC655600Pgp interfaceC655600PgpLIZJ = KtvComponentOrderSongDataContext.Companion.LIZJ();
        InterfaceC655010Pfs interfaceC655010PfsLIZ4 = KtvComponentOrderSongDataContext.Companion.LIZ();
        KtvComponentOrderSongDataContext ktvComponentOrderSongDataContextLIZLLL = KtvComponentOrderSongDataContext.Companion.LIZLLL();
        if (ktvComponentOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvComponentOrderSongDataContextLIZLLL.e.LIZ(ktvComponentOrderSongDataContextLIZLLL, KtvComponentOrderSongDataContext.g[3])) != null) {
            interfaceC659110PmU = (InterfaceC659110PmU) interfaceC1702506eq.getValue();
        } else {
            interfaceC659110PmU = null;
        }
        KtvComponentFirstLevelTabManager ktvComponentFirstLevelTabManager = new KtvComponentFirstLevelTabManager(num, str, context2, interfaceC271390AdaLIZIZ, interfaceC655600PgpLIZJ, interfaceC655010PfsLIZ4, interfaceC659110PmU);
        ktvComponentFirstLevelTabManager.LJIILLIIL();
        KSongOrderSongDialog kSongOrderSongDialogLIZ = C0PT0.LIZ(c0pt0, interfaceC655010PfsLIZ3, ktvComponentFirstLevelTabManager, null, 12);
        kSongOrderSongDialogLIZ.setOnDismissListener(new ADListenerS425S0200000_6(this, kSongOrderSongDialogLIZ, 1));
        Context context3 = this.context;
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager2 = ((FragmentActivity) context3).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
        kSongOrderSongDialogLIZ.showNow(supportFragmentManager2, "KSongOrderSongDialog");
        C0PRG.LIZIZ.getClass();
        C0PRG.LJJJ(str2, true);
        this.f6722m = kSongOrderSongDialogLIZ;
    }
}
