package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.AbstractC650090PVc;
import X.AbstractC650230PVq;
import X.AbstractC650250PVs;
import X.AbstractC664820Pvh;
import X.C0AZG;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0CC3;
import X.C0CF1;
import X.C0CHZ;
import X.C0CI6;
import X.C0PR5;
import X.C0PRG;
import X.C0PS0;
import X.C0PSH;
import X.C0PT0;
import X.C0PU3;
import X.C0PU4;
import X.C0PU8;
import X.C0PUA;
import X.C0PUB;
import X.C0PUC;
import X.C0PUE;
import X.C0PUF;
import X.C0PUJ;
import X.C0PUK;
import X.C0PUN;
import X.C0PUO;
import X.C0PUP;
import X.C0PUQ;
import X.C0PUR;
import X.C0PUS;
import X.C0PV1;
import X.C0PV5;
import X.C0PV8;
import X.C0PV9;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWA;
import X.C0PWB;
import X.C0PWC;
import X.C0PWE;
import X.C0PWT;
import X.C0PX7;
import X.C0PXP;
import X.C0PYA;
import X.C0PYB;
import X.C0Q6W;
import X.C0QBB;
import X.C0QHG;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C269190Aa2;
import X.C269760Aax;
import X.C269880Ab9;
import X.C269910AbC;
import X.C269920AbD;
import X.C269950AbG;
import X.C270760AcZ;
import X.C270770Aca;
import X.C291160BMp;
import X.C291170BMq;
import X.C306290Bsm;
import X.C310600Bzj;
import X.C311420C2n;
import X.C313670CBe;
import X.C315160CGx;
import X.C316880CNn;
import X.C648770PQa;
import X.C648850PQi;
import X.C648950PQs;
import X.C648980PQv;
import X.C648990PQw;
import X.C649690PTo;
import X.C649770PTw;
import X.C650040PUx;
import X.C650050PUy;
import X.C650160PVj;
import X.C650240PVr;
import X.C650550PWw;
import X.C654240Ped;
import X.C654420Pev;
import X.C909610ZfY;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC271390Ada;
import X.InterfaceC307920BvP;
import X.InterfaceC639450Ovs;
import X.InterfaceC648780PQb;
import X.InterfaceC648870PQk;
import X.InterfaceC649050PRc;
import X.InterfaceC649820PUb;
import X.InterfaceC649980PUr;
import X.InterfaceC650010PUu;
import X.InterfaceC654430Pew;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.business.container.AnnieXLiveCard;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.gl.layer.AnimationLayers;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongHandler;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.viewmodel.KtvModeOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget.MvLyricWidget;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvSingerViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.previewsongs.KtvPreviewSongsWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusSingerInfoView;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.dialog.RTChorusFirstLevelTabManager;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RTChorusMidiRtsManager;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiWidget;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.RTChorusInfo;
import com.bytedance.android.livesdk.message.model.RealTimeChorusInfo;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.UserChorusInfo;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class RealTimeChorusMainViewWidget extends C0PU8 implements OnMessageListener, InterfaceC649980PUr, ViewModelStoreOwner, C0PXP, Observer<KVData>, C0QHG, InterfaceC654430Pew, InterfaceC648870PQk {
    public Drawable A;
    public KtvPreviewSongsWidget B;
    public KtvPreviewSongsViewModel C;
    public RTChorusMidiRtsManager C1;
    public boolean C2;
    public final C0PUE C3;
    public FrameLayout D;
    public MvLyricWidget F;
    public FrameLayout G;
    public boolean G2;
    public final C0PU4 G3;
    public C0PX7 H;
    public final C0PV5 H0;
    public final C650050PUy H1;
    public MiddlewareRoomWidget H2;
    public final ViewModelStore H3;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public FrameLayout f6789J;
    public RealTimeChorusMidiWidget K;
    public boolean L;
    public final C0PUC L0;
    public C0PSH L1;
    public KtvCoreViewModel M;
    public RealTimeChorusFeedBackView N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6790O;
    public ConstraintLayout P;
    public final CompositeDisposable P0;
    public long P1;
    public boolean P2;
    public Function2<? super Boolean, ? super Long, Unit> P3;
    public C654240Ped Q;
    public MessageHub R;
    public FrameLayout S;
    public FrameLayout T;
    public boolean T1;
    public C650240PVr T2;
    public final C648990PQw V;
    public final CompositeDisposable V0;
    public MusicPanel V1;
    public C0PU3 V2;
    public final String V3;

    /* renamed from: X, reason: collision with root package name */
    public final KtvContext f6791X;

    /* renamed from: Y, reason: collision with root package name */
    public Disposable f6792Y;
    public Disposable Z;
    public Pair<? extends C1627510sLS, ? extends Disposable> b1;
    public double b2;
    public C0CHZ c;
    public RadioStateCallback d;
    public C0C8C e;
    public Boolean g;
    public Pair<? extends C1627510sLS, ? extends Disposable> g1;
    public double g2;
    public RTChorusInfo h;
    public Long i;
    public String j;
    public boolean k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6793m;
    public long o;
    public long o3;
    public Pair<? extends C0PS0, ? extends Disposable> p1;
    public boolean p2;
    public boolean q;
    public boolean r;
    public RealTimeChorusSingerInfoView s;

    /* renamed from: t, reason: collision with root package name */
    public RTChorusMusicInfoView f6794t;
    public RealTimeChorusOperateView u;
    public Pair<C650040PUx, ? extends Disposable> u1;
    public final Set<Long> u2;
    public Guideline v;
    public KSongOrderSongDialog v1;
    public List<C0CI6> v2;
    public FrameLayout w;
    public Guideline x;
    public KtvSingerViewModel x1;
    public List<AbstractC664820Pvh> x2;
    public RTChorusLogView y;
    public RecyclableWidgetManager y1;
    public int y2;
    public HSImageView z;
    public final C0PR5 f = new C0C8C() { // from class: X.0PR5
        @Override // X.C0C8C
        public final <T extends InterfaceC271140AdB> T getScopeServiceOrNullInMultiLinkRoom(Class<T> serviceType) {
            Intrinsics.checkNotNullParameter(serviceType, "serviceType");
            C0C8C c0c8c = this.a.e;
            if (c0c8c != null) {
                return (T) c0c8c.getScopeServiceOrNullInMultiLinkRoom(serviceType);
            }
            return null;
        }
    };
    public final C0PUS n = new C0PUS();
    public String p = "";
    public Pair<KtvPreviewSongsViewModel, ? extends Disposable> E = new Pair<>(null, null);
    public final List<UserChorusInfo> U = new ArrayList();
    public int W = -1;

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean D6(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean E1(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZIZ(ePointF, ePointF2, ePointF3);
        return false;
    }

    @Override // X.InterfaceC1891990zE2
    public final AnimationLayers Eg() {
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final int Fe(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return -1;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList K5(int i) {
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean M2(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ void Oc(int i, String str, String str2) {
        C316880CNn.LIZJ(str, str2);
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean Qb(int i) {
        return true;
    }

    @Override // X.C0QHG
    public final EmojiSoundManager V0(String fromUid, String toUid) {
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        return null;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d409c;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean j5(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZ(ePointF, ePointF2, ePointF3);
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final int m9(int i, int i2) {
        return -1;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean md() {
        return false;
    }

    @Override // X.C0PU8, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1891990zE2
    public final int p7(int i) {
        return -1;
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean ua(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return false;
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean x7(String fromUserId, String toUSerId) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(toUSerId, "toUSerId");
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final void yf(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList z9(int i, float f) {
        return null;
    }

    @Override // X.InterfaceC648870PQk
    public final long G5() {
        return this.o3;
    }

    @Override // X.InterfaceC648870PQk
    public final List<UserChorusInfo> Qe() {
        return this.U;
    }

    public final ViewModelStore ci() {
        return this.H3;
    }

    @Override // X.InterfaceC654430Pew
    public final Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.P3;
    }

    @Override // X.InterfaceC654460Pez
    public final String getTypeName() {
        return this.V3;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x063d  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r31) {
        /*
            Method dump skipped, instructions count: 2148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // X.InterfaceC1891990zE2
    public final FrameLayout I4() {
        FrameLayout frameLayout = this.I;
        Intrinsics.checkNotNull(frameLayout);
        return frameLayout;
    }

    public final LifecycleOwner getLifecycleOwner() {
        C0PSH c0psh = this.L1;
        if (!(c0psh instanceof LifecycleOwner)) {
            return null;
        }
        return c0psh;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return ci();
    }

    public final C648950PQs th() {
        int i = C648950PQs.g;
        return C269920AbD.LIZ();
    }

    public final void Jb() {
        RealTimeChorusOperateView realTimeChorusOperateView = this.u;
        if (realTimeChorusOperateView != null) {
            realTimeChorusOperateView.setVisibility(4);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        MvLyricWidget mvLyricWidget = this.F;
        if (mvLyricWidget != null) {
            mvLyricWidget.onResume();
        }
    }

    @Override // X.InterfaceC648870PQk
    public final double v2() {
        RealTimeChorusMidiWidget realTimeChorusMidiWidget = this.K;
        if (realTimeChorusMidiWidget != null) {
            return realTimeChorusMidiWidget.Ig();
        }
        return this.b2;
    }

    @Override // X.InterfaceC648870PQk
    public final double Eb() {
        RealTimeChorusMidiWidget realTimeChorusMidiWidget = this.K;
        if (realTimeChorusMidiWidget != null) {
            if (realTimeChorusMidiWidget.e != null) {
                return r0.c;
            }
            return 0.0d;
        }
        return this.g2;
    }

    public final void Jg() {
        Disposable second = this.b1.getSecond();
        if (second != null && !second.isDisposed()) {
            second.dispose();
            this.b1 = new Pair<>(null, null);
        }
    }

    public final void Mh() {
        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView;
        if (this.W != 0) {
            RealTimeChorusSingerInfoView realTimeChorusSingerInfoView2 = this.s;
            if ((realTimeChorusSingerInfoView2 != null && realTimeChorusSingerInfoView2.getVisibility() == 0) || (realTimeChorusSingerInfoView = this.s) == null) {
                return;
            }
            realTimeChorusSingerInfoView.setSelfVisibility(0);
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
        ALogger.i("RealTimeChorusMainViewWidget", "onBizHide");
        this.H1.LIZLLL(new C0PUP());
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
        ALogger.i("RealTimeChorusMainViewWidget", "onBizShow");
        this.H1.LIZLLL(new C0PUQ());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ALogger.i("RealTimeChorusMainViewWidget", "onDestroy");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        super.onDestroy();
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() throws JSONException {
        ALogger.i("RealTimeChorusMainViewWidget", "onBizLeaveRoom");
        Jh("onBizLeaveRoom");
        this.H1.LIZLLL(new C0PUO());
        Kh();
    }

    public final void zh() {
        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView;
        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView2 = this.s;
        if ((realTimeChorusSingerInfoView2 == null || realTimeChorusSingerInfoView2.getVisibility() != 4) && (realTimeChorusSingerInfoView = this.s) != null) {
            realTimeChorusSingerInfoView.setSelfVisibility(4);
        }
    }

    public final void Ch() {
        C1627510sLS first;
        if (this.b1.getFirst() == null) {
            C0AZG.LIZ("RealTimeChorusMainViewWidget", "initKSongTuningDataContext");
            this.b1 = KSongTuningPanelHelperKt.LIZIZ(true, this.V.LJIIIIZZ(this.H0.isAnchor()), new WeakReference(this.context));
        } else {
            if (KSongTuningPanelHelperKt.LIZLLL() != null || (first = this.b1.getFirst()) == null) {
                return;
            }
            C183Q.LIZ(C650550PWw.class, first);
        }
    }

    public final void Eh() {
        MultiLinkUniversalAnimWidget multiLinkUniversalAnimWidgetLJIIJJI;
        if (this.H2 == null) {
            InterfaceC307920BvP playModeService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getPlayModeService();
            if (playModeService != null) {
                SceneType sceneType = SceneType.SCENE_KTV;
                ViewGroup containerView = this.containerView;
                Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
                multiLinkUniversalAnimWidgetLJIIJJI = playModeService.LJIIJJI(this, sceneType, containerView);
            } else {
                multiLinkUniversalAnimWidgetLJIIJJI = null;
            }
            this.H2 = multiLinkUniversalAnimWidgetLJIIJJI;
        }
    }

    public final void Fh() {
        C654240Ped c654240Ped;
        if (((Boolean) KtvSettingHelper.LJI.getValue()).booleanValue() && ((c654240Ped = this.Q) == null || c654240Ped.g == null)) {
            this.q = false;
            C0AZG.LIZ("RealTimeChorusMainViewWidget", "has not main stage");
        }
        if (!this.q) {
            this.q = true;
            FrameLayout frameLayout = this.S;
            if (frameLayout != null) {
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0Pc0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        float fLJJIJ;
                        final C654240Ped c654240Ped2;
                        HybridCard hybridCard;
                        String str = "sslocal://webcast_lynxview?hybrid_type=lynx&url=";
                        if (C0Q6W.LJJJLIIL() && (c654240Ped2 = this.a.Q) != null && c654240Ped2.h == null) {
                            String str2 = (String) C0Q6W.S0.getValue(null, C0Q6W.LIZ[328]);
                            C07Y1 c07y1 = new C07Y1("sslocal://webcast_lynxview?hybrid_type=lynx&url=");
                            c07y1.LIZIZ("url", str2);
                            Uri uriLIZJ = c07y1.LIZJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("guest lynx uri: ");
                            sb.append(uriLIZJ);
                            ALogger.i("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb));
                            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBaseBrowserService.class);
                            if (iBaseBrowserService != null) {
                                hybridCard = iBaseBrowserService.getHybridCard(c654240Ped2.c, uriLIZJ, new CommonLifecycle() { // from class: X.0Pld
                                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                    public final void onLoadSuccess(View view) {
                                        super.onLoadSuccess(view);
                                        ALogger.i("RealTimeChorusMicHybridCardManager", "mGuestLinkMicSeatHybridCard load success");
                                    }

                                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                    public final boolean onFallback(int i, String errorMessage) {
                                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("mGuestLinkMicSeatHybridCard onFallback errorMessage=");
                                        sb2.append(errorMessage);
                                        ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb2));
                                        return super.onFallback(i, errorMessage);
                                    }

                                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                    public final void onInnerFallback(int i, String errorMessage) {
                                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                        super.onInnerFallback(i, errorMessage);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("mGuestLinkMicSeatHybridCard onInnerFallback errorMessage=");
                                        sb2.append(errorMessage);
                                        ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb2));
                                    }

                                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                    public final void onContainerError(View view, int i, String errorMessage) {
                                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                        super.onContainerError(view, i, errorMessage);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("mGuestLinkMicSeatHybridCard onContainerError errorMessage=");
                                        sb2.append(errorMessage);
                                        ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb2));
                                    }

                                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                    public final void onLoadFail(View view, String str3, String str4) {
                                        super.onLoadFail(view, str3, str4);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("mGuestLinkMicSeatHybridCard load fail reason=");
                                        sb2.append(str4);
                                        ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb2));
                                        c654240Ped2.h = null;
                                    }
                                });
                            } else {
                                hybridCard = null;
                            }
                            c654240Ped2.h = hybridCard;
                            if (hybridCard != null) {
                                hybridCard.load(null, null);
                            }
                            HybridCard hybridCard2 = c654240Ped2.h;
                            if (hybridCard2 != null) {
                                Map<String, Map<String, List<Object>>> map = c654240Ped2.k;
                                Intrinsics.checkNotNull(hybridCard2);
                                map.put(String.valueOf(hybridCard2.hashCode()), new LinkedHashMap());
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                HybridCard hybridCard3 = c654240Ped2.h;
                                if (hybridCard3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard3, layoutParams);
                                }
                                ViewGroup viewGroup = c654240Ped2.b;
                                if (viewGroup != null) {
                                    viewGroup.addView(c654240Ped2.h);
                                }
                            }
                        }
                        if (!PadConfigUtils.LIZJ() && !FoldScreenUtils.LJ()) {
                            fLJJIJ = C1621630sBy.LJJIJ(C1621630sBy.LJJI());
                        } else {
                            fLJJIJ = C1621630sBy.LJJIJ((int) (C1621630sBy.LJIL() * 0.5625f));
                        }
                        int i = (int) fLJJIJ;
                        final C654240Ped c654240Ped3 = this.a.Q;
                        if (c654240Ped3 != null && c654240Ped3.g == null) {
                            ReadOnlyProperty readOnlyProperty = C668970Q5s.LLLIIIIL;
                            KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
                            String str3 = (String) readOnlyProperty.getValue(null, kPropertyArr[166]);
                            if (((Boolean) C668970Q5s.LLLIIII.getValue(null, kPropertyArr[165])).booleanValue()) {
                                str = "sslocal://webcast_lynxview?hybrid_type=lynx&mix_container_type=annie&url=";
                            }
                            C07Y1 c07y12 = new C07Y1(str);
                            c07y12.LIZIZ("url", str3);
                            C07Y1 c07y1LIZLLL = c07y12.LIZLLL("url");
                            c07y1LIZLLL.LIZIZ("screen_width", String.valueOf(i));
                            c07y1LIZLLL.LIZIZ("screen_height", String.valueOf(260));
                            c07y1LIZLLL.LIZIZ("seat_top", "20");
                            c07y1LIZLLL.LIZIZ("seat_bottom", "40");
                            Uri uriLIZJ2 = c07y12.LIZJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("main lynx uri: ");
                            sb2.append(uriLIZJ2);
                            ALogger.i("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb2));
                            c654240Ped3.g = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(c654240Ped3.c, uriLIZJ2, new CommonLifecycle() { // from class: X.0Ple
                                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                public final void onLoadSuccess(View view) {
                                    super.onLoadSuccess(view);
                                    ALogger.i("RealTimeChorusMicHybridCardManager", "main HybridCard load success");
                                }

                                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                public final boolean onFallback(int i2, String errorMessage) {
                                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("main HybridCard onFallback errorMessage=");
                                    sb3.append(errorMessage);
                                    ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb3));
                                    return super.onFallback(i2, errorMessage);
                                }

                                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                public final void onInnerFallback(int i2, String errorMessage) {
                                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                    super.onInnerFallback(i2, errorMessage);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("main HybridCard onInnerFallback errorMessage=");
                                    sb3.append(errorMessage);
                                    ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb3));
                                }

                                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                public final void onContainerError(View view, int i2, String errorMessage) {
                                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                                    super.onContainerError(view, i2, errorMessage);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("main HybridCard onContainerError errorMessage=");
                                    sb3.append(errorMessage);
                                    ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb3));
                                }

                                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                public final void onLoadFail(View view, String str4, String str5) {
                                    super.onLoadFail(view, str4, str5);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("main HybridCard load fail reason=");
                                    sb3.append(str5);
                                    ALogger.e("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb3));
                                    c654240Ped3.g = null;
                                }
                            });
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(ThreadMethodProxy.currentThread().getName());
                            sb3.append(":load card 2 start");
                            C0AZG.LIZ("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb3));
                            HybridCard hybridCard4 = c654240Ped3.g;
                            if (hybridCard4 != null) {
                                hybridCard4.load(null, null);
                            }
                            HybridCard hybridCard5 = c654240Ped3.g;
                            if (hybridCard5 != null) {
                                Map<String, Map<String, List<Object>>> map2 = c654240Ped3.k;
                                Intrinsics.checkNotNull(hybridCard5);
                                map2.put(String.valueOf(hybridCard5.hashCode()), new LinkedHashMap());
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                                HybridCard hybridCard6 = c654240Ped3.g;
                                if (hybridCard6 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard6, layoutParams2);
                                }
                                ViewGroup viewGroup2 = c654240Ped3.a;
                                if (viewGroup2 != null) {
                                    viewGroup2.addView(c654240Ped3.g);
                                }
                            }
                        }
                        this.a.Jh("loadChorusMicSeat");
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
        ALogger.i("RealTimeChorusMainViewWidget", "onBizEnterRoom");
        if (!C310600Bzj.LIZIZ(this.a, this.b)) {
            ALogger.i("RealTimeChorusMainViewWidget", "onBizEnterKtvRoom but scene is not ktv or curUILayout is not 61");
        } else {
            this.f6791X.i.LIZ();
            runWithRoomEntered(new ALambdaS899S0100000_15(this, 687));
        }
    }

    @Override // X.InterfaceC648870PQk
    public final IImageModel R6() {
        InterfaceC1162704Zy<C0PWT> interfaceC1162704ZyWl1;
        C0PWT value;
        List<ILinkmicRealTimeChorusStage> list;
        int iIntValue;
        IImageModel joinChorusBtnImage;
        KtvContext ktvContext = this.f6791X;
        if (ktvContext != null && (interfaceC1162704ZyWl1 = ktvContext.wl1()) != null && (value = interfaceC1162704ZyWl1.getValue()) != null && (list = value.LIZJ) != null) {
            Integer num = this.l;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            ILinkmicRealTimeChorusStage iLinkmicRealTimeChorusStage = (ILinkmicRealTimeChorusStage) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
            if (iLinkmicRealTimeChorusStage != null && (joinChorusBtnImage = iLinkmicRealTimeChorusStage.getJoinChorusBtnImage()) != null) {
                return joinChorusBtnImage;
            }
        }
        String str = C0PUK.LIZ;
        return IImageModel.CC.genBy(C0PUK.LIZ);
    }

    public final void Sh() {
        if (this.B != null && Kg() != null) {
            RecyclableWidgetManager recyclableWidgetManagerKg = Kg();
            if (recyclableWidgetManagerKg != null) {
                recyclableWidgetManagerKg.unload(this.B);
            }
            this.B = null;
            this.C = null;
        }
        Disposable second = this.E.getSecond();
        if (second != null && !second.isDisposed()) {
            second.dispose();
            this.E = new Pair<>(null, null);
        }
    }

    public final String uh() {
        List<ILinkmicRealTimeChorusStage> list;
        int iIntValue;
        String themeColor;
        C0PWT value = this.f6791X.wl1().getValue();
        if (value != null && (list = value.LIZJ) != null) {
            Integer num = this.l;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            ILinkmicRealTimeChorusStage iLinkmicRealTimeChorusStage = (ILinkmicRealTimeChorusStage) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
            if (iLinkmicRealTimeChorusStage != null && (themeColor = iLinkmicRealTimeChorusStage.getThemeColor()) != null) {
                return themeColor;
            }
        }
        return "#00FFE0";
    }

    public final void Ig() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0PU6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height;
                    boolean z;
                    int i;
                    boolean zLIZJ = C1503405np.LIZJ();
                    int fullScreenHeight = ScreenUtils.getFullScreenHeight(this.a.context);
                    ViewGroup viewGroup2 = this.a.containerView;
                    if (viewGroup2 != null) {
                        height = viewGroup2.getHeight();
                    } else {
                        height = fullScreenHeight;
                    }
                    int iLIZJ = ScreenUtils.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adapterFold screenHeight = ");
                    sb.append(fullScreenHeight);
                    sb.append(" , containerHeight = ");
                    sb.append(height);
                    sb.append(" , statusBarTransparent = ");
                    sb.append(zLIZJ);
                    sb.append(", statusBarHeight = ");
                    sb.append(iLIZJ);
                    C0AZG.LIZ("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
                    int i2 = fullScreenHeight - height;
                    int i3 = i2 + 10;
                    this.a.getClass();
                    int iLIZJ2 = ScreenUtils.LIZJ();
                    boolean zLIZJ2 = C1503405np.LIZJ();
                    if (iLIZJ2 > i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zLIZJ2 && z) {
                        i = iLIZJ + i3;
                    } else {
                        i = 10;
                    }
                    int iLIZJ3 = C1621630sBy.LIZJ(118.0f) + i;
                    int iLIZJ4 = C1621630sBy.LIZJ(96.0f) + i;
                    int iLIZJ5 = C1621630sBy.LIZJ(438.0f) + i;
                    Guideline guideline = this.a.v;
                    if (guideline != null) {
                        guideline.setGuidelineBegin(iLIZJ3);
                    }
                    UIUtils.updateLayoutMargin(this.a.w, -3, iLIZJ4, -3, -3);
                    Guideline guideline2 = this.a.x;
                    if (guideline2 != null) {
                        guideline2.setGuidelineBegin(iLIZJ5);
                    }
                    RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.a;
                    boolean z2 = realTimeChorusMainViewWidget.G2;
                    ViewGroup viewGroup3 = realTimeChorusMainViewWidget.containerView;
                    if (viewGroup3 != null) {
                        TimonTransmit.android_view_View_post(viewGroup3, new C0PU7(realTimeChorusMainViewWidget, z2));
                    }
                }
            });
        }
        if (!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ()) {
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 == null || (layoutParams2 = viewGroup2.getLayoutParams()) == null) {
                layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams2.height = -1;
            layoutParams2.width = -1;
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 != null) {
                viewGroup3.setTranslationX(0.0f);
            }
            ViewGroup viewGroup4 = this.containerView;
            if (viewGroup4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams2);
                return;
            }
            return;
        }
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 == null || (layoutParams = viewGroup5.getLayoutParams()) == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        layoutParams.height = C1621630sBy.LJIL();
        layoutParams.width = (int) (C1621630sBy.LJIL() * 0.5625f);
        ViewGroup viewGroup6 = this.containerView;
        if (viewGroup6 != null) {
            viewGroup6.setTranslationX((C1621630sBy.LJJI() - layoutParams.width) / 2.0f);
        }
        ViewGroup viewGroup7 = this.containerView;
        if (viewGroup7 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup7, layoutParams);
    }

    public final String Lg() {
        int iIntValue;
        List<ILinkmicRealTimeChorusStage> list;
        int iIntValue2;
        IImageModel enterBtnImage;
        String strLJI;
        C0PWT value = this.f6791X.wl1().getValue();
        if (value != null && (list = value.LIZJ) != null) {
            Integer num = this.l;
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = 0;
            }
            ILinkmicRealTimeChorusStage iLinkmicRealTimeChorusStage = (ILinkmicRealTimeChorusStage) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue2);
            if (iLinkmicRealTimeChorusStage != null && (enterBtnImage = iLinkmicRealTimeChorusStage.getEnterBtnImage()) != null && (strLJI = KtvUtilsKt.LJI(enterBtnImage)) != null) {
                return strLJI;
            }
        }
        Integer num2 = this.l;
        if (num2 != null && (iIntValue = num2.intValue()) != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    return C0PUJ.LIZ;
                }
                return C0PUJ.LIZJ;
            }
            return C0PUJ.LIZIZ;
        }
        return C0PUJ.LIZ;
    }

    public final void Th() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL2;
        IMessageManager value2;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL3;
        IMessageManager value3;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epLJIIL3 = interfaceC1591810rPsLJ.LJIIL()) != null && (value3 = interfaceC1702406epLJIIL3.getValue()) != null) {
            value3.removeMessageListener(MessageType.REAL_TIME_CHORUS_MESSAGE.getIntType(), this);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ2 = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ2 != null && (interfaceC1702406epLJIIL2 = interfaceC1591810rPsLJ2.LJIIL()) != null && (value2 = interfaceC1702406epLJIIL2.getValue()) != null) {
            value2.removeMessageListener(MessageType.KTV_CHORUS_ACTION_MESSAGE.getWsMethod(), this);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ3 = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ3 != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJ3.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(MessageType.LINK_MIC_BIG_EVENT.getWsMethod(), this);
        }
    }

    public final void Bh() {
        KtvModeOrderSongDataContext ktvModeOrderSongDataContext;
        InterfaceC1702506eq interfaceC1702506eq;
        if (this.g1.getFirst() == null) {
            if (((Boolean) KtvSettingHelper.LLIIJI.getValue()).booleanValue()) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
                ci().clear();
            }
            Pair<? extends C1627510sLS, ? extends Disposable> pairLIZ = C183P.LIZ(RealTimeChorusMainViewWidget$initKSongOrderSongDataContextIfNeed$1.INSTANCE);
            this.g1 = pairLIZ;
            C1627510sLS first = pairLIZ.getFirst();
            if (first instanceof KtvModeOrderSongDataContext) {
                ktvModeOrderSongDataContext = (KtvModeOrderSongDataContext) first;
                if (ktvModeOrderSongDataContext != null) {
                    C183Q.LIZ(RealTimeChorusMainViewWidget$initKSongOrderSongDataContextIfNeed$2.INSTANCE, ktvModeOrderSongDataContext);
                }
            } else {
                ktvModeOrderSongDataContext = null;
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
                    KtvModeOrderSongDataContext.f.getClass();
                    InterfaceC271390Ada interfaceC271390AdaLIZIZ = KtvModeOrderSongDataContext.Companion.LIZIZ();
                    InterfaceC655600Pgp interfaceC655600PgpLIZJ = KtvModeOrderSongDataContext.Companion.LIZJ();
                    int i = C648950PQs.g;
                    InterfaceC655010Pfs interfaceC655010Pfs = (InterfaceC655010Pfs) new ViewModelProvider(this, new C649770PTw(interfaceC271390AdaLIZIZ, interfaceC655600PgpLIZJ, C269920AbD.LIZ())).get(KtvModeOrderSongViewModel.class);
                    interfaceC655010Pfs.initData();
                    interfaceC1702406epZk1.LIZLLL(interfaceC655010Pfs);
                }
            }
            KtvModeOrderSongDataContext.f.getClass();
            kSongOrderSongHandler.LIZ = KtvModeOrderSongDataContext.Companion.LIZ();
            kSongOrderSongHandler.LIZIZ = KtvModeOrderSongDataContext.Companion.LIZIZ();
            if (ktvModeOrderSongDataContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvModeOrderSongDataContext.e.LIZ(ktvModeOrderSongDataContext, KtvModeOrderSongDataContext.g[3])) != null) {
                interfaceC1702506eq.LIZLLL(C269760Aax.LIZ(this));
            }
        }
    }

    public final boolean Dh() {
        Object obj;
        boolean z;
        C0CF1 c0cf1LIZ;
        C650240PVr c650240PVr = this.T2;
        C0PV8 c0pv8 = null;
        if (c650240PVr != null) {
            obj = c650240PVr.LIZIZ;
        } else {
            obj = null;
        }
        if (obj instanceof C0PV8) {
            c0pv8 = (C0PV8) obj;
        }
        if (c0pv8 == null) {
            C0AZG.LIZ("RealTimeChorusMainViewWidget", "lastSeiResult == null");
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ2 = C0CC3.LIZ();
            if (((c0cf1LIZ2 == null || !c0cf1LIZ2.isEngineOn()) && !C270760AcZ.LJIIIIZZ()) || C269950AbG.LIZ(this.f6791X) != null) {
                return false;
            }
            C0AZG.LIZ("RealTimeChorusMainViewWidget", "singer show preview song");
            return true;
        }
        if ((c0pv8.LIZLLL() == 1 && c0pv8.LJJIIJ() == 0) || c0pv8.LIZLLL() == 2 || c0pv8.LIZLLL() == 6) {
            return true;
        }
        C0CF1.LLLIIIIL.getClass();
        C0CF1 c0cf1LIZ3 = C0CC3.LIZ();
        if (c0cf1LIZ3 != null && c0cf1LIZ3.isEngineOn()) {
            z = true;
        } else {
            z = false;
        }
        if ((z || C270760AcZ.LJIIIIZZ()) && C269950AbG.LIZ(this.f6791X) == null) {
            C0AZG.LIZ("RealTimeChorusMainViewWidget", "singer show preview song, ignore sei");
            return true;
        }
        if (!((Boolean) KtvSettingHelper.LLIIIL.getValue()).booleanValue() || ((((c0cf1LIZ = C0CC3.LIZ()) == null || !c0cf1LIZ.isEngineOn()) && !C270760AcZ.LJIIIIZZ()) || C269950AbG.LIZ(this.f6791X) != null)) {
            return false;
        }
        C0AZG.LIZ("RealTimeChorusMainViewWidget", "singer show preview song, ignore sei");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager Kg() {
        /*
            r5 = this;
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = r5.y1
            if (r0 != 0) goto L37
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvSettingHelper.LJII()
            r3 = 0
            if (r0 == 0) goto L87
            android.content.Context r4 = r5.context
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L7d
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto L7d
        L15:
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L7b
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
        L1b:
            androidx.fragment.app.Fragment r2 = X.C0CFI.LIZ(r4)
            if (r2 == 0) goto L38
            com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper r1 = com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper.INSTANCE
            androidx.fragment.app.FragmentManager r0 = r2.getChildFragmentManager()
            boolean r0 = r1.isExecutingActions(r0)
            if (r0 != 0) goto L38
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.GV(r2, r0)
        L33:
            r5.y1 = r3
        L35:
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = r5.y1
        L37:
            return r0
        L38:
            if (r4 == 0) goto L4d
            com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper r1 = com.bytedance.android.livesdk.ktvimpl.base.util.FragmentManagerHelper.INSTANCE
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            boolean r0 = r1.isExecutingActions(r0)
            if (r0 != 0) goto L4d
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.of(r4, r0)
            goto L33
        L4d:
            if (r2 == 0) goto L79
            androidx.fragment.app.FragmentManager r0 = r2.getChildFragmentManager()
            if (r0 == 0) goto L79
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto L79
            java.util.Iterator r2 = r0.iterator()
        L5f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager
            if (r0 == 0) goto L5f
        L6d:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
        L6f:
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager
            if (r0 == 0) goto L33
            r3 = r1
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r3 = (com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager) r3
            goto L33
        L77:
            r1 = r3
            goto L6d
        L79:
            r1 = r3
            goto L6f
        L7b:
            r4 = r3
            goto L1b
        L7d:
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r4 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            goto L15
        L87:
            android.content.Context r1 = r5.context
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto La1
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto La1
        L91:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L98
            r3 = r1
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
        L98:
            android.view.View r0 = r5.contentView
            com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager r0 = com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager.of(r3, r0)
            r5.y1 = r0
            goto L35
        La1:
            com.bytedance.android.live.core.utils.ActivityUtil r0 = com.bytedance.android.live.core.utils.ActivityUtil.LIZ
            r0.getClass()
            android.app.Activity r1 = com.bytedance.android.live.core.utils.ActivityUtil.LIZLLL()
            goto L91
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget.Kg():com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager");
    }

    public final void Xh() {
        C0PVZ curState;
        boolean zLJJIIZ;
        MusicPanel musicPanelLIZIZ;
        MusicPanel musicPanelLIZIZ2;
        KtvCoreViewModel ktvCoreViewModel = this.M;
        KtvMusic music = null;
        if (ktvCoreViewModel != null) {
            curState = ktvCoreViewModel.getCurState();
        } else {
            curState = null;
        }
        C311420C2n.c.getClass();
        int iLIZIZ = C648770PQa.LIZIZ();
        if (curState != null && (musicPanelLIZIZ2 = curState.LIZIZ()) != null) {
            zLJJIIZ = KtvUtilsKt.LJJIIZ(musicPanelLIZIZ2);
        } else {
            zLJJIIZ = true;
        }
        if (!(curState instanceof C0PWA) && !(curState instanceof C0PWE) && !(curState instanceof C0PWB)) {
            if (curState != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
                music = musicPanelLIZIZ.getMusic();
            }
            Rh(music);
            return;
        }
        if (zLJJIIZ && (iLIZIZ == 1 || iLIZIZ == 2)) {
            if (this.K != null || this.L) {
                return;
            }
            this.L = true;
            RealTimeChorusMidiWidget realTimeChorusMidiWidget = new RealTimeChorusMidiWidget(this.f6791X, this.C1, this);
            realTimeChorusMidiWidget.i = new ALambdaS846S0100000_15(this, 486);
            this.K = realTimeChorusMidiWidget;
            RecyclableWidgetManager recyclableWidgetManagerKg = Kg();
            if (recyclableWidgetManagerKg != null) {
                recyclableWidgetManagerKg.load(R.id.dkw, (Widget) this.K, true);
            }
            RealTimeChorusSingerInfoView realTimeChorusSingerInfoView = this.s;
            if (realTimeChorusSingerInfoView == null) {
                return;
            }
            realTimeChorusSingerInfoView.setGetCurUserChorusDataCB(new ALambdaS846S0100000_15(this, 487));
            return;
        }
        MusicPanel musicPanelLIZIZ3 = curState.LIZIZ();
        if (musicPanelLIZIZ3 != null) {
            music = musicPanelLIZIZ3.getMusic();
        }
        Rh(music);
    }

    public final void Kh() {
        KtvCoreViewModel ktvCoreViewModel;
        C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> c909610ZfYZk1;
        WidgetManager widgetManager;
        KtvRoomAnchorController ktvRoomAnchorController;
        C0CBI c0cbiLJLJLJ;
        C654240Ped c654240Ped;
        ALogger.i("RealTimeChorusMainViewWidget", "releaseLiveRoomResource");
        this.p2 = true;
        try {
            if (KtvSettingHelper.LIZIZ().booleanValue() && (c654240Ped = this.Q) != null) {
                c654240Ped.LJI(false, false);
            }
            RTChorusMidiRtsManager rTChorusMidiRtsManager = this.C1;
            if (rTChorusMidiRtsManager != null) {
                C0C8G c0c8g = (C0C8G) rTChorusMidiRtsManager.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
                if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
                    c0cbiLJLJLJ.LJJLJ(rTChorusMidiRtsManager.LJ);
                }
                ((ArrayList) rTChorusMidiRtsManager.LIZJ).clear();
                rTChorusMidiRtsManager.LIZLLL = null;
                Disposable disposable = rTChorusMidiRtsManager.LIZIZ;
                if (disposable != null) {
                    if (!disposable.isDisposed()) {
                        disposable.dispose();
                    }
                    rTChorusMidiRtsManager.LIZIZ = null;
                }
            }
            this.C1 = null;
            this.v1 = null;
            this.c = null;
            RealTimeChorusOperateView realTimeChorusOperateView = this.u;
            if (realTimeChorusOperateView != null) {
                realTimeChorusOperateView.a.clear();
            }
            Jb();
            Uh(true);
            RealTimeChorusOperateView realTimeChorusOperateView2 = this.u;
            if (realTimeChorusOperateView2 != null) {
                realTimeChorusOperateView2.setJoiningChorus(false);
            }
            C0PV5 c0pv5 = this.H0;
            if (c0pv5 != null && c0pv5.getRoomEntity() != null && !this.H0.isAnchor() && this.f6791X.Fl1()) {
                this.f6791X.Ml1(false);
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.removeObserver(this);
            }
            if (((Boolean) KtvSettingHelper.LIZLLL.getValue()).booleanValue()) {
                KtvSingerViewModel ktvSingerViewModel = this.x1;
                if ((ktvSingerViewModel instanceof KtvSingerViewModel) && ktvSingerViewModel != null) {
                    ktvSingerViewModel.onCleared();
                }
            }
            InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1 = this.f6791X.vl1();
            if (interfaceC1162704ZyVl1 != null) {
                interfaceC1162704ZyVl1.setValue(null);
            }
            this.x1 = null;
            KtvCoreViewModel ktvCoreViewModel2 = this.M;
            if (ktvCoreViewModel2 != null && (ktvRoomAnchorController = ktvCoreViewModel2.p) != null) {
                ktvRoomAnchorController.LJIIIIZZ();
            }
            KtvCoreViewModel ktvCoreViewModel3 = this.M;
            if (ktvCoreViewModel3 != null) {
                ktvCoreViewModel3.p = null;
            }
            Hh(false);
            Widget.WidgetCallback widgetCallback = this.widgetCallback;
            if (widgetCallback != null && (widgetManager = widgetCallback.getWidgetManager()) != null) {
                widgetManager.dataCenter = null;
            }
            RecyclableWidgetManager recyclableWidgetManager = this.y1;
            if (recyclableWidgetManager != null) {
                recyclableWidgetManager.dataCenter = null;
            }
            Disposable disposable2 = this.f6792Y;
            if (disposable2 != null && !disposable2.isDisposed()) {
                disposable2.dispose();
            }
            RTChorusLogView rTChorusLogView = this.y;
            if (rTChorusLogView != null) {
                rTChorusLogView.e.dispose();
            }
            this.f6790O = false;
            if (((Boolean) KtvSettingHelper.LJIJI.getValue()).booleanValue() && (ktvCoreViewModel = this.M) != null && (c909610ZfYZk1 = ktvCoreViewModel.Zk1()) != null) {
                xh(c909610ZfYZk1);
            }
            Th();
            WidgetManager widgetManager2 = this.subWidgetManager;
            if (widgetManager2 != null) {
                widgetManager2.unload(this.H2);
            }
            this.H2 = null;
            Jg();
            Disposable second = this.g1.getSecond();
            if (second != null && !second.isDisposed()) {
                second.dispose();
                this.g1 = new Pair<>(null, null);
            }
            Disposable second2 = this.p1.getSecond();
            if (second2 != null && !second2.isDisposed()) {
                second2.dispose();
                this.p1 = new Pair<>(null, null);
            }
            this.P0.clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.rea17", "rellivrores2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
        DataCenter dataCenter;
        if (((Boolean) KtvSettingHelper.LIZ.getValue()).booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("ktv_chorus_scene_widget", null);
        }
        if (!this.r) {
            boolean z = true;
            this.r = true;
            ALogger.i("RealTimeChorusMainViewWidget", "onBizDestory");
            this.H1.LIZLLL(new C0PUR());
            try {
                StringBuilder sb = new StringBuilder("releaseAllResource ");
                if (this.dataCenter != null) {
                    z = false;
                }
                sb.append(z);
                ALogger.i("RealTimeChorusMainViewWidget", sb.toString());
                C0PSH c0psh = this.L1;
                if (c0psh != null) {
                    c0psh.a.setCurrentState(Lifecycle.State.DESTROYED);
                }
                if (((Boolean) KtvSettingHelper.LJI.getValue()).booleanValue()) {
                    this.L1 = null;
                    this.q = false;
                }
                Kh();
                Disposable disposable = this.Z;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                Hh(false);
                Sh();
                IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                if (iKtvService != null) {
                    iKtvService.setKtvContext(null);
                }
                this.f6791X.Zk1();
                KtvCoreViewModel ktvCoreViewModel = this.M;
                if (ktvCoreViewModel != null) {
                    ktvCoreViewModel.onCleared();
                }
                KtvCoreViewModel ktvCoreViewModel2 = this.M;
                if (ktvCoreViewModel2 != null) {
                    ktvCoreViewModel2.M61(this.G3);
                }
                this.M = null;
                C654420Pev c654420Pev = this.f6791X.i;
                c654420Pev.LIZIZ.clear();
                c654420Pev.LIZ = null;
                this.P0.clear();
                this.V0.clear();
                this.H3.clear();
                RTChorusMusicInfoView rTChorusMusicInfoView = this.f6794t;
                if (rTChorusMusicInfoView != null) {
                    rTChorusMusicInfoView.D1();
                    rTChorusMusicInfoView.o = null;
                    rTChorusMusicInfoView.n.clear();
                }
                FrameLayout frameLayout = this.G;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                MvLyricWidget mvLyricWidget = this.F;
                if (mvLyricWidget != null) {
                    mvLyricWidget.LJIIJ();
                }
                C654240Ped c654240Ped = this.Q;
                if (c654240Ped != null) {
                    HybridCard hybridCard = c654240Ped.g;
                    if (hybridCard != null) {
                        hybridCard.release();
                        ViewGroup viewGroup = c654240Ped.a;
                        if (viewGroup != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hybridCard);
                        }
                    }
                    HybridCard hybridCard2 = c654240Ped.h;
                    if (hybridCard2 != null) {
                        hybridCard2.release();
                        ViewGroup viewGroup2 = c654240Ped.b;
                        if (viewGroup2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, hybridCard2);
                        }
                    }
                }
                this.f6791X.Cl1().getValue().LJI(this);
                MessageHub messageHub = this.R;
                if (messageHub != null) {
                    messageHub.removeMessageListener(MessageType.REAL_TIME_CHORUS_MESSAGE.getIntType(), this);
                }
                this.R = null;
                C0PUS c0pus = this.n;
                Disposable disposable2 = c0pus.LIZ;
                if (disposable2 != null && disposable2.isDisposed()) {
                    disposable2.dispose();
                }
                c0pus.LIZ = null;
                if (KtvSettingHelper.LJIILIIL().booleanValue()) {
                    RecyclableWidgetManager recyclableWidgetManager = this.y1;
                    if (recyclableWidgetManager != null) {
                        recyclableWidgetManager.contentView = null;
                    }
                    this.y1 = null;
                    this.contentView = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.rea17", "relalres2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032 A[PHI: r6
      0x0032: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:15:0x0030, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r6
      0x003a: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:15:0x0030, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Oh() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget.Oh():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wh() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget.wh():void");
    }

    @Override // X.InterfaceC654430Pew
    public final void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.P3 = function2;
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return true;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Ig();
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Ud(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new EPointF(-1.0f, -1.0f);
    }

    public static int vh(boolean z) {
        if (!C0Q6W.LJJJLIIL()) {
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guestMicSeatPublicScreenHeight, hasFixedGuest: ");
        sb.append(z);
        ALogger.i("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
        if (!z) {
            return 0;
        }
        return UtilityKotlinExtentionsKt.LJIIJ(((Number) C0Q6W.T0.getValue(null, C0Q6W.LIZ[329])).intValue());
    }

    public final void Lh(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetChorusDress source: ");
        sb.append(str);
        ALogger.i("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
        this.f6791X.xl1().setValue(null);
        this.f6791X.wl1().setValue(null);
    }

    public final void Qh(MusicPanel musicPanel) {
        C0PYB.LIZ.getClass();
        final C0PYA c0pyaLIZIZ = C0PYB.LIZIZ(musicPanel);
        C0AZG.LIZ("RealTimeChorusMainViewWidget", "sendSingerBeginSing, LyricsReaderHelper.parse");
        C0PRG.LIZIZ.LJJJJJL(musicPanel);
        View view = this.contentView;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0PUt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KtvCoreViewModel ktvCoreViewModel = this.a.M;
                    if (ktvCoreViewModel != null) {
                        ktvCoreViewModel.aQ(new C0PVW(c0pyaLIZIZ.LIZJ), "RealTimeChorusMainViewWidget");
                    }
                }
            }, 100L);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 135538046 && key.equals("data_dynamic_show_emoji_panel")) {
            String str = (String) kVData.getData();
            if (str == null) {
                str = "";
            }
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ != null) {
                c0cf1LIZ.openEmojiDialog(str, "dynamic");
            }
        }
    }

    public final void Hh(boolean z) {
        Disposable second;
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        if (z) {
            if (this.u1 == null) {
                this.u1 = C183P.LIZ(RealTimeChorusMainViewWidget$loadKtvRoomContext$1.INSTANCE);
                this.f6791X.Hl1().setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (this.u1 == null) {
            return;
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null) {
            interfaceC1162704ZyDl1.setValue(null);
        }
        Pair<C650040PUx, ? extends Disposable> pair = this.u1;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
        }
        this.u1 = null;
        this.f6791X.Hl1().setValue(Boolean.FALSE);
    }

    public final void Uh(boolean z) {
        TextView textView;
        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView = this.s;
        int i = 0;
        if (realTimeChorusSingerInfoView != null) {
            if (z) {
                ImageView imageView = realTimeChorusSingerInfoView.i;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                View view = realTimeChorusSingerInfoView.g;
                if (view != null) {
                    view.setVisibility(8);
                }
                TextView textView2 = realTimeChorusSingerInfoView.h;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            } else {
                ImageView imageView2 = realTimeChorusSingerInfoView.i;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                View view2 = realTimeChorusSingerInfoView.g;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                TextView textView3 = realTimeChorusSingerInfoView.h;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
        }
        RTChorusMusicInfoView rTChorusMusicInfoView = this.f6794t;
        if (rTChorusMusicInfoView != null && (textView = rTChorusMusicInfoView.h) != null) {
            if (z) {
                i = 4;
            }
            textView.setVisibility(i);
        }
    }

    public final void Vh(C0PV5 entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDataEntity:");
        sb.append(entity);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(RealTimeChorusMainViewWidget.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
        C0PUC c0puc = this.L0;
        c0puc.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("dataEntity change:");
        sb3.append(entity);
        ALogger.i("DataEntityInvocationHandler", StringBuilderCache.release(sb3));
        c0puc.a = entity;
    }

    public final void Rh(KtvMusic ktvMusic) {
        Long lValueOf;
        double dIg;
        RealTimeChorusMidiViewModel realTimeChorusMidiViewModel;
        C648980PQv c648980PQv;
        List<MusicPanel> listFl1;
        MusicPanel musicPanel;
        RealTimeChorusInfo realTimeChorusInfo;
        if (this.K != null) {
            int i = 0;
            this.L = false;
            C648950PQs c648950PQsTh = th();
            String str = null;
            if (c648950PQsTh != null && (listFl1 = c648950PQsTh.fl1()) != null && (musicPanel = (MusicPanel) KtvUtilsKt.LJJIJLIJ(0, listFl1)) != null && (realTimeChorusInfo = musicPanel.getRealTimeChorusInfo()) != null) {
                lValueOf = Long.valueOf(realTimeChorusInfo.getChorusID());
            } else {
                lValueOf = null;
            }
            RealTimeChorusMidiWidget realTimeChorusMidiWidget = this.K;
            if (realTimeChorusMidiWidget != null && (c648980PQv = realTimeChorusMidiWidget.f6804m) != null) {
                str = c648980PQv.LIZIZ;
            }
            long j = KtExtFunsKt.parseLong(str);
            if (lValueOf != null && j == lValueOf.longValue()) {
                RealTimeChorusMidiWidget realTimeChorusMidiWidget2 = this.K;
                double d = 0.0d;
                if (realTimeChorusMidiWidget2 != null) {
                    dIg = realTimeChorusMidiWidget2.Ig();
                } else {
                    dIg = 0.0d;
                }
                this.b2 = dIg;
                RealTimeChorusMidiWidget realTimeChorusMidiWidget3 = this.K;
                if (realTimeChorusMidiWidget3 != null && (realTimeChorusMidiViewModel = realTimeChorusMidiWidget3.e) != null) {
                    d = realTimeChorusMidiViewModel.c;
                }
                this.g2 = d;
            }
            FrameLayout frameLayout = this.f6789J;
            if (frameLayout != null) {
                AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(frameLayout);
                animatorBuilderLIZ.LIZIZ();
                LiveAnimator liveAnimator = animatorBuilderLIZ.LIZ;
                liveAnimator.LIZIZ = 200L;
                liveAnimator.LJIIIIZZ = new C0QBB() { // from class: X.0PU9
                    @Override // X.C0QBB
                    public final void onStop() {
                        FrameLayout frameLayout2 = this.LIZ.f6789J;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(8);
                        }
                        RecyclableWidgetManager recyclableWidgetManagerKg = this.LIZ.Kg();
                        if (recyclableWidgetManagerKg != null) {
                            recyclableWidgetManagerKg.unload(this.LIZ.K);
                        }
                        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.LIZ;
                        realTimeChorusMainViewWidget.K = null;
                        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView = realTimeChorusMainViewWidget.s;
                        if (realTimeChorusSingerInfoView != null) {
                            realTimeChorusSingerInfoView.setGetCurUserChorusDataCB(null);
                        }
                    }
                };
                animatorBuilderLIZ.LJ();
            }
            RTChorusMusicInfoView rTChorusMusicInfoView = this.f6794t;
            if (rTChorusMusicInfoView != null) {
                C0PV9.LIZ.getClass();
                if (!C0PV9.LIZLLL(ktvMusic)) {
                    i = 3;
                } else if (this.W != 0) {
                    i = 1;
                }
                rTChorusMusicInfoView.E1(i);
            }
        }
    }

    public final void ai(MusicPanel musicPanel) {
        MusicPanel musicPanel2;
        String strLJJIIJ;
        long jLIZIZ;
        String title;
        List<MusicPanel> listFl1;
        Object next;
        C648950PQs c648950PQsTh = th();
        int i = 1;
        KtvMusic music = null;
        if (c648950PQsTh != null && (listFl1 = c648950PQsTh.fl1()) != null) {
            Iterator<T> it = listFl1.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((MusicPanel) next).getMusicId() == musicPanel.getMusicId()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            musicPanel2 = (MusicPanel) next;
        } else {
            musicPanel2 = null;
        }
        String str = "";
        if (StringUtils.isEmpty(musicPanel.getTitle())) {
            Object[] objArr = new Object[1];
            if (musicPanel2 != null && (title = musicPanel2.getTitle()) != null) {
                str = title;
            }
            objArr[0] = str;
            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae70, objArr);
        } else {
            Object[] objArr2 = new Object[1];
            String title2 = musicPanel.getTitle();
            if (title2 != null) {
                str = title2;
            }
            objArr2[0] = str;
            strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae70, objArr2);
        }
        if (musicPanel.getMusic().LJIIJJI() == 0) {
            KtvMusic.Companion companion = KtvMusic.I;
            if (musicPanel2 != null) {
                music = musicPanel2.getMusic();
            }
            companion.getClass();
            jLIZIZ = KtvMusic.Companion.LIZIZ(music);
        } else {
            KtvMusic.Companion companion2 = KtvMusic.I;
            KtvMusic music2 = musicPanel.getMusic();
            companion2.getClass();
            jLIZIZ = KtvMusic.Companion.LIZIZ(music2);
        }
        Pair pair = new Pair(strLJJIIJ, Long.valueOf(jLIZIZ));
        String musicTitle = (String) pair.getFirst();
        long jLongValue = ((Number) pair.getSecond()).longValue();
        RTChorusMusicInfoView rTChorusMusicInfoView = this.f6794t;
        if (rTChorusMusicInfoView != null) {
            Intrinsics.checkNotNullParameter(musicTitle, "musicTitle");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showSongInfo ");
            sb.append(musicTitle);
            C0AZG.LIZ("RTChorusMusicInfoView", StringBuilderCache.release(sb));
            rTChorusMusicInfoView.H1(musicTitle);
            rTChorusMusicInfoView.I1(jLongValue * 1000);
        }
        RTChorusMusicInfoView rTChorusMusicInfoView2 = this.f6794t;
        if (rTChorusMusicInfoView2 != null) {
            C0PV9 c0pv9 = C0PV9.LIZ;
            KtvMusic music3 = musicPanel.getMusic();
            c0pv9.getClass();
            if (!C0PV9.LIZLLL(music3)) {
                i = 3;
            } else if (this.K != null && !this.p2) {
                i = 2;
            }
            rTChorusMusicInfoView2.E1(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    @Override // X.C0PU8, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r6) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget.onLoad(java.lang.Object[]):void");
    }

    public final void Ah(boolean z) {
        InterfaceC1702406ep<InterfaceC648780PQb> interfaceC1702406epZk1;
        InterfaceC648780PQb value;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        RecyclableWidgetManager recyclableWidgetManagerKg;
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.setKtvContext(this.f6791X);
        }
        if (!z) {
            DataCenter dataCenter = this.H0.getDataCenter();
            InterfaceC639450Ovs value2 = null;
            if (dataCenter != null) {
                Widget.WidgetCallback widgetCallback = this.widgetCallback;
                if (widgetCallback != null && widgetCallback.getWidgetManager().dataCenter == null) {
                    this.widgetCallback.getWidgetManager().dataCenter = dataCenter;
                }
                RecyclableWidgetManager recyclableWidgetManagerKg2 = Kg();
                if ((recyclableWidgetManagerKg2 == null || recyclableWidgetManagerKg2.dataCenter == null) && (recyclableWidgetManagerKg = Kg()) != null) {
                    recyclableWidgetManagerKg.dataCenter = dataCenter;
                }
            }
            Hh(true);
            if (this.H0.isAnchor()) {
                InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null) {
                    value2 = liveStream.getValue();
                }
                this.V.LJ = value2;
            }
        }
        this.f6791X.tl1().setValue(this.V);
        if (!z) {
            if (this.p1.getFirst() == null) {
                Pair<? extends C0PS0, ? extends Disposable> pairLIZ = C183P.LIZ(RealTimeChorusMainViewWidget$initKtvRoomOrderedSongDataContextIfNeed$1.INSTANCE);
                this.p1 = pairLIZ;
                C0PS0 first = pairLIZ.getFirst();
                if (first != null) {
                    C183Q.LIZ(C648950PQs.class, first);
                }
            }
            Bh();
            Ch();
            C311420C2n.c.getClass();
            C311420C2n c311420C2nLIZ = C648770PQa.LIZ();
            if (c311420C2nLIZ != null && (interfaceC1702406epZk1 = c311420C2nLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
                value.J9();
            }
        }
        if (this.M == null) {
            ALogger.i("RealTimeChorusMainViewWidget", "initKtvCoreViewModel");
            KtvCoreViewModel ktvCoreViewModel = new KtvCoreViewModel(this.V, this.H0, this.f6791X);
            ktvCoreViewModel.c.ol1().setValue(ktvCoreViewModel);
            this.M = ktvCoreViewModel;
            ktvCoreViewModel.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), this.G3, true);
        }
        if (!z && this.x1 == null) {
            ALogger.i("RealTimeChorusMainViewWidget", "initKtvSingerViewModel");
            KtvCoreViewModel ktvCoreViewModel2 = this.M;
            if (ktvCoreViewModel2 != null) {
                this.x1 = new KtvSingerViewModel(this.V, this.H0, ktvCoreViewModel2);
            }
            this.f6791X.vl1().setValue(this.x1);
        }
        if (!this.k) {
            this.k = true;
            RxUtilKt.LIZIZ(this.f6791X.wl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 681), 299)), this.V0);
        }
    }

    public final void Jh(String source) throws JSONException {
        final C654240Ped c654240Ped;
        Integer numValueOf;
        Integer numValueOf2;
        Set setKeySet;
        Set setKeySet2;
        Intrinsics.checkNotNullParameter(source, "source");
        final MessageHub messageHub = this.R;
        if (messageHub != null && (c654240Ped = this.Q) != null) {
            final ALambdaS952S0100000_15 aLambdaS952S0100000_15 = new ALambdaS952S0100000_15(this, 83);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerMethods ;; source == ");
            sb.append(source);
            sb.append(", ");
            sb.append(c654240Ped.h);
            ALogger.i("RealTimeChorusMicHybridCardManager", StringBuilderCache.release(sb));
            c654240Ped.LIZLLL(messageHub);
            c654240Ped.LJ();
            c654240Ped.j.dispose();
            c654240Ped.i.dispose();
            c654240Ped.i = C654240Ped.LIZIZ(c654240Ped.g);
            c654240Ped.j = C654240Ped.LIZIZ(c654240Ped.h);
            Map<String, Map<String, List<Object>>> map = c654240Ped.k;
            HybridCard hybridCard = c654240Ped.g;
            final Function2 function2 = null;
            if (hybridCard != null) {
                numValueOf = Integer.valueOf(hybridCard.hashCode());
            } else {
                numValueOf = null;
            }
            Map map2 = (Map) ((LinkedHashMap) map).get(String.valueOf(numValueOf));
            if (map2 != null && (setKeySet2 = map2.keySet()) != null) {
                setKeySet2.clear();
            }
            Map<String, Map<String, List<Object>>> map3 = c654240Ped.k;
            HybridCard hybridCard2 = c654240Ped.h;
            if (hybridCard2 != null) {
                numValueOf2 = Integer.valueOf(hybridCard2.hashCode());
            } else {
                numValueOf2 = null;
            }
            Map map4 = (Map) ((LinkedHashMap) map3).get(String.valueOf(numValueOf2));
            if (map4 != null && (setKeySet = map4.keySet()) != null) {
                setKeySet.clear();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", "event_party_ktv_register_wrds");
            HybridCard hybridCard3 = c654240Ped.g;
            if (hybridCard3 != null) {
                hybridCard3.sendJsEvent("event_party_ktv_register_wrds", jSONObject);
            }
            HybridCard hybridCard4 = c654240Ped.h;
            if (hybridCard4 != null) {
                hybridCard4.sendJsEvent("event_party_ktv_register_wrds", jSONObject);
            }
            c654240Ped.LIZJ();
            HybridCard hybridCard5 = c654240Ped.g;
            if (hybridCard5 != null) {
                final String strValueOf = String.valueOf(Integer.valueOf(hybridCard5.hashCode()));
                final Map<String, Map<String, List<Object>>> map5 = c654240Ped.k;
                hybridCard5.registerMethod("registerWrds", new BaseStatefulMethod.Provider() { // from class: X.0PiD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C670610QCa(messageHub, aLambdaS952S0100000_15, strValueOf, map5);
                    }
                });
            }
            HybridCard hybridCard6 = c654240Ped.g;
            if (hybridCard6 != null) {
                hybridCard6.registerMethod("updateLinkmicStatus", new C0PUN(true, c654240Ped));
            }
            HybridCard hybridCard7 = c654240Ped.g;
            if (hybridCard7 != null) {
                hybridCard7.registerMethod("reportAggregateALog", C306290Bsm.a);
            }
            HybridCard hybridCard8 = c654240Ped.g;
            if (hybridCard8 != null) {
                if (hybridCard8 instanceof AnnieXLiveCard) {
                    hybridCard8.registerMethod("registerMessage", new BaseStatefulMethod.Provider() { // from class: X.0PUH
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C0Q4O(c654240Ped.e, messageHub);
                        }
                    });
                } else {
                    hybridCard8.registerMethod("registerMessage", new BaseStatefulMethod.Provider(c654240Ped, messageHub) { // from class: com.bytedance.android.livesdk.ktvimpl.realtimechorus.lynx.RealTimeChorusMicHybridCardManager$registerMethods$2
                        public final Lazy a;

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod<?, ?> provideMethod() {
                            return (BaseStatefulMethod) this.a.getValue();
                        }

                        {
                            this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS540S0200000_15(c654240Ped, messageHub, 62));
                        }
                    });
                }
            }
            HybridCard hybridCard9 = c654240Ped.g;
            if (hybridCard9 != null) {
                hybridCard9.registerMethod("registerMessageLatch", new C0PUF(new DataCenter()));
            }
            HybridCard hybridCard10 = c654240Ped.h;
            if (hybridCard10 != null) {
                final String strValueOf2 = String.valueOf(Integer.valueOf(hybridCard10.hashCode()));
                final Map<String, Map<String, List<Object>>> map6 = c654240Ped.k;
                hybridCard10.registerMethod("registerWrds", new BaseStatefulMethod.Provider() { // from class: X.0PiD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C670610QCa(messageHub, function2, strValueOf2, map6);
                    }
                });
            }
            HybridCard hybridCard11 = c654240Ped.h;
            if (hybridCard11 != null) {
                hybridCard11.registerMethod("updateLinkmicStatus", new C0PUN(true, c654240Ped));
            }
        }
        MessageHub messageHub2 = this.R;
        if (messageHub2 != null) {
            messageHub2.addMessageListener(MessageType.REAL_TIME_CHORUS_MESSAGE.getIntType(), this);
        }
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) throws JSONException {
        String strCurrentUidString;
        Float fValueOf;
        String strLJI;
        String strLJII;
        String strLJI2;
        Intrinsics.checkNotNullParameter(result, "result");
        this.T2 = result;
        C0PVZ curState = null;
        if (result.LIZIZ instanceof C0PUA) {
            try {
                C0PV5 c0pv5 = this.H0;
                if (c0pv5 != null) {
                    strCurrentUidString = c0pv5.currentUidString();
                } else {
                    strCurrentUidString = null;
                }
                if (((C0PUA) result.LIZIZ).LIZIZ() != null) {
                    Iterator it = ((ArrayList) this.U).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(String.valueOf(((UserChorusInfo) next).getUserId()), strCurrentUidString)) {
                            if (next == null) {
                                break;
                            }
                        }
                    }
                    C654240Ped c654240Ped = this.Q;
                    if (c654240Ped != null) {
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("midiUsers", new JSONArray(String.valueOf(((C0PUA) result.LIZIZ).LIZIZ())));
                        RealTimeChorusMidiWidget realTimeChorusMidiWidget = this.K;
                        if (realTimeChorusMidiWidget != null) {
                            fValueOf = Float.valueOf((float) realTimeChorusMidiWidget.Ig());
                        } else {
                            fValueOf = null;
                        }
                        c654240Ped.LIZ(arrayList, jSONObject, fValueOf);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.rea17", "oseires", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if (abstractC650230PVq instanceof C0PV8) {
            C269910AbC c269910AbCLJIL = ((C0PV8) abstractC650230PVq).LJIL();
            String str = "";
            if (c269910AbCLJIL == null || (strLJI = c269910AbCLJIL.LJI()) == null) {
                strLJI = "";
            }
            C269910AbC c269910AbCLJIL2 = ((C0PV8) result.LIZIZ).LJIL();
            if (c269910AbCLJIL2 == null || (strLJII = c269910AbCLJIL2.LJII()) == null) {
                strLJII = "";
            }
            long jLJIIIZ = ((C0PV8) result.LIZIZ).LJIIIZ();
            if (!StringUtils.isEmpty(strLJI)) {
                Object[] objArr = new Object[1];
                C269910AbC c269910AbCLJIL3 = ((C0PV8) result.LIZIZ).LJIL();
                if (c269910AbCLJIL3 != null && (strLJI2 = c269910AbCLJIL3.LJI()) != null) {
                    str = strLJI2;
                }
                objArr[0] = str;
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae70, objArr);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                RTChorusMusicInfoView rTChorusMusicInfoView = this.f6794t;
                if (rTChorusMusicInfoView != null) {
                    rTChorusMusicInfoView.H1(strLJJIIJ);
                }
                if (jLJIIIZ != 0) {
                    String strValueOf = String.valueOf(jLJIIIZ);
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    C648850PQi.LJI = strValueOf;
                }
                C648850PQi.LJFF = strLJI;
            }
            if (this.o != jLJIIIZ || !Intrinsics.areEqual(this.p, strLJII)) {
                this.o = jLJIIIZ;
                this.p = strLJII;
                C654240Ped c654240Ped2 = this.Q;
                if (c654240Ped2 != null) {
                    c654240Ped2.LJFF(strLJI, String.valueOf(jLJIIIZ));
                }
            }
        }
        if (!this.P2) {
            this.P2 = true;
        }
        C0PX7 c0px7 = this.H;
        if (c0px7 != null) {
            c0px7.ad(result);
        }
        if (KtvSettingHelper.LJIJ() && Dh()) {
            KtvCoreViewModel ktvCoreViewModel = this.M;
            if (ktvCoreViewModel != null) {
                curState = ktvCoreViewModel.getCurState();
            }
            if (curState instanceof C650160PVj) {
                bi(0, "onKtvStateIdle");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xh(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY) {
        RTChorusMusicInfoView rTChorusMusicInfoView;
        String strLJIJJ;
        int i;
        C0PVZ c0pvz = (C0PVZ) c909610ZfY.LIZJ;
        C648770PQa c648770PQa = C311420C2n.c;
        c648770PQa.getClass();
        Yh(c0pvz, C648770PQa.LIZIZ());
        STATE state = c909610ZfY.LIZJ;
        if (state instanceof C650160PVj) {
            if (!this.P2 && !(this.H1.a instanceof C0PV1)) {
                C0AZG.LIZ("RealTimeChorusMainViewWidget", "in feed onKtvStateIdle but not receivered sei");
                return;
            }
            if (KtvSettingHelper.LJIJ() && !Dh()) {
                C0AZG.LIZ("RealTimeChorusMainViewWidget", "isMusicStopped false");
                return;
            } else {
                if (this.f6790O) {
                    return;
                }
                bi(0, "onKtvStateIdle");
                Yh((C0PVZ) c909610ZfY.LIZJ, C648770PQa.LIZIZ());
                return;
            }
        }
        if (state instanceof C0PWE) {
            bi(1, "onKtvStatePreparing");
            RealTimeChorusSingerInfoView realTimeChorusSingerInfoView = this.s;
            if (realTimeChorusSingerInfoView != null) {
                String str = this.j;
                if (str == null) {
                    str = ProfileManager.VERSION;
                }
                realTimeChorusSingerInfoView.D1(str, "#00FFE0");
            }
            MusicPanel musicPanelLIZIZ = ((C0PVZ) c909610ZfY.LIZJ).LIZIZ();
            if (musicPanelLIZIZ != null && (rTChorusMusicInfoView = this.f6794t) != null) {
                Object[] objArr = new Object[1];
                KtvMusic music = musicPanelLIZIZ.getMusic();
                if (music == null || (strLJIJJ = music.LJIJJ()) == null) {
                    strLJIJJ = "";
                }
                objArr[0] = strLJIJJ;
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae70, objArr);
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                rTChorusMusicInfoView.H1(strLJJIIJ);
                KtvMusic.Companion companion = KtvMusic.I;
                KtvMusic music2 = musicPanelLIZIZ.getMusic();
                companion.getClass();
                rTChorusMusicInfoView.I1(KtvMusic.Companion.LIZIZ(music2) * 1000);
                C0PV9 c0pv9 = C0PV9.LIZ;
                KtvMusic music3 = musicPanelLIZIZ.getMusic();
                c0pv9.getClass();
                if (!C0PV9.LIZLLL(music3)) {
                    i = 3;
                } else {
                    c648770PQa.getClass();
                    if ((C648770PQa.LIZIZ() != 1 && C648770PQa.LIZIZ() != 2) || !KtvUtilsKt.LJJIIZ(musicPanelLIZIZ)) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                }
                rTChorusMusicInfoView.E1(i);
            }
            this.V1 = ((C0PVZ) c909610ZfY.LIZJ).LIZIZ();
            this.T1 = true;
            Disposable disposable = this.Z;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            this.Z = Observable.timer(this.P1, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 688), 299));
            return;
        }
        if (state instanceof C0PWB) {
            RTChorusMusicInfoView rTChorusMusicInfoView2 = this.f6794t;
            if ((rTChorusMusicInfoView2 != null && rTChorusMusicInfoView2.getCurShowMode() == 0) || !(c909610ZfY.LIZ instanceof C0PWA) || !(c909610ZfY.LIZJ instanceof C0PWB)) {
                bi(1, "onKtvStatePaused");
                STATE state2 = c909610ZfY.LIZJ;
                Intrinsics.checkNotNull(state2, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Paused");
                Xh();
                ai(((C0PW9) state2).LIZIZ);
                return;
            }
            return;
        }
        if (state instanceof C0PWA) {
            bi(1, "onKtvStateSinging");
            RTChorusMusicInfoView rTChorusMusicInfoView3 = this.f6794t;
            if ((rTChorusMusicInfoView3 != null && rTChorusMusicInfoView3.getCurShowMode() == 0) || !(c909610ZfY.LIZ instanceof C0PWB) || !(c909610ZfY.LIZJ instanceof C0PWA)) {
                STATE state3 = c909610ZfY.LIZJ;
                Intrinsics.checkNotNull(state3, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
                Xh();
                ai(((C0PW9) state3).LIZIZ);
                return;
            }
            return;
        }
        if (!(state instanceof C0PWC)) {
            return;
        }
        if (KtvSettingHelper.LJIJ() && !Dh()) {
            return;
        }
        bi(0, "onKtvStateClosed");
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Oe(int i, int i2) {
        return new EPointF(-1.0f, -1.0f);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF k8(int i, int i2) {
        return new EPointF(-1.0f, -1.0f);
    }

    public final void Wh(MessageHub messageHub, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMessageHub ;; source == ");
        sb.append(source);
        ALogger.i("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
        this.R = messageHub;
    }

    public final void Yh(C0PVZ c0pvz, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateOperateStatus chorusRole : ");
        sb.append(i);
        sb.append(" curState: ");
        sb.append(c0pvz);
        C0AZG.LIZ("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
        if (this.f6790O) {
            C0AZG.LIZ("RealTimeChorusMainViewWidget", "updateOperateStatus feedbackShowing so disable");
            RealTimeChorusOperateView realTimeChorusOperateView = this.u;
            if (realTimeChorusOperateView != null) {
                realTimeChorusOperateView.I1(2);
            }
            RealTimeChorusOperateView realTimeChorusOperateView2 = this.u;
            if (realTimeChorusOperateView2 != null) {
                realTimeChorusOperateView2.T1(false);
                return;
            }
            return;
        }
        if (!(c0pvz instanceof C650160PVj) && !Intrinsics.areEqual(c0pvz, C0PWC.LIZIZ)) {
            if (i != 1) {
                if (i != 2) {
                    RealTimeChorusOperateView realTimeChorusOperateView3 = this.u;
                    if (realTimeChorusOperateView3 != null) {
                        realTimeChorusOperateView3.I1(1);
                    }
                    RealTimeChorusOperateView realTimeChorusOperateView4 = this.u;
                    if (realTimeChorusOperateView4 != null) {
                        realTimeChorusOperateView4.T1(false);
                        return;
                    }
                    return;
                }
                RealTimeChorusOperateView realTimeChorusOperateView5 = this.u;
                if (realTimeChorusOperateView5 != null) {
                    realTimeChorusOperateView5.I1(4);
                }
                RealTimeChorusOperateView realTimeChorusOperateView6 = this.u;
                if (realTimeChorusOperateView6 == null) {
                    return;
                }
                realTimeChorusOperateView6.T1(true);
                return;
            }
            RealTimeChorusOperateView realTimeChorusOperateView7 = this.u;
            if (realTimeChorusOperateView7 != null) {
                realTimeChorusOperateView7.I1(5);
            }
            RealTimeChorusOperateView realTimeChorusOperateView8 = this.u;
            if (realTimeChorusOperateView8 == null) {
                return;
            }
            realTimeChorusOperateView8.T1(true);
            return;
        }
        RealTimeChorusOperateView realTimeChorusOperateView9 = this.u;
        if (realTimeChorusOperateView9 != null) {
            realTimeChorusOperateView9.I1(2);
        }
        RealTimeChorusOperateView realTimeChorusOperateView10 = this.u;
        if (realTimeChorusOperateView10 == null) {
            return;
        }
        realTimeChorusOperateView10.T1(false);
    }

    public final void Zh(RTChorusInfo rTChorusInfo, boolean z) {
        final String string;
        final long roomId;
        InterfaceC650010PUu roomEntity;
        if (!((Boolean) KtvSettingHelper.LJIIJ.getValue()).booleanValue()) {
            return;
        }
        if (z || !Intrinsics.areEqual(this.l, rTChorusInfo.getStage()) || !this.f6793m) {
            this.f6793m = true;
            Integer stage = rTChorusInfo.getStage();
            C648850PQi.LJ = stage;
            this.l = stage;
            this.h = rTChorusInfo;
            final C0PUS c0pus = this.n;
            Long l = rTChorusInfo.c;
            if (l == null || (string = l.toString()) == null) {
                string = "";
            }
            C0PV5 c0pv5 = this.H0;
            if (c0pv5 != null && (roomEntity = c0pv5.getRoomEntity()) != null) {
                roomId = roomEntity.getRoomId();
            } else {
                roomId = 0;
            }
            ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 693);
            ALambdaS899S0100000_15 aLambdaS899S0100000_152 = new ALambdaS899S0100000_15(this, 694);
            c0pus.getClass();
            Disposable disposable = c0pus.LIZ;
            if (disposable != null && disposable.isDisposed()) {
                disposable.dispose();
            }
            c0pus.LIZ = null;
            c0pus.LIZ = Observable.create(new ObservableOnSubscribe() { // from class: X.0PUT
                public final /* synthetic */ int LIZJ = 35;
                public final /* synthetic */ String LJ = "rt_chorus";

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C0PWT> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    c0pus.getClass();
                    C0PWU dressData = C1635900sYz.LIZ().getDressData(string, this.LIZJ, roomId, this.LJ, new InterfaceC21096517aK() { // from class: X.0Og8
                        @Override // X.InterfaceC21096517aK
                        public final void LIZIZ(String str) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSyncSuccess: ");
                            sb.append(str);
                            ALogger.i("RTChorusRoomDressResource", StringBuilderCache.release(sb));
                        }

                        @Override // X.InterfaceC21096517aK
                        public final void LIZ(int i, String str, String version, String str2) {
                            Intrinsics.checkNotNullParameter(version, "version");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSyncFailed: ");
                            sb.append(str);
                            sb.append(", ");
                            sb.append(version);
                            sb.append(", ");
                            sb.append(i);
                            sb.append(", ");
                            sb.append(str2);
                            ALogger.e("RTChorusRoomDressResource", StringBuilderCache.release(sb));
                        }
                    });
                    if (dressData != null) {
                        it.onNext(dressData);
                        it.onComplete();
                    } else {
                        it.onError(new Throwable("dressData is null"));
                    }
                }
            }).retryWhen(RxUtil.rxRetryHelper(3, 500L)).compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(aLambdaS899S0100000_15, (Function1<? super InterfaceC1445140nbJ, Unit>) 663), 304), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(aLambdaS899S0100000_152, (Function1<? super InterfaceC1445140nbJ, Unit>) 664), 304), new Action() { // from class: X.0Ovn
                @Override // io.reactivex.functions.Action
                public final void run() {
                    ALogger.i("RTChorusRoomDressResource", "onComplete");
                }
            });
        }
    }

    public final void bi(int i, String str) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl12;
        FrameLayout frameLayout;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl13;
        FrameLayout frameLayout2;
        float f;
        if (i == this.W || this.f6790O) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStageMode ");
        sb.append(i);
        sb.append(' ');
        sb.append(str);
        C0AZG.LIZ("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
        this.W = i;
        RTChorusMusicInfoView rTChorusMusicInfoView = this.f6794t;
        float f2 = 0.0f;
        if (rTChorusMusicInfoView != null) {
            if (i == 2) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            rTChorusMusicInfoView.setAlpha(f);
        }
        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView = this.s;
        if (realTimeChorusSingerInfoView != null) {
            if (i != 2) {
                f2 = 1.0f;
            }
            realTimeChorusSingerInfoView.setAlpha(f2);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (KtvSettingHelper.LIZIZ().booleanValue() && (frameLayout2 = this.f6789J) != null) {
                        frameLayout2.setVisibility(8);
                    }
                    KtvPreviewSongsViewModel ktvPreviewSongsViewModel2 = this.C;
                    if (ktvPreviewSongsViewModel2 != null && (interfaceC1162204ZtAl13 = ktvPreviewSongsViewModel2.al1()) != null) {
                        interfaceC1162204ZtAl13.setValue(Boolean.TRUE);
                    }
                    ConstraintLayout constraintLayout = this.P;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                    RealTimeChorusFeedBackView realTimeChorusFeedBackView = this.N;
                    if (realTimeChorusFeedBackView != null) {
                        realTimeChorusFeedBackView.setVisibility(0);
                    }
                    this.f6790O = true;
                    RealTimeChorusOperateView realTimeChorusOperateView = this.u;
                    if (realTimeChorusOperateView != null) {
                        realTimeChorusOperateView.I1(2);
                    }
                    RealTimeChorusOperateView realTimeChorusOperateView2 = this.u;
                    if (realTimeChorusOperateView2 != null) {
                        realTimeChorusOperateView2.T1(false);
                        return;
                    }
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout2 = this.P;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            RealTimeChorusFeedBackView realTimeChorusFeedBackView2 = this.N;
            if (realTimeChorusFeedBackView2 != null) {
                realTimeChorusFeedBackView2.setVisibility(8);
            }
            FrameLayout frameLayout3 = this.D;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            Xh();
            KtvPreviewSongsViewModel ktvPreviewSongsViewModel3 = this.C;
            if (ktvPreviewSongsViewModel3 != null) {
                ktvPreviewSongsViewModel3.fl1("start sing", false);
            }
            Mh();
            return;
        }
        if (KtvSettingHelper.LIZIZ().booleanValue() && (frameLayout = this.f6789J) != null) {
            frameLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.P;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        FrameLayout frameLayout4 = this.D;
        if (frameLayout4 != null) {
            frameLayout4.setVisibility(0);
        }
        RealTimeChorusFeedBackView realTimeChorusFeedBackView3 = this.N;
        if (realTimeChorusFeedBackView3 != null) {
            realTimeChorusFeedBackView3.setVisibility(8);
        }
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel4 = this.C;
        if (ktvPreviewSongsViewModel4 != null && (interfaceC1162204ZtAl1 = ktvPreviewSongsViewModel4.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue() && (ktvPreviewSongsViewModel = this.C) != null && (interfaceC1162204ZtAl12 = ktvPreviewSongsViewModel.al1()) != null) {
            interfaceC1162204ZtAl12.setValue(Boolean.FALSE);
        }
        KtvPreviewSongsViewModel ktvPreviewSongsViewModel5 = this.C;
        if (ktvPreviewSongsViewModel5 != null) {
            ktvPreviewSongsViewModel5.fl1("show preview", true);
        }
        RTChorusMusicInfoView rTChorusMusicInfoView2 = this.f6794t;
        if (rTChorusMusicInfoView2 != null) {
            TextView textView = rTChorusMusicInfoView2.j;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6a));
            }
            rTChorusMusicInfoView2.E1(0);
        }
        RTChorusMusicInfoView rTChorusMusicInfoView3 = this.f6794t;
        if (rTChorusMusicInfoView3 != null && rTChorusMusicInfoView3.getVisibility() != 0) {
            UtilityKotlinExtentionsKt.LJIL(rTChorusMusicInfoView3);
        }
        Lh("show preview");
        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView2 = this.s;
        if (realTimeChorusSingerInfoView2 != null) {
            realTimeChorusSingerInfoView2.D1("0", "#00FFE0");
        }
        RealTimeChorusSingerInfoView realTimeChorusSingerInfoView3 = this.s;
        if (realTimeChorusSingerInfoView3 != null) {
            realTimeChorusSingerInfoView3.E1("0");
        }
        zh();
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x02a4 A[PHI: r1
      0x02a4: PHI (r1v38 X.0PZH) = (r1v33 X.0PZH), (r1v41 X.0PZH) binds: [B:82:0x02a2, B:73:0x0277] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ih(X.C312290C5w r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget.Ih(X.0C5w, boolean):void");
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF j3(int i, int i2, EPointF startPoint, EPointF endPoint) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        return new EPointF(-1.0f, -1.0f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0PR5] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0PU4] */
    public RealTimeChorusMainViewWidget(C0CHZ c0chz, RadioStateCallback radioStateCallback, KtvContext ktvContext, C0C8C c0c8c) {
        this.c = c0chz;
        this.d = radioStateCallback;
        this.e = c0c8c;
        this.V = new C648990PQw(this.e);
        ktvContext = ktvContext == null ? new KtvContext() : ktvContext;
        this.f6791X = ktvContext;
        C0PV5.LIZ.getClass();
        Pair pairLIZ = C0PUB.LIZ();
        C0PV5 c0pv5 = (C0PV5) pairLIZ.getFirst();
        ktvContext.fl1().LIZLLL(c0pv5);
        this.H0 = c0pv5;
        this.L0 = (C0PUC) pairLIZ.getSecond();
        this.P0 = new CompositeDisposable();
        this.V0 = new CompositeDisposable();
        this.b1 = new Pair<>(null, null);
        this.g1 = new Pair<>(null, null);
        this.p1 = new Pair<>(null, null);
        this.H1 = ktvContext.h;
        this.P1 = PageSessionHandleDelay.DEFAULT;
        this.u2 = SetsKt__SetsKt.setOf((Object[]) new Long[]{3L, 2L});
        this.v2 = new ArrayList();
        this.C3 = new C0PUE(this);
        this.G3 = new C649690PTo() { // from class: X.0PU4
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final boolean LIZJ() {
                return !this.LIZ.f6790O;
            }

            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
                Intrinsics.checkNotNullParameter(valid, "valid");
                this.LIZ.xh(valid);
            }
        };
        this.H3 = new ViewModelStore();
        this.V3 = "main_widget";
    }

    public final void Nh(String str, Integer num, String str2, boolean z) {
        InterfaceC649050PRc value;
        KSongOrderSongDialog kSongOrderSongDialog;
        InterfaceC649820PUb value2;
        C648990PQw c648990PQw;
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1;
        KtvContext ktvContext = this.f6791X;
        if (ktvContext != null && (interfaceC1162704ZyTl1 = ktvContext.tl1()) != null) {
            value = interfaceC1162704ZyTl1.getValue();
        } else {
            value = null;
        }
        if ((value instanceof C648990PQw) && (c648990PQw = (C648990PQw) value) != null) {
            c648990PQw.LIZIZ = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showKtvRoomOrAdjustDialog, isAdjust:");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(RealTimeChorusMainViewWidget.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
            ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().login(this.context, MiddlewareLoginParams.builder().build()).subscribe(new LiveEmptyObserver());
            return;
        }
        if (z) {
            if (this.f6791X.nl1().getValue() == null && (value2 = this.f6791X.vl1().getValue()) != null) {
                value2.gm();
            }
            KSongTuningPanelHelperKt.LIZ(this.context, "chorus");
            KtvLoggerHelper.LIZ.LJIILLIIL("tone_tuning", "", "tone_tuning", null, "0");
            return;
        }
        if (this.isDestroyed) {
            return;
        }
        KtvCoreViewModel ktvCoreViewModel = this.M;
        KtvSingerViewModel ktvSingerViewModel = this.x1;
        Context context = this.context;
        if (ktvCoreViewModel == null || ktvSingerViewModel == null || context == null) {
            return;
        }
        Bh();
        C315160CGx.LJ();
        KtvModeOrderSongDataContext.f.getClass();
        InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ();
        if (interfaceC655010PfsLIZ != null) {
            interfaceC655010PfsLIZ.yY(new C270770Aca(str, new WeakReference(context)));
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("KSongOrderSongDialog");
        if ((fragmentFindFragmentByTag instanceof KSongOrderSongDialog) && (kSongOrderSongDialog = (KSongOrderSongDialog) fragmentFindFragmentByTag) != null && this.v1 != null) {
            if (!kSongOrderSongDialog.isAdded()) {
                kSongOrderSongDialog.showNow(supportFragmentManager, "KSongOrderSongDialog");
                return;
            }
            kSongOrderSongDialog.getFirstLevelTabManager().LIZLLL(num, str2);
            kSongOrderSongDialog.getFirstLevelTabManager().LIZ(FirstLevelTab.OrderSongTab.getValue(), "");
            InterfaceC655010Pfs interfaceC655010PfsLIZ2 = KtvModeOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ2 != null) {
                interfaceC655010PfsLIZ2.Jw();
            }
            kSongOrderSongDialog.showDialog(false, "");
            return;
        }
        KSongOrderSongUtilKt.LIZIZ(context, CloseOrderSongDialogSource.AUTO);
        C0PT0 c0pt0 = KSongOrderSongDialog.Companion;
        InterfaceC655010Pfs interfaceC655010PfsLIZ3 = KtvModeOrderSongDataContext.Companion.LIZ();
        RTChorusFirstLevelTabManager rTChorusFirstLevelTabManager = new RTChorusFirstLevelTabManager(num, str2, this.context, KtvModeOrderSongDataContext.Companion.LIZIZ(), KtvModeOrderSongDataContext.Companion.LIZJ(), KtvModeOrderSongDataContext.Companion.LIZ(), KtvModeOrderSongDataContext.Companion.LJ());
        rTChorusFirstLevelTabManager.LJIILLIIL();
        KSongOrderSongDialog kSongOrderSongDialogLIZ = C0PT0.LIZ(c0pt0, interfaceC655010PfsLIZ3, rTChorusFirstLevelTabManager, null, 12);
        kSongOrderSongDialogLIZ.showNow(supportFragmentManager, "KSongOrderSongDialog");
        this.v1 = kSongOrderSongDialogLIZ;
    }
}
