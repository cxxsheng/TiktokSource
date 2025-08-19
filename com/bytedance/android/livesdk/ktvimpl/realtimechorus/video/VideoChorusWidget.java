package com.bytedance.android.livesdk.ktvimpl.realtimechorus.video;

import X.C04O3;
import X.C05X2;
import X.C061G;
import X.C07ED;
import X.C0C61;
import X.C0C62;
import X.C0C8C;
import X.C0C8D;
import X.C0C8G;
import X.C0CBI;
import X.C0CBU;
import X.C0CDU;
import X.C0CER;
import X.C0CEW;
import X.C0CLA;
import X.C0CLC;
import X.C0PAG;
import X.C0PAM;
import X.C0PAP;
import X.C0PBI;
import X.C0PBW;
import X.C0PCZ;
import X.C0PK2;
import X.C0PO1;
import X.C0PRG;
import X.C0PS0;
import X.C0PTH;
import X.C0PTJ;
import X.C1593530rSe;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C268710AYg;
import X.C269760Aax;
import X.C269790Ab0;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C271360AdX;
import X.C274780Aj3;
import X.C291160BMp;
import X.C291170BMq;
import X.C307660Buz;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309490Bxw;
import X.C313670CBe;
import X.C631900Ojh;
import X.C631910Oji;
import X.C644930PBg;
import X.C645130PCa;
import X.C645140PCb;
import X.C648140PNp;
import X.C648300POf;
import X.C648310POg;
import X.C648340POj;
import X.C648350POk;
import X.C648360POl;
import X.C648400POp;
import X.C648410POq;
import X.C648420POr;
import X.C648450POu;
import X.C649390PSk;
import X.C651350PZy;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC271390Ada;
import X.InterfaceC313400CAd;
import X.InterfaceC314270CDm;
import X.InterfaceC639450Ovs;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import Y.AConsumerS102S0100000_15;
import Y.AObserverS245S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.widget.widget.LinkFollowGuideDialog;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LynxPageConfig;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongHandler;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor.KtvEarMonitor;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.VerticalDragFrameLayout;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.api.RealTimeChorusApi;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusWidget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.ChorusMidiRank;
import com.bytedance.android.livesdk.message.model.ChorusRankUser;
import com.bytedance.android.livesdk.message.model.ChorusUserChangedContent;
import com.bytedance.android.livesdk.message.model.KtvChorusMessage;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdk.message.model.RealTimeChorusInfo;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.xiaomi.push.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class VideoChorusWidget extends C0C8D implements Observer<KVData>, C0CDU, ViewModelStoreOwner, InterfaceC314270CDm, OnMessageListener {
    public FrameLayout b;
    public VerticalDragFrameLayout c;
    public C648420POr d;
    public C0PO1 e;
    public C0PAP f;
    public ILinkMicMessageBridge h;
    public boolean i;
    public C0PAG j;
    public C0PTH k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f6805m;
    public VideoChorusPlayerProxy n;
    public C648450POu o;
    public Pair<? extends C0PS0, ? extends Disposable> p;
    public Pair<? extends C1627510sLS, ? extends Disposable> q;
    public KSongOrderSongDialog r;
    public LinkFollowGuideDialog s;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(197));
    public final CompositeDisposable g = new CompositeDisposable();

    /* renamed from: t, reason: collision with root package name */
    public final C0PBW f6806t = new C0CLA() { // from class: X.0PBW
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

        @Override // X.InterfaceC313320C9v
        public final void cb(long j, InterfaceC316240CLb client) {
            Intrinsics.checkNotNullParameter(client, "client");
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

        @Override // X.C0CLA
        public final void LLLLLLLZIL() {
            Client clientLJLLLLLL;
            if (C270760AcZ.LJIIIIZZ() && (clientLJLLLLLL = this.a.LJLLLLLL()) != null) {
                clientLJLLLLLL.LLLFF(true);
            }
        }

        @Override // X.InterfaceC316290CLg
        public final void q1(long j, Client client) {
            Client clientLJLLLLLL;
            Intrinsics.checkNotNullParameter(client, "client");
            if (C270760AcZ.LJIIIIZZ() && (clientLJLLLLLL = this.a.LJLLLLLL()) != null) {
                clientLJLLLLLL.LLLFF(true);
            }
        }
    };
    public final C0CBU u = new C0CLC() { // from class: X.0CBU
        @Override // X.C0CLC
        public final /* synthetic */ Pair LIZ() {
            return C313020C8r.LJIIJ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LIZIZ() {
            return C313020C8r.LIZ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
            return C313020C8r.LIZLLL(iLinkMicMessage);
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
            return C313020C8r.LJIIL(iLinkerMessageBridge);
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJI() {
            return C313020C8r.LIZIZ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJII() {
            return C313020C8r.LJ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str, String str2) {
            return C313020C8r.LJIIIZ(str, str2);
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIIZ() {
            return C313020C8r.LJIIJJI();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIJ() {
            return C313020C8r.LJI();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIJJI() {
            return C313020C8r.LJIIIIZZ();
        }

        @Override // X.C0CLC
        public final /* synthetic */ Pair LJIIL() {
            return C313020C8r.LIZJ();
        }

        @Override // X.C0CLC
        public final Pair<Boolean, String> LJ(ILinkMicMessageBridge msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptPermitMsg  hasInitClient ");
            sb.append(this.LIZ.i);
            C644930PBg.LIZIZ("VideoChorusWidget", StringBuilderCache.release(sb));
            VideoChorusWidget videoChorusWidget = this.LIZ;
            if (!videoChorusWidget.i) {
                videoChorusWidget.h = msg;
                return new Pair<>(Boolean.TRUE, "chorus concert interceptPermitMsg");
            }
            videoChorusWidget.i = false;
            return new Pair<>(Boolean.FALSE, "chorus concert interceptPermitMsg");
        }

        @Override // X.C0CLC
        public final Pair<Boolean, String> LIZJ(ILinkMicMessageBridge msg) {
            InterfaceC313400CAd interfaceC313400CAdMw;
            ILinkMediaManager iLinkMediaManagerLIZ;
            InterfaceC313400CAd interfaceC313400CAdMw2;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.getSwitchToSilence()) {
                C0C8G c0c8g = (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
                if (c0c8g != null && (interfaceC313400CAdMw2 = c0c8g.mw()) != null) {
                    iLinkMediaManagerLIZ = interfaceC313400CAdMw2.LIZ();
                } else {
                    iLinkMediaManagerLIZ = null;
                }
                if (iLinkMediaManagerLIZ != null) {
                    iLinkMediaManagerLIZ.LLIIIJ(ILinkMediaManager.StreamType.AUDIO, "handleKickOutMsg switchToSilence");
                    iLinkMediaManagerLIZ.LLF("handleKickOutMsg switchToSilence", false);
                    iLinkMediaManagerLIZ.LLFFF();
                }
                return new Pair<>(Boolean.TRUE, "chorus concert interceptPermitMsg");
            }
            C0C8G c0c8g2 = (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
            if (c0c8g2 != null && (interfaceC313400CAdMw = c0c8g2.mw()) != null) {
                interfaceC313400CAdMw.LIZLLL("leave chorus", false);
            }
            return new Pair<>(Boolean.TRUE, "video chorus");
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d41e4;
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C8F
    public final int getScene() {
        return C309430Bxq.LJ();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return th();
    }

    @Override // X.C0CDU
    public final C0CER LLLLLJLJLL() {
        C0PO1 c0po1 = this.e;
        if (c0po1 != null) {
            return c0po1.LLLLLJLJLL();
        }
        return null;
    }

    public final ViewModelStore th() {
        return (ViewModelStore) this.a.getValue();
    }

    public final Client LJLLLLLL() {
        C0CBI c0cbiLJLJLJ;
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            return c0cbiLJLJLJ.getClient();
        }
        return null;
    }

    public final void Ig() {
        ViewModel viewModel;
        InterfaceC1702506eq interfaceC1702506eq;
        KtvComponentOrderSongDataContext.f.getClass();
        if (KtvComponentOrderSongDataContext.Companion.LIZLLL() == null) {
            Pair<? extends C1627510sLS, ? extends Disposable> pairLIZ = C183P.LIZ(VideoChorusWidget$initKSongOrderSongDataContextIfNeed$1.INSTANCE);
            this.q = pairLIZ;
            KtvComponentOrderSongDataContext ktvComponentOrderSongDataContext = null;
            if (pairLIZ != null) {
                viewModel = (C1627510sLS) pairLIZ.getFirst();
            } else {
                viewModel = null;
            }
            if ((viewModel instanceof KtvComponentOrderSongDataContext) && (ktvComponentOrderSongDataContext = (KtvComponentOrderSongDataContext) viewModel) != null) {
                C183Q.LIZ(VideoChorusWidget$initKSongOrderSongDataContextIfNeed$2.INSTANCE, ktvComponentOrderSongDataContext);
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

    public final void Kg() {
        MusicPanel musicPanelCl1;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String autoLinkMic;
        String autoLinkMicReplyAction;
        IMiddlewarePageFilter iMiddlewarePageFilter2;
        IMiddlewarePageFilter iMiddlewarePageFilter3;
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null && (musicPanelCl1 = c648360POlLIZ.cl1()) != null) {
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            String str = null;
            if (filter instanceof IMiddlewarePageFilter) {
                iMiddlewarePageFilter = (IMiddlewarePageFilter) filter;
            } else {
                iMiddlewarePageFilter = null;
            }
            if (iMiddlewarePageFilter == null || (autoLinkMic = iMiddlewarePageFilter.getAutoLinkMic()) == null) {
                autoLinkMic = "";
            }
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (!(filter2 instanceof IMiddlewarePageFilter) || (iMiddlewarePageFilter3 = (IMiddlewarePageFilter) filter2) == null || (autoLinkMicReplyAction = iMiddlewarePageFilter3.getAutoLinkMicReplyAction()) == null) {
                autoLinkMicReplyAction = "";
            }
            if (Intrinsics.areEqual(autoLinkMic, "true") && Intrinsics.areEqual(autoLinkMicReplyAction, "join_chorus")) {
                KtvComponentOrderSongDataContext.f.getClass();
                InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
                if ((interfaceC655010PfsLIZ instanceof KtvComponentOrderSongViewModel) && interfaceC655010PfsLIZ != null) {
                    RealTimeChorusInfo realTimeChorusInfo = musicPanelCl1.getRealTimeChorusInfo();
                    if (realTimeChorusInfo != null) {
                        str = realTimeChorusInfo.c;
                    }
                    KtvComponentOrderSongViewModel.rl1(str);
                }
                ILiveLogFilter filter3 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                if ((filter3 instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter2 = (IMiddlewarePageFilter) filter3) != null) {
                    iMiddlewarePageFilter2.setAutoLinkMic("");
                    iMiddlewarePageFilter2.setAutoLinkMicReplyAction("");
                }
            }
        }
    }

    public final void Lg() {
        int iLJIIIIZZ;
        int i;
        int i2;
        int iMin;
        float f;
        float fFloatValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGl1;
        final int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c2d);
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204ZtGl1 = c1593530rSeLIZ.gl1()) != null) {
            iLJIIIIZZ = interfaceC1162204ZtGl1.getValue().intValue();
        } else {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c3b);
        }
        if (PadConfigUtils.LIZJ()) {
            i = R.dimen.__res_0x7f070c4c;
        } else {
            i = R.dimen.__res_0x7f070c4b;
        }
        FrameLayout frameLayout = this.l;
        int iLJIIIIZZ3 = 0;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            i2 = R.dimen.__res_0x7f070c4e;
        } else {
            i2 = R.dimen.__res_0x7f070c4f;
        }
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(R.dimen.__res_0x7f070c4d), Integer.valueOf(i2)}).iterator();
        while (it.hasNext()) {
            iLJIIIIZZ3 += C1621630sBy.LJIIIIZZ(((Number) it.next()).intValue());
        }
        if (Intrinsics.areEqual(C309360Bxj.LJIIJJI(this).LJJJJZI(), Boolean.TRUE)) {
            iMin = C1621630sBy.LJIL();
        } else {
            iMin = Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI());
        }
        if (!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ()) {
            f = iMin;
            Float value = C631900Ojh.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            fFloatValue = value.floatValue();
        } else {
            f = iMin;
            Float value2 = C631910Oji.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            fFloatValue = value2.floatValue();
        }
        int i3 = (int) (f * fFloatValue);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBottomRange, screenHeight: ");
        sb.append(iMin);
        sb.append(", publicScreenHeight: ");
        sb.append(i3);
        sb.append(", height: ");
        sb.append(iLJIIIIZZ3);
        sb.append(", bottomMargin: ");
        sb.append(iLJIIIIZZ);
        C644930PBg.LIZIZ("VideoChorusWidget", StringBuilderCache.release(sb));
        final int iLIZJ = (((iMin - i3) - iLJIIIIZZ3) - iLJIIIIZZ) - C1621630sBy.LIZJ(25.0f);
        VerticalDragFrameLayout verticalDragFrameLayout = this.c;
        if (verticalDragFrameLayout != null) {
            TimonTransmit.android_view_View_post(verticalDragFrameLayout, new Runnable() { // from class: X.0POi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i4;
                    VerticalDragFrameLayout verticalDragFrameLayout2 = this.a.c;
                    if (verticalDragFrameLayout2 != null) {
                        int i5 = iLJIIIIZZ2;
                        int i6 = iLIZJ;
                        verticalDragFrameLayout2.d = i5;
                        verticalDragFrameLayout2.e = i6;
                        if (verticalDragFrameLayout2.d <= verticalDragFrameLayout2.e) {
                            int y = (int) verticalDragFrameLayout2.getY();
                            if (RangesKt___RangesKt.coerceIn(y, verticalDragFrameLayout2.d, verticalDragFrameLayout2.e) != y) {
                                if (Math.abs(y - verticalDragFrameLayout2.d) <= Math.abs(y - verticalDragFrameLayout2.e)) {
                                    i4 = verticalDragFrameLayout2.d;
                                } else {
                                    i4 = verticalDragFrameLayout2.e;
                                }
                                verticalDragFrameLayout2.setY(i4);
                                return;
                            }
                            verticalDragFrameLayout2.setY(y);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v87, types: [X.0POu] */
    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        ViewGroup viewGroup;
        C0PS0 first;
        FrameLayout frameLayout;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        VerticalDragFrameLayout verticalDragFrameLayout;
        FrameLayout frameLayout2;
        C0PO1 value;
        Client clientLJLLLLLL;
        IWRDSMessageManager iWRDSMessageManager;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Disposable disposableKl1;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC313400CAd interfaceC313400CAdMw2;
        InterfaceC1702406ep<C0PCZ> interfaceC1702406epZk1;
        InterfaceC1702506eq interfaceC1702506eq;
        C648140PNp c648140PNp;
        InterfaceC1702406ep<C0PO1> interfaceC1702406epZk12;
        IRoom value2;
        String idStr;
        String idStr2;
        String ownerUserIdString;
        IRoom value3;
        IRoom value4;
        String idStr3;
        String ownerUserIdString2;
        IRoom value5;
        IRoom value6;
        FrameLayout frameLayout3;
        ViewGroup.LayoutParams layoutParams;
        super.onCreate();
        if ((FoldScreenUtils.LJ() || PadConfigUtils.LIZJ()) && (viewGroup = this.containerView) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new C05X2(this));
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_video_chorus_state_change", Boolean.TRUE);
        }
        C271360AdX ktvCommonInject = C271360AdX.LIZ;
        Intrinsics.checkNotNullParameter(ktvCommonInject, "ktvCommonInject");
        C269880Ab9.LIZ = ktvCommonInject;
        KtvLoggerHelper ktvLogger = KtvLoggerHelper.LIZ;
        Intrinsics.checkNotNullParameter(ktvLogger, "ktvLogger");
        C651350PZy.LIZ = ktvLogger;
        C0PRG c0prg = C0PRG.LIZIZ;
        c0prg.getClass();
        C649390PSk.LIZ = c0prg;
        Pair<? extends C0PS0, ? extends Disposable> pair = this.p;
        IMessageManager value7 = null;
        if (pair == null || pair.getFirst() == null) {
            Pair<? extends C0PS0, ? extends Disposable> pairLIZ = C183P.LIZ(VideoChorusWidget$initKtvComponentOrderedSongDataContextIfNeed$1.INSTANCE);
            this.p = pairLIZ;
            if (pairLIZ != null && (first = pairLIZ.getFirst()) != null) {
                C183Q.LIZ(C648360POl.class, first);
            }
        }
        C183P.LIZ(VideoChorusWidget$initCoreData$1.INSTANCE);
        Ig();
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS312S0000000_15.get$arr$(196));
        C648350POk c648350POk = (C648350POk) pairLIZ2.getFirst();
        Disposable disposable = (Disposable) pairLIZ2.getSecond();
        InterfaceC1702306eo<Boolean> interfaceC1702306eoAl1 = c648350POk.al1();
        Boolean bool = Boolean.FALSE;
        interfaceC1702306eoAl1.LIZLLL(bool);
        C951570alE c951570alE = c648350POk.c;
        KProperty<?>[] kPropertyArr = C648350POk.g;
        ((InterfaceC1702506eq) c951570alE.LIZ(c648350POk, kPropertyArr[1])).LIZLLL(this);
        C183Q.LIZ("VideoChorusDataContext", c648350POk);
        this.g.add(disposable);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("cmd_multi_enter_room_remove_view_mock", Boolean.TRUE);
        }
        View view = this.contentView;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dkx);
        } else {
            frameLayout = null;
        }
        this.l = frameLayout;
        View view2 = this.contentView;
        if (view2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q_9_res_0x7f0a7230);
        } else {
            viewGroup2 = null;
        }
        View view3 = this.contentView;
        if (view3 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.qbg);
        } else {
            viewGroup3 = null;
        }
        if (viewGroup2 != null && viewGroup3 != null) {
            C0PTH c0pth = new C0PTH(viewGroup2, viewGroup3, this, this);
            c0pth.LIZ(this);
            this.k = c0pth;
        }
        View view4 = this.contentView;
        if (view4 != null) {
            verticalDragFrameLayout = (VerticalDragFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4dj_res_0x7f0ac538);
        } else {
            verticalDragFrameLayout = null;
        }
        this.c = verticalDragFrameLayout;
        View view5 = this.contentView;
        if (view5 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4dh_res_0x7f0ac536);
        } else {
            frameLayout2 = null;
        }
        this.b = frameLayout2;
        if (PadConfigUtils.LIZJ() && (frameLayout3 = this.b) != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
            layoutParams.height = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c4c);
            FrameLayout frameLayout4 = this.b;
            if (frameLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams);
            }
        }
        Lg();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.d = new C648420POr();
        C648420POr c648420POr = this.d;
        String str = "";
        if (c648420POr != null) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
            if (room == null || (value6 = room.getValue()) == null || (idStr3 = value6.getIdStr()) == null) {
                idStr3 = "";
            }
            InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room2 == null || (value5 = room2.getValue()) == null || (ownerUserIdString2 = value5.getOwnerUserIdString()) == null) {
                ownerUserIdString2 = "";
            }
            c648420POr.LIZ(new C648310POg(context, idStr3, ownerUserIdString2, false, true, null, null, null, this.b));
        }
        C648420POr c648420POr2 = this.d;
        if (c648420POr2 != null) {
            InterfaceC1162204Zt<IRoom> room3 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room3 != null && (value4 = room3.getValue()) != null) {
                idStr2 = value4.getIdStr();
            } else {
                idStr2 = null;
            }
            InterfaceC1162204Zt<IRoom> room4 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room4 != null && (value3 = room4.getValue()) != null) {
                ownerUserIdString = value3.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            c648420POr2.LIZJ(idStr2, ownerUserIdString, "", false);
        }
        this.f = new C0PAP("realtime_chorus", this);
        InterfaceC1162204Zt<IRoom> room5 = C309360Bxj.LJIIJJI(this).getRoom();
        if (room5 != null && (value2 = room5.getValue()) != null && (idStr = value2.getIdStr()) != null) {
            str = idStr;
        }
        VideoChorusPlayerProxy videoChorusPlayerProxy = new VideoChorusPlayerProxy(str, this);
        this.n = videoChorusPlayerProxy;
        C0PBI c0pbi = new C0PBI(videoChorusPlayerProxy, this);
        Pair pairLIZ3 = C183P.LIZ(VideoChorusWidget$initKtvJsbDataContext$pair$1.INSTANCE);
        C648340POj c648340POj = (C648340POj) pairLIZ3.getFirst();
        c648340POj.Zk1().LIZLLL(bool);
        ((InterfaceC1702506eq) c648340POj.c.LIZ(c648340POj, C648340POj.e[1])).LIZLLL(c0pbi);
        C183Q.LIZ("KtvJsbDataContext", c648340POj);
        this.g.add((Disposable) pairLIZ3.getSecond());
        final C0PAP c0pap = this.f;
        if (c0pap != null) {
            this.o = new C0CEW(c0pap) { // from class: X.0POu
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0pap);
                    Intrinsics.checkNotNullParameter(c0pap, "chorusEventHandler");
                }

                public static String LIZLLL(Boolean bool2) {
                    if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                        return ProfileManager.VERSION;
                    }
                    return "0";
                }

                @Override // X.C0CEW, X.C0PAE
                public final void LIZIZ(String musicId, String orderUserId, RTChorusOperateType actionType, int i) {
                    InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk13;
                    InterfaceC655010Pfs value8;
                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                    Intrinsics.checkNotNullParameter(musicId, "musicId");
                    Intrinsics.checkNotNullParameter(orderUserId, "orderUserId");
                    KtvComponentOrderSongDataContext.f.getClass();
                    KtvComponentOrderSongDataContext ktvComponentOrderSongDataContextLIZLLL = KtvComponentOrderSongDataContext.Companion.LIZLLL();
                    if (ktvComponentOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk13 = ktvComponentOrderSongDataContextLIZLLL.Zk1()) != null && (value8 = interfaceC1702406epZk13.getValue()) != null) {
                        value8.Qz(null, i, actionType, null, musicId, orderUserId);
                    }
                }

                @Override // X.C0PAE
                public final void LIZJ(Context context2, int i, boolean z, String source) {
                    IMiddlewareUserCenter iMiddlewareUserCenterUser;
                    IBaseUser currentUser;
                    Boolean boolValueOf;
                    MusicPanel musicPanelCl1;
                    String str2;
                    KtvEarMonitor ktvEarMonitorLJ;
                    Object objValueOf;
                    Boolean boolValueOf2;
                    String strLIZLLL;
                    Boolean boolValueOf3;
                    Boolean boolValueOf4;
                    Boolean boolValueOf5;
                    Activity topActivity;
                    IMiddlewareLiveService liveService;
                    C0PBJ musicPlayer;
                    C645140PCb c645140PCbLJIIJJI;
                    Intrinsics.checkNotNullParameter(source, "source");
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        Boolean boolValueOf6 = null;
                        if (iInteractService != null) {
                            boolValueOf = Boolean.valueOf(iInteractService.isLinkerUser(currentUser));
                        } else {
                            boolValueOf = null;
                        }
                        int i2 = C648360POl.g;
                        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
                        if (c648360POlLIZ != null && (musicPanelCl1 = c648360POlLIZ.cl1()) != null) {
                            if (Intrinsics.areEqual(C307660Buz.LIZJ(), C309430Bxq.LIZ()) && !Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                ToastUtil.centerToast(R.string.__res_0x7f119dbf);
                                return;
                            }
                            KSongOrderSongUtilKt.LIZIZ(context2, CloseOrderSongDialogSource.AUTO);
                            if (!KtvUtilsKt.LJIIIZ() && !C307660Buz.LIZLLL()) {
                                str2 = "personal";
                            } else {
                                str2 = "all";
                            }
                            C648350POk.f.getClass();
                            C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
                            if (c0pczLIZIZ != null) {
                                ktvEarMonitorLJ = c0pczLIZIZ.LJ();
                            } else {
                                ktvEarMonitorLJ = null;
                            }
                            KtvMusic.Companion companion = KtvMusic.I;
                            KtvMusic music = musicPanelCl1.getMusic();
                            companion.getClass();
                            String strValueOf = String.valueOf(KtvMusic.Companion.LIZIZ(music));
                            if (c0pczLIZIZ != null && (c645140PCbLJIIJJI = c0pczLIZIZ.LJIIJJI()) != null) {
                                objValueOf = Float.valueOf(c645140PCbLJIIJJI.LIZIZ / 1000.0f);
                            } else {
                                objValueOf = 0L;
                            }
                            String string = objValueOf.toString();
                            if (c0pczLIZIZ != null && (musicPlayer = c0pczLIZIZ.getMusicPlayer()) != null) {
                                boolValueOf2 = Boolean.valueOf(musicPlayer.LIZIZ());
                            } else {
                                boolValueOf2 = null;
                            }
                            String strLIZLLL2 = LIZLLL(boolValueOf2);
                            if (ktvEarMonitorLJ != null && ktvEarMonitorLJ.LJFF()) {
                                strLIZLLL = LIZLLL(Boolean.valueOf(ktvEarMonitorLJ.LIZJ));
                            } else {
                                strLIZLLL = "0";
                            }
                            if (ktvEarMonitorLJ != null) {
                                boolValueOf3 = Boolean.valueOf(ktvEarMonitorLJ.LJIILJJIL());
                            } else {
                                boolValueOf3 = null;
                            }
                            String strLIZLLL3 = LIZLLL(boolValueOf3);
                            if (ktvEarMonitorLJ != null) {
                                boolValueOf4 = Boolean.valueOf(ktvEarMonitorLJ.LJIILIIL());
                            } else {
                                boolValueOf4 = null;
                            }
                            String strLIZLLL4 = LIZLLL(boolValueOf4);
                            if (ktvEarMonitorLJ != null) {
                                boolValueOf5 = Boolean.valueOf(ktvEarMonitorLJ.LJIIL());
                            } else {
                                boolValueOf5 = null;
                            }
                            String strLIZLLL5 = LIZLLL(boolValueOf5);
                            if (ktvEarMonitorLJ != null) {
                                boolValueOf6 = Boolean.valueOf(ktvEarMonitorLJ.LJIIJJI());
                            }
                            C648460POv c648460POv = new C648460POv(str2, strValueOf, string, strLIZLLL2, strLIZLLL, strLIZLLL3, strLIZLLL4, strLIZLLL5, LIZLLL(boolValueOf6), ProfileManager.VERSION);
                            LynxPageConfig lynxPageConfigLIZIZ = C668970Q5s.LJJJJZI().LIZIZ();
                            String strComponent1 = lynxPageConfigLIZIZ.component1();
                            String strComponent2 = lynxPageConfigLIZIZ.component2();
                            C07Y1 c07y1 = new C07Y1(strComponent1);
                            c07y1.LIZIZ("url", strComponent2);
                            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
                            c07y1LIZLLL.LIZIZ("tab_name", c648460POv.LIZ);
                            c07y1LIZLLL.LIZIZ("total_time", c648460POv.LIZIZ);
                            c07y1LIZLLL.LIZIZ("current_time", c648460POv.LIZJ);
                            c07y1LIZLLL.LIZIZ("original_song_checked", c648460POv.LIZLLL);
                            c07y1LIZLLL.LIZIZ("headphone_monitor_checked", c648460POv.LJ);
                            c07y1LIZLLL.LIZIZ("is_support_ear_monitor", c648460POv.LJFF);
                            c07y1LIZLLL.LIZIZ("show_network_improvement", c648460POv.LJI);
                            c07y1LIZLLL.LIZIZ("show_oppo_headphone_guide", c648460POv.LJII);
                            c07y1LIZLLL.LIZIZ("network_improvement_checked", c648460POv.LJIIIIZZ);
                            c07y1LIZLLL.LIZIZ("show_playback_controls", c648460POv.LJIIIZ);
                            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
                            if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
                                liveService.handleSchema(topActivity, c07y1.LIZJ());
                            }
                        }
                    }
                }
            };
        }
        C648140PNp.c.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C648140PNp.class);
        if ((c1627510sLSLJFF instanceof C648140PNp) && (c648140PNp = (C648140PNp) c1627510sLSLJFF) != null && (interfaceC1702406epZk12 = c648140PNp.Zk1()) != null) {
            value = interfaceC1702406epZk12.getValue();
        } else {
            value = null;
        }
        this.e = value;
        C648450POu c648450POu = this.o;
        if (c648450POu != null && value != null) {
            value.LLLLLLJ(c648450POu);
        }
        C648350POk.f.getClass();
        C648350POk c648350POkLIZ = C648300POf.LIZ();
        if (c648350POkLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c648350POkLIZ.e.LIZ(c648350POkLIZ, kPropertyArr[3])) != null) {
            interfaceC1702506eq.LIZLLL(this.o);
        }
        C648350POk c648350POkLIZ2 = C648300POf.LIZ();
        if (c648350POkLIZ2 != null && (interfaceC1702406epZk1 = c648350POkLIZ2.Zk1()) != null) {
            interfaceC1702406epZk1.LIZLLL(this.n);
        }
        this.dataCenter.observe("cmd_start_rtc_engine", this);
        this.dataCenter.observe("cmd_join_chorus_state", this);
        this.dataCenter.observe("data_dynamic_show_emoji_panel", this);
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null && (interfaceC313400CAdMw2 = c0c8g.mw()) != null) {
            interfaceC313400CAdMw2.LJIILLIIL(this.u, true);
        }
        C0C8G c0c8g2 = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g2 != null && (interfaceC313400CAdMw = c0c8g2.mw()) != null) {
            interfaceC313400CAdMw.LJIJJ(this.f6806t, true);
        }
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        if (c0pczLIZIZ != null) {
            c0pczLIZIZ.LJIIIIZZ(this, new AObserverS245S0100000_15(this, 16));
        }
        C0PCZ c0pczLIZIZ2 = C648300POf.LIZIZ();
        if (c0pczLIZIZ2 != null) {
            c0pczLIZIZ2.LIZLLL(this, new AObserverS245S0100000_15(this, 17));
        }
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null && (disposableKl1 = c648360POlLIZ.kl1(null, false, new AConsumerS102S0100000_15(this, 310))) != null) {
            RxUtilKt.LIZIZ(disposableKl1, this.g);
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C0PK2.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 719), 311)), this.g);
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, OpenOptimizeTakePhotoMaxW.OPTION_W), 311));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_hide_screen", this);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJ.LJIIL()) != null) {
            value7 = interfaceC1702406epLJIIL.getValue();
        }
        if ((value7 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) value7) != null) {
            MessageType messageType = MessageType.REAL_TIME_CHORUS_MESSAGE;
            iWRDSMessageManager.addWRDSMessageListener(messageType.getIntType(), this);
            onMessage(iWRDSMessageManager.getNewestWRDSMessage(messageType.getIntType()));
        }
        if (C270760AcZ.LJIIIIZZ() && (clientLJLLLLLL = LJLLLLLL()) != null) {
            clientLJLLLLLL.LLLFF(true);
        }
        Kg();
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        String ownerUserIdString;
        SongUniqueInfo songUniqueInfo;
        InterfaceC313400CAd interfaceC313400CAdMw;
        InterfaceC313400CAd interfaceC313400CAdMw2;
        Client clientLJLLLLLL;
        long id;
        String str;
        int i;
        IRoom value;
        C0C8C c0c8c;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Disposable second;
        Disposable second2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value2;
        C0C8G c0c8g2;
        InterfaceC313400CAd interfaceC313400CAdMw3;
        C0C8G c0c8g3;
        InterfaceC313400CAd interfaceC313400CAdMw4;
        LinkFollowGuideDialog linkFollowGuideDialog;
        IRoom value3;
        super.onDestroy();
        String strLIZJ = C307660Buz.LIZJ();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI(this).getRoom();
        if (room != null && (value3 = room.getValue()) != null) {
            ownerUserIdString = value3.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(strLIZJ, ownerUserIdString) && !C270760AcZ.LJIIIIZZ()) {
            C644930PBg.LIZIZ("VideoChorusWidget", "is not anchor removeMyOrderSong return");
        } else {
            int i2 = C648360POl.g;
            C648360POl c648360POlLIZ = C269790Ab0.LIZ();
            if (c648360POlLIZ != null && (songUniqueInfo = (SongUniqueInfo) CollectionsKt___CollectionsKt.firstOrNull((List) c648360POlLIZ.il1())) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long roomId = C309490Bxw.LIZJ().getRoomId();
                C268710AYg.LIZ.LJIIIZ(jCurrentTimeMillis, roomId, roomId, 0L, C307660Buz.LIZJ(), false, (int) songUniqueInfo.getSongType(), 0, AFLambdaS369S0000000_15.get$arr$(255), AFLambdaS369S0000000_15.get$arr$(256));
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_video_chorus_state_change", Boolean.FALSE);
        }
        LinkFollowGuideDialog linkFollowGuideDialog2 = this.s;
        if (linkFollowGuideDialog2 != null && linkFollowGuideDialog2.isShowing() && (linkFollowGuideDialog = this.s) != null) {
            linkFollowGuideDialog.dismiss();
        }
        VideoChorusPlayerProxy videoChorusPlayerProxy = this.n;
        if (videoChorusPlayerProxy != null) {
            C0C8C c0c8c2 = videoChorusPlayerProxy.LIZIZ;
            if (c0c8c2 != null && (c0c8g3 = (C0C8G) c0c8c2.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw4 = c0c8g3.mw()) != null) {
                interfaceC313400CAdMw4.LJIJ(videoChorusPlayerProxy.LJIIJJI);
            }
            videoChorusPlayerProxy.LJFF();
            KtvEarMonitor ktvEarMonitor = videoChorusPlayerProxy.LJI;
            C0C8C c0c8c3 = ktvEarMonitor.LIZ;
            if (c0c8c3 != null && (c0c8g2 = (C0C8G) c0c8c3.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw3 = c0c8g2.mw()) != null) {
                interfaceC313400CAdMw3.LJIJ(ktvEarMonitor.LJIIIIZZ);
            }
            InterfaceC639450Ovs interfaceC639450OvsLJIIIIZZ = ktvEarMonitor.LJIIIIZZ();
            if (interfaceC639450OvsLJIIIIZZ != null) {
                interfaceC639450OvsLJIIIIZZ.c0(ktvEarMonitor.LJIIIZ);
            }
            ktvEarMonitor.LJ.clear();
            C0PAM.LIZ("KtvEarMonitor", BuildConfig.BUILD_TYPE);
        }
        C0PTH c0pth = this.k;
        if (c0pth != null) {
            c0pth.LIZIZ();
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJ.LJIIL()) != null && (value2 = interfaceC1702406epLJIIL.getValue()) != null) {
            value2.removeMessageListener(MessageType.REAL_TIME_CHORUS_MESSAGE.getIntType(), this);
        }
        KSongOrderSongUtilKt.LIZIZ(this.context, CloseOrderSongDialogSource.BUSINESS_WIDGET_DESTROY);
        Pair<? extends C1627510sLS, ? extends Disposable> pair = this.q;
        if (pair != null && (second2 = pair.getSecond()) != null && !second2.isDisposed()) {
            second2.dispose();
            this.q = null;
        }
        Pair<? extends C0PS0, ? extends Disposable> pair2 = this.p;
        if (pair2 != null && (second = pair2.getSecond()) != null && !second.isDisposed()) {
            second.dispose();
            this.p = null;
        }
        this.r = null;
        C648420POr c648420POr = this.d;
        if (c648420POr != null) {
            c648420POr.LIZIZ();
        }
        this.g.clear();
        C0PO1 c0po1 = this.e;
        if (c0po1 != null) {
            c0po1.LLLLLLL();
        }
        C0PAP c0pap = this.f;
        if (c0pap != null && (c0c8c = c0pap.LIZIZ) != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJJLJ(c0pap.LIZJ);
        }
        C0PAG c0pag = this.j;
        if (c0pag != null && c0pag.LIZJ) {
            InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJJI(this).getRoom();
            if (room2 != null && (value = room2.getValue()) != null) {
                id = value.getId();
            } else {
                id = 0;
            }
            C0PAG c0pag2 = this.j;
            if (c0pag2 == null || (str = c0pag2.LIZ) == null) {
                str = "0";
            }
            if (c0pag2 != null) {
                i = c0pag2.LIZIZ;
            } else {
                i = 0;
            }
            ((RealTimeChorusApi) LiveClient.get().getService(RealTimeChorusApi.class)).leaveChorus(id, str, 1, i);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        if (C270760AcZ.LJIIIIZZ() && (clientLJLLLLLL = LJLLLLLL()) != null) {
            clientLJLLLLLL.LLLFF(false);
        }
        ((ViewModelStore) this.a.getValue()).clear();
        C0C8G c0c8g4 = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g4 != null && (interfaceC313400CAdMw2 = c0c8g4.mw()) != null) {
            interfaceC313400CAdMw2.LJIIL(this.u);
        }
        C0C8G c0c8g5 = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g5 != null && (interfaceC313400CAdMw = c0c8g5.mw()) != null) {
            interfaceC313400CAdMw.LJIJ(this.f6806t);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        ViewGroup viewGroup;
        super.onConfigurationChanged(configuration);
        if ((FoldScreenUtils.LJ() || PadConfigUtils.LIZJ()) && (viewGroup = this.containerView) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new C05X2(this));
        }
        Lg();
    }

    public final void Jg(C645140PCb c645140PCb) {
        C0PTH c0pth;
        if (c645140PCb != null && ArraysKt___ArraysKt.contains(new Integer[]{3, 1, 2}, Integer.valueOf(c645140PCb.LIZ)) && (c0pth = this.k) != null) {
            String str = c645140PCb.LIZJ;
            long j = c645140PCb.LIZIZ;
            C645130PCa c645130PCa = c645140PCb.LIZLLL;
            c0pth.LJFF(new C648400POp(c645130PCa.LJ, str, c645130PCa.LIZLLL, j, c645130PCa.LIZ));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        ArrayList arrayList;
        String userNumStr;
        int i;
        List<ChorusMidiRank> list;
        IImageModel avatar;
        if (iMessage instanceof KtvChorusMessage) {
            KtvChorusMessage ktvChorusMessage = (KtvChorusMessage) iMessage;
            if (ktvChorusMessage.getMsgType() == 3) {
                ChorusUserChangedContent chorusUserChangedContent = ktvChorusMessage.e;
                if (chorusUserChangedContent != null && (list = chorusUserChangedContent.h) != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ChorusRankUser user = ((ChorusMidiRank) it.next()).getUser();
                        if (user != null && (avatar = user.getAvatar()) != null) {
                            arrayList.add(avatar);
                        } else {
                            return;
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                }
                VideoChorusPlayerProxy videoChorusPlayerProxy = this.n;
                if (videoChorusPlayerProxy != null) {
                    ChorusUserChangedContent chorusUserChangedContent2 = ktvChorusMessage.e;
                    if (chorusUserChangedContent2 == null || (userNumStr = chorusUserChangedContent2.getUserNumStr()) == null) {
                        userNumStr = "";
                    }
                    ChorusUserChangedContent chorusUserChangedContent3 = ktvChorusMessage.e;
                    if (chorusUserChangedContent3 != null) {
                        i = (int) chorusUserChangedContent3.d;
                    } else {
                        i = 0;
                    }
                    videoChorusPlayerProxy.LJIJI(new C648410POq(userNumStr, i, arrayList));
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJII;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value2;
        boolean zBooleanValue;
        KVData value3 = kVData;
        Intrinsics.checkNotNullParameter(value3, "value");
        String key = value3.getKey();
        if (key != null) {
            C0PAG c0pag = null;
            switch (key.hashCode()) {
                case -1238735384:
                    if (key.equals("cmd_join_chorus_state")) {
                        Object data = value3.getData();
                        if (data instanceof C0PAG) {
                            c0pag = (C0PAG) data;
                        }
                        this.j = c0pag;
                        break;
                    }
                    break;
                case -1122045708:
                    if (key.equals("data_hide_screen")) {
                        Boolean bool = (Boolean) value3.getData();
                        int i = 0;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        View view = this.contentView;
                        if (view != null) {
                            if (zBooleanValue) {
                                i = 4;
                            }
                            view.setVisibility(i);
                            break;
                        }
                    }
                    break;
                case -374564286:
                    if (key.equals("cmd_start_rtc_engine")) {
                        this.i = true;
                        if (this.h != null && (interfaceC1702406epLJIIL = C309360Bxj.LJIIJJI(this).LJIIL()) != null && (value2 = interfaceC1702406epLJIIL.getValue()) != null) {
                            ILinkMicMessageBridge iLinkMicMessageBridge = this.h;
                            Intrinsics.checkNotNull(iLinkMicMessageBridge, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.IMessage");
                            value2.insertMessage((IMessage) iLinkMicMessageBridge, true);
                        }
                        this.h = null;
                        break;
                    }
                    break;
                case 135538046:
                    if (key.equals("data_dynamic_show_emoji_panel")) {
                        String str = (String) value3.getData();
                        if (str == null) {
                            str = "";
                        }
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (iLinkPlayerInfoBridgeLJII = C309430Bxq.LJII(linkUserInfoCenter, str)) != null && (room = C309360Bxj.LJIIJJI(this).getRoom()) != null && (value = room.getValue()) != null) {
                            if (Intrinsics.areEqual(str, value.getOwnerUserIdString())) {
                                RxBus rxBusLIZJ = RxBus.LIZJ();
                                UserProfileEvent userProfileEvent = new UserProfileEvent(value.getOwner());
                                userProfileEvent.setReportType("data_card_linked_anchor");
                                rxBusLIZJ.LIZ(userProfileEvent);
                                break;
                            } else {
                                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService2 != null) {
                                    iInteractService2.openVideoTalkRoomManageDialog(this.context, iLinkPlayerInfoBridgeLJII, Boolean.FALSE, this.dataCenter);
                                    break;
                                }
                            }
                        }
                    }
                    break;
            }
        }
    }

    @Override // X.InterfaceC314270CDm
    public final void onSei(String str, C0C61 c0c61) {
        if (str != null && str.length() != 0) {
            UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS66S1000000_15(str, 13));
        }
    }

    @Override // X.C0CDU
    public final void LLFZ(boolean z, boolean z2, C07ED callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI == null) {
            return;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtH5 = c0c62LJI.h5();
        if (interfaceC1162204ZtH5 != null) {
            interfaceC1162204ZtH5.setValue(Boolean.TRUE);
        }
        LinkFollowGuideDialog linkFollowGuideDialog = this.s;
        if (linkFollowGuideDialog != null && linkFollowGuideDialog.isShowing()) {
            return;
        }
        LinkFollowGuideDialog linkFollowGuideDialog2 = new LinkFollowGuideDialog(this.context, C309360Bxj.LJIIJJI(this), this, z2, z, callback);
        this.s = linkFollowGuideDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkFollowGuideDialog2);
    }
}
