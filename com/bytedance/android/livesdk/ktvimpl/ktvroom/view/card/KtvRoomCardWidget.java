package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card;

import X.AbstractC1443570nYm;
import X.AnonymousClass0775;
import X.AnonymousClass0776;
import X.C0C62;
import X.C0C7H;
import X.C0C8C;
import X.C0C8G;
import X.C0CLA;
import X.C0PR3;
import X.C0PRG;
import X.C0PT0;
import X.C0PV5;
import X.C0PWP;
import X.C1627510sLS;
import X.C1673506aA;
import X.C183P;
import X.C183Q;
import X.C269190Aa2;
import X.C269760Aax;
import X.C269880Ab9;
import X.C269920AbD;
import X.C270280Abn;
import X.C270760AcZ;
import X.C270770Aca;
import X.C270790Acc;
import X.C271360AdX;
import X.C291160BMp;
import X.C291170BMq;
import X.C309360Bxj;
import X.C313670CBe;
import X.C315090CGq;
import X.C315160CGx;
import X.C648950PQs;
import X.C649390PSk;
import X.C649770PTw;
import X.C649840PUd;
import X.C650020PUv;
import X.C650040PUx;
import X.C651350PZy;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC270250Abk;
import X.InterfaceC271390Ada;
import X.InterfaceC313400CAd;
import X.InterfaceC639450Ovs;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC659110PmU;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongHandler;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.viewmodel.KtvModeOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS418S0000000_5;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomCardWidget extends C0PR3 {
    public static final TokenCert s = TokenCert.Companion.with("bpea-ktvroomcardwidget_get_network_type");
    public final C0PV5 d;
    public final C0C8C e;
    public Pair<? extends C1627510sLS, ? extends Disposable> f;
    public Pair<? extends C1627510sLS, ? extends Disposable> g;
    public KSongOrderSongDialog h;
    public InterfaceC649360PSh i;
    public InterfaceC649820PUb j;
    public final C315090CGq k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final LiveNetworkBroadcastReceiver f6748m;
    public final C650020PUv n;
    public final BusinessDegradeStrategy o;
    public final BusinessDegradeStrategy p;
    public final CompositeDisposable q;
    public final C649840PUd r;

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        InterfaceC649820PUb interfaceC649820PUb = this.j;
        if (interfaceC649820PUb != null) {
            interfaceC649820PUb.onPageResume();
        }
        Lg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        InterfaceC649820PUb interfaceC649820PUb = this.j;
        if (interfaceC649820PUb != null) {
            interfaceC649820PUb.LLJ();
        }
    }

    public final void Lg() {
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

    public final void Jg() {
        ViewModel viewModel;
        InterfaceC1702506eq interfaceC1702506eq;
        KtvModeOrderSongDataContext.f.getClass();
        if (KtvModeOrderSongDataContext.Companion.LIZLLL() == null) {
            Pair<? extends C1627510sLS, ? extends Disposable> pairLIZ = C183P.LIZ(KtvRoomCardWidget$initKSongOrderSongDataContextIfNeed$1.INSTANCE);
            this.g = pairLIZ;
            KtvModeOrderSongDataContext ktvModeOrderSongDataContext = null;
            if (pairLIZ != null) {
                viewModel = (C1627510sLS) pairLIZ.getFirst();
            } else {
                viewModel = null;
            }
            if ((viewModel instanceof KtvModeOrderSongDataContext) && (ktvModeOrderSongDataContext = (KtvModeOrderSongDataContext) viewModel) != null) {
                C183Q.LIZ(KtvRoomCardWidget$initKSongOrderSongDataContextIfNeed$2.INSTANCE, ktvModeOrderSongDataContext);
            }
            KSongOrderSongHandler kSongOrderSongHandler = new KSongOrderSongHandler();
            if (ktvModeOrderSongDataContext != null) {
                InterfaceC1702506eq interfaceC1702506eq2 = (InterfaceC1702506eq) ktvModeOrderSongDataContext.b.LIZ(ktvModeOrderSongDataContext, KtvModeOrderSongDataContext.g[0]);
                if (interfaceC1702506eq2 != null) {
                    interfaceC1702506eq2.LIZLLL(C291170BMq.LIZ(this, kSongOrderSongHandler));
                }
                InterfaceC1702506eq interfaceC1702506eq3 = (InterfaceC1702506eq) ktvModeOrderSongDataContext.d.LIZ(ktvModeOrderSongDataContext, KtvModeOrderSongDataContext.g[2]);
                if (interfaceC1702506eq3 != null) {
                    interfaceC1702506eq3.LIZLLL(C291160BMp.LIZ(this, kSongOrderSongHandler));
                }
                InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk1 = ktvModeOrderSongDataContext.Zk1();
                if (interfaceC1702406epZk1 != null) {
                    InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvModeOrderSongDataContext.Companion.LIZIZ();
                    InterfaceC655600Pgp interfaceC655600PgpLIZJ = KtvModeOrderSongDataContext.Companion.LIZJ();
                    int i = C648950PQs.g;
                    InterfaceC655010Pfs interfaceC655010Pfs = (InterfaceC655010Pfs) new ViewModelProvider(this, new C649770PTw(interfaceC271390AdaLIZIZ, interfaceC655600PgpLIZJ, C269920AbD.LIZ())).get(KtvModeOrderSongViewModel.class);
                    interfaceC655010Pfs.initData();
                    interfaceC1702406epZk1.LIZLLL(interfaceC655010Pfs);
                }
            }
            kSongOrderSongHandler.LIZ = KtvModeOrderSongDataContext.Companion.LIZ();
            kSongOrderSongHandler.LIZIZ = KtvModeOrderSongDataContext.Companion.LIZIZ();
            if (ktvModeOrderSongDataContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvModeOrderSongDataContext.e.LIZ(ktvModeOrderSongDataContext, KtvModeOrderSongDataContext.g[3])) != null) {
                interfaceC1702506eq.LIZLLL(C269760Aax.LIZ(this));
            }
        }
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyJl1;
        Disposable second;
        Disposable second2;
        InterfaceC1162704Zy<AnonymousClass0775> interfaceC1162704ZyEl1;
        AnonymousClass0775 value;
        KSongOrderSongUtilKt.LIZIZ(this.context, CloseOrderSongDialogSource.BUSINESS_WIDGET_DESTROY);
        this.h = null;
        C0C7H.LJIIJ().LJIIIZ((InterfaceC1698806eF) this.l.getValue());
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyEl1 = ktvContextLJI.El1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            for (AnonymousClass0776 anonymousClass0776 : value.LIZ.values()) {
                Intrinsics.checkNotNullExpressionValue(anonymousClass0776, "next(...)");
                anonymousClass0776.onClose();
            }
        }
        Pair<? extends C1627510sLS, ? extends Disposable> pair = this.f;
        if (pair != null && (second2 = pair.getSecond()) != null && !second2.isDisposed()) {
            second2.dispose();
            this.f = null;
        }
        Pair<? extends C1627510sLS, ? extends Disposable> pair2 = this.g;
        if (pair2 != null && (second = pair2.getSecond()) != null && !second.isDisposed()) {
            second.dispose();
            this.g = null;
        }
        this.q.clear();
        BusinessDegradeStrategy.Companion.setCurLevel(0);
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).resetBusinessDegradeStrategy(9, null);
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LIZLLL();
        Lazy<KtvMusicControlManager> lazy2 = KtvMusicControlManager.LIZLLL;
        C270280Abn.LIZ().LJ();
        Lazy lazy3 = KtvCommonSettingHelper.LIZ;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI2 = C0PWP.LJI();
        if (ktvContextLJI2 != null && (interfaceC1162704ZyJl1 = ktvContextLJI2.jl1()) != null) {
            interfaceC1162704ZyJl1.setValue(0);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.f6748m.removeChangeListener(this.n);
        this.f6748m.unBind();
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            if (DataCenterMiddlewareExKt.middlewareRoom(dataCenter).isLiveTypeAudio()) {
                ALogger.i("ttlive_link", "intercept show pk toolbar when unload ktv");
            } else {
                C1673506aA.LJFF().LIZ(ToolbarButton.PK.extended());
            }
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<String> interfaceC1162204ZtLJJIIJZLJL;
        String value;
        InterfaceC1162704Zy<Pair<Integer, String>> interfaceC1162704ZyLJJII;
        Pair<Integer, String> value2;
        String strLJIIIZ;
        InterfaceC1162704Zy<Pair<Integer, String>> interfaceC1162704ZyLJJII2;
        Observable<AbstractC1443570nYm<Pair<Integer, String>>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162204Zt<InterfaceC270250Abk> interfaceC1162204ZtUl1;
        InterfaceC1702406ep<KtvGroupViewModel> interfaceC1702406epZk1;
        InterfaceC649360PSh value3;
        InterfaceC649820PUb value4;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC639450Ovs value5;
        InterfaceC1162304Zu interfaceC1162304ZuEl1;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        super.onCreate();
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LJIIIZ();
        Lg();
        Jg();
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(dataCenter, 0L);
            if (roomDataContext != null && (liveStream = roomDataContext.getLiveStream()) != null) {
                value5 = liveStream.getValue();
            } else {
                value5 = null;
            }
            this.k.LJ = value5;
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1162304ZuEl1 = ktvContextLJI.El1()) != null) {
                interfaceC1162304ZuEl1.setValue(this.dataCenter.get("live_stream_info_sender_manager", (String) null));
            }
        }
        Kg(this.k.LJIIIIZZ(C270760AcZ.LJIIIIZZ()));
        C0C7H.LJIIJ().LJI((InterfaceC1698806eF) this.l.getValue());
        if (((Boolean) C668970Q5s.LLLZI.getValue(null, C668970Q5s.LIZ[212])).booleanValue() && !C270760AcZ.LJIIIIZZ()) {
            Lazy lazy = KtvSettingHelper.LIZ;
            C0C8C c0c8c = this.e;
            if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
                interfaceC313400CAdMw.LJIJJ(new C0CLA() { // from class: X.0PPH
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
                            InterfaceC639450Ovs liveStream2 = null;
                            if ((client instanceof C0CDJ) && (c0cdj = (C0CDJ) client) != null) {
                                liveStream2 = c0cdj.getLiveStream();
                            }
                            this.a.Kg(liveStream2);
                        }
                    }
                }, false);
            }
        }
        if (C313670CBe.LJFF(this) != null) {
            Lazy lazy2 = KtvCommonSettingHelper.LIZ;
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI2 = C0PWP.LJI();
            if (ktvContextLJI2 != null && (interfaceC1162704ZyOl1 = ktvContextLJI2.ol1()) != null) {
                value3 = interfaceC1162704ZyOl1.getValue();
            } else {
                value3 = null;
            }
            this.i = value3;
            KtvContext ktvContextLJI3 = C0PWP.LJI();
            if (ktvContextLJI3 != null && (interfaceC1162704ZyVl1 = ktvContextLJI3.vl1()) != null) {
                value4 = interfaceC1162704ZyVl1.getValue();
            } else {
                value4 = null;
            }
            this.j = value4;
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).setKtvCoreViewModel(this.i);
        }
        KtvContext.L1.getClass();
        Disposable disposableSubscribe = C0PWP.LJI().zl1().onEvent().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 594), 265));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.q);
        }
        Lazy lazy3 = KtvCommonSettingHelper.LIZ;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1702406epZk1 = c650040PUxLIZ.Zk1()) != null) {
            interfaceC1702406epZk1.LIZJ(new ALambdaS836S0100000_5(this, 12));
        }
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            C1673506aA.LJFF().LJ(ToolbarButton.PK.extended());
        }
        InterfaceC649360PSh interfaceC649360PSh = this.i;
        InterfaceC649820PUb interfaceC649820PUb = this.j;
        KtvContext ktvContextLJI4 = C0PWP.LJI();
        if (interfaceC649360PSh != null && interfaceC649820PUb != null && ktvContextLJI4 != null) {
            KtvModeOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                interfaceC655010PfsLIZ.if0(true);
            }
            InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvModeOrderSongDataContext.Companion.LIZIZ();
            if (interfaceC271390AdaLIZIZ != null) {
                interfaceC271390AdaLIZIZ.sj0(this, new AObjectS153S0100000_15(this, 165));
            }
        }
        this.f6748m.bind(this.context, s);
        this.f6748m.addChangeListener(this.n, s);
        KtvContext ktvContextLJI5 = C0PWP.LJI();
        if (ktvContextLJI5 != null && (interfaceC1162204ZtUl1 = ktvContextLJI5.ul1()) != null) {
            interfaceC1162204ZtUl1.setValue(new C270790Acc());
        }
        InterfaceC649820PUb interfaceC649820PUb2 = this.j;
        if (interfaceC649820PUb2 != null) {
            interfaceC649820PUb2.onPageCreate();
        }
        if (DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false)) {
            C1673506aA.LJFF().LJ(ToolbarButton.PK.extended());
        }
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && (interfaceC1162704ZyLJJII2 = c0c62LJI.LJJII()) != null && (observableOnValueChanged = interfaceC1162704ZyLJJII2.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS889S0100000_5(this, 189), 265));
        }
        C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
        if (c0c62LJI2 != null && (interfaceC1162704ZyLJJII = c0c62LJI2.LJJII()) != null && (value2 = interfaceC1162704ZyLJJII.getValue()) != null && !TextUtils.isEmpty(value2.getSecond())) {
            C0C62 c0c62LJI3 = C309360Bxj.LJI(this);
            if (c0c62LJI3 == null || (strLJIIIZ = c0c62LJI3.LJIIIZ()) == null) {
                strLJIIIZ = "ktv_convenient";
            }
            th(strLJIIIZ, value2.getFirst(), value2.getSecond(), false);
        }
        C0C62 c0c62LJI4 = C309360Bxj.LJI(this);
        if (c0c62LJI4 != null && (interfaceC1162204ZtLJJIIJZLJL = c0c62LJI4.LJJIIJZLJL()) != null && (value = interfaceC1162204ZtLJJIIJZLJL.getValue()) != null && !TextUtils.isEmpty(value)) {
            th("ktv_convenient", null, null, false);
        }
        if (!C270760AcZ.LJIIIIZZ()) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy(this.o);
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy(this.p);
        }
    }

    public final void Kg(InterfaceC639450Ovs interfaceC639450Ovs) {
        Disposable second;
        Pair<? extends C1627510sLS, ? extends Disposable> pair = this.f;
        if (pair != null && (second = pair.getSecond()) != null && !second.isDisposed()) {
            second.dispose();
            this.f = null;
        }
        this.f = KSongTuningPanelHelperKt.LIZIZ(true, interfaceC639450Ovs, new WeakReference(this.context));
    }

    public KtvRoomCardWidget(C0PV5 dataEntityProxy, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(dataEntityProxy, "dataEntityProxy");
        this.d = dataEntityProxy;
        this.e = c0c8c;
        ALogger.d("KtvRoomCardWidget", "init KtvRoomCardWidget");
        this.k = new C315090CGq(c0c8c);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 440));
        this.f6748m = new LiveNetworkBroadcastReceiver();
        this.n = C650020PUv.LIZ;
        BusinessDegradeStrategy.Companion companion = BusinessDegradeStrategy.Companion;
        BusinessDegradeStrategy degradeStrategy = companion.getDegradeStrategy("ktv_linkmic_warning");
        BusinessDegradeStrategy businessDegradeStrategy = null;
        if (degradeStrategy != null) {
            degradeStrategy.addDegradeCb(AFLambdaS418S0000000_5.get$arr$(2));
        } else {
            degradeStrategy = null;
        }
        this.o = degradeStrategy;
        BusinessDegradeStrategy degradeStrategy2 = companion.getDegradeStrategy("ktv_singing_alert");
        if (degradeStrategy2 != null) {
            degradeStrategy2.addDegradeCb(new ALambdaS952S0100000_15(this, 40));
            businessDegradeStrategy = degradeStrategy2;
        }
        this.p = businessDegradeStrategy;
        this.q = new CompositeDisposable();
        this.r = new C649840PUd(this);
    }

    public final void th(String str, final Integer num, final String str2, boolean z) {
        InterfaceC649050PRc value;
        String str3;
        KSongOrderSongDialog kSongOrderSongDialog;
        InterfaceC649820PUb value2;
        C315090CGq c315090CGq;
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyTl1 = ktvContextLJI.tl1()) != null) {
            value = interfaceC1162704ZyTl1.getValue();
        } else {
            value = null;
        }
        if ((value instanceof C315090CGq) && (c315090CGq = (C315090CGq) value) != null) {
            c315090CGq.LIZIZ = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showKtvRoomOrAdjustDialog, isAdjust:");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomCardWidget.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
            ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().login(this.context, MiddlewareLoginParams.builder().build()).subscribe(new LiveEmptyObserver());
            return;
        }
        if (Intrinsics.areEqual(str, "control")) {
            str3 = "room_btn_click";
        } else {
            str3 = "other";
        }
        if (z) {
            if (C0PWP.LJI().nl1().getValue() == null && (value2 = C0PWP.LJI().vl1().getValue()) != null) {
                value2.gm();
            }
            KSongTuningPanelHelperKt.LIZ(this.context, "mv");
            KtvLoggerHelper.LIZ.LJIILLIIL("tone_tuning", "", "tone_tuning", null, "0");
            return;
        }
        if (this.isDestroyed) {
            return;
        }
        InterfaceC649360PSh interfaceC649360PSh = this.i;
        InterfaceC649820PUb interfaceC649820PUb = this.j;
        Context context = this.context;
        if (interfaceC649360PSh == null || interfaceC649820PUb == null || context == null) {
            return;
        }
        Jg();
        C315160CGx.LJ();
        KtvModeOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ != null) {
            interfaceC655010PfsLIZ.yY(new C270770Aca(str, new WeakReference(context)));
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("KSongOrderSongDialog");
        if (fragmentFindFragmentByTag instanceof KSongOrderSongDialog) {
            kSongOrderSongDialog = (KSongOrderSongDialog) fragmentFindFragmentByTag;
        } else {
            kSongOrderSongDialog = null;
        }
        if (kSongOrderSongDialog != null && this.h != null) {
            if (!kSongOrderSongDialog.isAdded()) {
                kSongOrderSongDialog.showNow(supportFragmentManager, "KSongOrderSongDialog");
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJJ(str3, true);
                return;
            } else {
                kSongOrderSongDialog.getFirstLevelTabManager().LIZLLL(num, str2);
                kSongOrderSongDialog.getFirstLevelTabManager().LIZ(FirstLevelTab.OrderSongTab.getValue(), "");
                InterfaceC655010Pfs interfaceC655010PfsLIZ2 = KtvModeOrderSongDataContext.Companion.LIZ();
                if (interfaceC655010PfsLIZ2 != null) {
                    interfaceC655010PfsLIZ2.Jw();
                }
                kSongOrderSongDialog.showDialog(false, str3);
                return;
            }
        }
        KSongOrderSongUtilKt.LIZIZ(context, CloseOrderSongDialogSource.AUTO);
        C0PT0 c0pt0 = KSongOrderSongDialog.Companion;
        InterfaceC655010Pfs interfaceC655010PfsLIZ3 = KtvModeOrderSongDataContext.Companion.LIZ();
        final Context context2 = this.context;
        final InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvModeOrderSongDataContext.Companion.LIZIZ();
        final InterfaceC655600Pgp interfaceC655600PgpLIZJ = KtvModeOrderSongDataContext.Companion.LIZJ();
        final InterfaceC655010Pfs interfaceC655010PfsLIZ4 = KtvModeOrderSongDataContext.Companion.LIZ();
        final InterfaceC659110PmU interfaceC659110PmULJ = KtvModeOrderSongDataContext.Companion.LJ();
        BaseFirstLevelTabManager baseFirstLevelTabManager = new BaseFirstLevelTabManager(num, str2, context2, interfaceC271390AdaLIZIZ, interfaceC655600PgpLIZJ, interfaceC655010PfsLIZ4, interfaceC659110PmULJ) { // from class: X.0PfX
            public static final /* synthetic */ int p = 0;
            public final C654810PfY o;

            @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager
            public final C654810PfY LJIIL() {
                return this.o;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                List<C654810PfY> listLIZ;
                C654930Pfk c654930PfkLJIIL = C668970Q5s.LJIIL();
                C654810PfY c654810PfY = null;
                if (c654930PfkLJIIL != null && (listLIZ = c654930PfkLJIIL.LIZ()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C654810PfY) next).LIZIZ(), ModeType.KTV_MODE.getValue())) {
                            c654810PfY = next;
                            break;
                        }
                    }
                    c654810PfY = c654810PfY;
                }
                this.o = c654810PfY;
            }
        };
        baseFirstLevelTabManager.LJIILLIIL();
        KSongOrderSongDialog kSongOrderSongDialogLIZ = C0PT0.LIZ(c0pt0, interfaceC655010PfsLIZ3, baseFirstLevelTabManager, null, 12);
        kSongOrderSongDialogLIZ.showNow(supportFragmentManager, "KSongOrderSongDialog");
        C0PRG.LIZIZ.getClass();
        C0PRG.LJJJ(str3, true);
        this.h = kSongOrderSongDialogLIZ;
    }
}
