package com.bytedance.android.livesdk.interactivity.like;

import O.O;
import X.AbstractC1579410r5s;
import X.AbstractC1602760rhX;
import X.AbstractC1602830rhe;
import X.AbstractC1608460rqj;
import X.AbstractC1608470rqk;
import X.AbstractC1608480rql;
import X.AbstractC1609490rsO;
import X.C06XK;
import X.C07YI;
import X.C1408640meR;
import X.C1408820mej;
import X.C1460470o02;
import X.C1588460rKT;
import X.C1593260rSD;
import X.C1596700rXl;
import X.C1597420rYv;
import X.C1602750rhW;
import X.C1602780rhZ;
import X.C1602790rha;
import X.C1602800rhb;
import X.C1602810rhc;
import X.C1602840rhf;
import X.C1602860rhh;
import X.C1608490rqm;
import X.C1608530rqq;
import X.C1608630rr0;
import X.C1608640rr1;
import X.C1608680rr5;
import X.C1608690rr6;
import X.C1608700rr7;
import X.C1608710rr8;
import X.C1608720rr9;
import X.C1608770rrE;
import X.C1608780rrF;
import X.C1608810rrI;
import X.C1608850rrM;
import X.C1608860rrN;
import X.C1608930rrU;
import X.C1608970rrY;
import X.C1609090rrk;
import X.C1609270rs2;
import X.C1609500rsP;
import X.C1609800rst;
import X.C1610410rts;
import X.C1621630sBy;
import X.C1625106Hu;
import X.C1631590sS2;
import X.C1673506aA;
import X.C1674706aM;
import X.C1709406fx;
import X.C1709906g2;
import X.C17GE;
import X.C1888507Lc;
import X.C1941007cD;
import X.C2359291HGy;
import X.C2572909vw;
import X.C259880A0h;
import X.C289870BHq;
import X.C639800OwR;
import X.C639820OwT;
import X.C923850a2W;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1579420r5t;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1584170rDY;
import X.InterfaceC1593270rSE;
import X.InterfaceC1602690rhQ;
import X.InterfaceC1602710rhS;
import X.InterfaceC1608350rqY;
import X.InterfaceC1608390rqc;
import X.InterfaceC1608730rrA;
import X.InterfaceC1608830rrK;
import X.InterfaceC1608920rrT;
import X.InterfaceC1608960rrX;
import X.InterfaceC1609450rsK;
import X.InterfaceC1702406ep;
import X.InterfaceC1708806fr;
import X.InterfaceC918970Zue;
import X.RunnableC1608380rqb;
import X.RunnableC1608880rrP;
import X.RunnableC1608890rrQ;
import Y.AActionS415S0200000_32;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import Y.AObjectS169S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.DisplayControlInfo;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.room.api.panel.PanelCoverListener;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.FullDialogHoverEvent;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.livesdk.config.DIGG_TAP_MAX_INTERVAL;
import com.bytedance.android.livesdk.config.LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.VS_DIGG_TAP_MAX_INTERVAL;
import com.bytedance.android.livesdk.config.interactivity.degrade.InteractivityDegradeSettingConfig;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeDimension;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.like.DiggEnableHelper;
import com.bytedance.android.livesdk.interactivity.api.like.utils.DiggABHelper;
import com.bytedance.android.livesdk.interactivity.api.like.utils.UserInfoDiggBridge;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconList;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdk.interactivity.like.controller.DiggCountFlipperLayoutControllerImpl;
import com.bytedance.android.livesdk.interactivity.like.controller.DoubleLikeManager;
import com.bytedance.android.livesdk.interactivity.like.controller.OthersDiggAnimationControllerImpl;
import com.bytedance.android.livesdk.interactivity.like.controller.State;
import com.bytedance.android.livesdk.interactivity.like.utils.DoubleLikeUtils;
import com.bytedance.android.livesdk.interactivity.like.view.DiggCountFlipperLayout;
import com.bytedance.android.livesdk.interactivity.like.view.DiggTabCountView;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes27.dex */
public final class DiggWidget extends RoomRecyclableWidget implements InterfaceC1708806fr, OnMessageListener, Observer<KVData>, InterfaceC1593270rSE {
    public static final int T1;
    public static final int V1;
    public boolean A;
    public boolean B;
    public Disposable C;
    public final RunnableC1608880rrP C1;
    public IMessageManager D;
    public final PublishSubject<Integer> E;
    public Disposable F;
    public boolean G;
    public Boolean H;
    public final Map<Long, List<IImageModel>> H0;
    public final C1596700rXl H1;
    public Boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6623J;
    public PublishSubject<Unit> K;
    public InterfaceC1608830rrK L;
    public final InteractivityDegradeSettingConfig L0;
    public int L1;
    public InterfaceC1602690rhQ M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f6624O;
    public final Boolean P;
    public C1608700rr7 P0;
    public long P1;
    public final C1602750rhW Q;
    public final C1602810rhc R;
    public boolean S;
    public int T;
    public final Lazy U;
    public long V;
    public C1608680rr5 V0;
    public final PublishSubject W;

    /* renamed from: X, reason: collision with root package name */
    public final Observable<Long> f6625X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f6626Y;
    public final RunnableC1608380rqb Z;
    public final C1608710rr8 b1;
    public View c;
    public C1608970rrY d;
    public SimpleDraweeView e;
    public DiggTabCountView f;
    public C1609800rst g;
    public final C1608690rr6 g1;
    public OthersDiggAnimationControllerImpl j;
    public Disposable k;
    public UserInfoDiggBridge l;

    /* renamed from: m, reason: collision with root package name */
    public CompositeDisposable f6627m;
    public boolean p1;
    public Disposable u;
    public final RunnableC1608890rrQ u1;
    public boolean v;
    public final int v1;
    public long w;
    public int x;
    public boolean x1;
    public long y;
    public final long y1;
    public Room z;
    public final C1609090rrk a = new Object() { // from class: X.0rrk
    };
    public Boolean b = Boolean.FALSE;
    public final C1608630rr0 h = new C1608630rr0(this);
    public final C1608640rr1 i = new C1608640rr1(this);
    public final ArrayList<Integer> n = new ArrayList<>();
    public final SparseArray<Bitmap> o = new SparseArray<>();
    public final ArrayList<Integer> p = new ArrayList<>();
    public final SparseArray<Bitmap> q = new SparseArray<>();
    public final ArrayList<IImageModel> r = new ArrayList<>();
    public final Set<Bitmap> s = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: t, reason: collision with root package name */
    public long f6628t = -10086;

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC1708806fr
    public final void K6() {
        this.x1 = true;
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e7f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a175";
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "DiggWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 311;
    }

    @Override // X.InterfaceC1708806fr
    public final Observable<Long> O6() {
        return this.f6625X;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.b;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.contentView;
    }

    @Override // X.InterfaceC1708806fr
    public final long getDiggCount() {
        return this.V;
    }

    @Override // X.InterfaceC1708806fr
    public final boolean J3() {
        if (this.x != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1708806fr
    public final boolean LLLII() {
        return this.h.LIZ();
    }

    static {
        C1621630sBy.LIZJ(85.0f);
        T1 = C1621630sBy.LIZJ(32.0f);
        V1 = C1621630sBy.LIZJ(28.0f);
        C1621630sBy.LIZJ(32.0f);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        this.h.getClass();
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i.LJI.j;
        if (othersDiggAnimationControllerImpl != null) {
            othersDiggAnimationControllerImpl.LIZLLL = true;
            ALogger.d("PauseAnim", "OthersDiggAnimationControllerImpl resume");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        this.h.getClass();
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i.LJI.j;
        if (othersDiggAnimationControllerImpl != null) {
            othersDiggAnimationControllerImpl.LIZLLL = false;
            othersDiggAnimationControllerImpl.LJ();
            ALogger.d("PauseAnim", "OthersDiggAnimationControllerImpl pause");
        }
    }

    public final InterfaceC1608350rqY wh() {
        InterfaceC1702406ep<InterfaceC1608350rqY> interfaceC1702406epBl1;
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
        if (c1709906g2LIZIZ != null && (interfaceC1702406epBl1 = c1709906g2LIZIZ.bl1()) != null) {
            return interfaceC1702406epBl1.getValue();
        }
        return null;
    }

    public final boolean Ah() {
        if ((InterfaceC1584170rDY.LJI.LIZ().booleanValue() || LivePluginProperties.LANDSCAPE_LOCK_ENABLE.LIZ().booleanValue()) && !isScreenPortrait() && !this.B) {
            return true;
        }
        return false;
    }

    public final C1608860rrN Bh() {
        AbstractC1608470rqk abstractC1608470rqk;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
        if (c1709906g2LIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1709906g2LIZIZ.e.LIZ(c1709906g2LIZIZ, C1709906g2.l[3])) != null) {
            abstractC1608470rqk = (AbstractC1608470rqk) interfaceC1162304Zu.getValue();
        } else {
            abstractC1608470rqk = null;
        }
        if (!(abstractC1608470rqk instanceof C1608860rrN)) {
            return null;
        }
        return (C1608860rrN) abstractC1608470rqk;
    }

    public final void Ch() {
        long j;
        DiggCountFlipperLayoutControllerImpl diggCountFlipperLayoutControllerImplVh;
        Room room = this.z;
        if (room != null) {
            j = room.diggCount;
        } else {
            j = 0;
        }
        this.V = j;
        if (!C1609500rsP.LIZ.getValue().booleanValue() && (diggCountFlipperLayoutControllerImplVh = vh()) != null) {
            diggCountFlipperLayoutControllerImplVh.LJI(j);
        }
        this.W.onNext(Long.valueOf(j));
    }

    public final void Lh() {
        Object next;
        long jLongValue;
        Iterator it = ((HashMap) this.H0).keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C1673506aA.LJFF().LJIJJLI(C1941007cD.LIZ((int) ((Number) next).longValue(), this.B, false))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Long l = (Long) next;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -10086;
        }
        Nh(jLongValue);
    }

    public final C1608490rqm th() {
        AbstractC1608480rql abstractC1608480rql;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
        if (c1709906g2LIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1709906g2LIZIZ.c.LIZ(c1709906g2LIZIZ, C1709906g2.l[1])) != null) {
            abstractC1608480rql = (AbstractC1608480rql) interfaceC1162304Zu.getValue();
        } else {
            abstractC1608480rql = null;
        }
        if (!(abstractC1608480rql instanceof C1608490rqm)) {
            return null;
        }
        return (C1608490rqm) abstractC1608480rql;
    }

    public final boolean uh() {
        IMediaLinkOutService iMediaLinkOutService;
        C17GE multiAnchorServiceExternal;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (((iLinkServiceExternal != null && (multiAnchorServiceExternal = iLinkServiceExternal.getMultiAnchorServiceExternal()) != null && multiAnchorServiceExternal.blockDigg()) || ((iMediaLinkOutService = (IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class)) != null && iMediaLinkOutService.blockDigg())) && this.B) {
            return true;
        }
        return false;
    }

    public final DiggCountFlipperLayoutControllerImpl vh() {
        AbstractC1609490rsO abstractC1609490rsO;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
        if (c1709906g2LIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1709906g2LIZIZ.f.LIZ(c1709906g2LIZIZ, C1709906g2.l[4])) != null) {
            abstractC1609490rsO = (AbstractC1609490rsO) interfaceC1162304Zu.getValue();
        } else {
            abstractC1609490rsO = null;
        }
        if (!(abstractC1609490rsO instanceof DiggCountFlipperLayoutControllerImpl)) {
            return null;
        }
        return (DiggCountFlipperLayoutControllerImpl) abstractC1609490rsO;
    }

    public final C1608850rrM xh() {
        AbstractC1608460rqj abstractC1608460rqj;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
        if (c1709906g2LIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1709906g2LIZIZ.d.LIZ(c1709906g2LIZIZ, C1709906g2.l[2])) != null) {
            abstractC1608460rqj = (AbstractC1608460rqj) interfaceC1162304Zu.getValue();
        } else {
            abstractC1608460rqj = null;
        }
        if (!(abstractC1608460rqj instanceof C1608850rrM)) {
            return null;
        }
        return (C1608850rrM) abstractC1608460rqj;
    }

    public final long zh() {
        RoomContext dataContext = getDataContext();
        if (dataContext != null && dataContext.LLFZ()) {
            Object objLIZJ = InteractivityOpt.LIZJ(VS_DIGG_TAP_MAX_INTERVAL.INSTANCE);
            Intrinsics.checkNotNull(objLIZJ);
            return ((Number) objLIZJ).longValue();
        }
        if (isRunOnLivePreview()) {
            return ((Number) InteractivityOpt.LIZJ(new SettingKey<Long>() { // from class: X.04Tb
            })).longValue();
        }
        Object objLIZJ2 = InteractivityOpt.LIZJ(DIGG_TAP_MAX_INTERVAL.INSTANCE);
        Intrinsics.checkNotNull(objLIZJ2);
        return ((Number) objLIZJ2).longValue();
    }

    public final void Hh() {
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl;
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        this.C = null;
        if (this.x < C1608780rrF.LIZ.getValue().intValue()) {
            if (th() != null) {
                Intrinsics.throwUninitializedPropertyAccessException("avatarScaleView");
                throw null;
            }
        } else if (xh() != null && State.ENDING != null && State.CLEAR != null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleLottieView");
            throw null;
        }
        this.x = 0;
        if (!this.S && (othersDiggAnimationControllerImpl = this.j) != null) {
            othersDiggAnimationControllerImpl.LIZLLL = true;
            ALogger.d("PauseAnim", "OthersDiggAnimationControllerImpl resume");
        }
    }

    public final void Ih() {
        int i;
        RoomAuthStatus roomAuthStatus;
        if (!this.f6623J) {
            Room room = this.z;
            boolean zIsScreenPortrait = isScreenPortrait();
            boolean z = this.B;
            if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                i = 1;
            } else {
                i = 0;
                if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && !roomAuthStatus.enableDigg) {
                    i = 2;
                } else if ((InterfaceC1584170rDY.LJI.LIZ().booleanValue() || LivePluginProperties.LANDSCAPE_LOCK_ENABLE.LIZ().booleanValue()) && !zIsScreenPortrait && !z) {
                    i = 4;
                }
            }
            InteractivityMonitor.LIZIZ(InteractivityMonitor.Event.DiggDisable, room, Integer.valueOf(i), null, 24);
            this.f6623J = true;
        }
    }

    public final void Kh() {
        this.F = ((InterfaceC918970Zue) ((C1631590sS2) this.E.as(new C923850a2W())).LIZ(2L, TimeUnit.SECONDS).filter(new C1608810rrI((DiggWidget$subscribeDiggCount$1) new Function1<List<Integer>, Boolean>() { // from class: com.bytedance.android.livesdk.interactivity.like.DiggWidget$subscribeDiggCount$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<Integer> list) {
                boolean z;
                List<Integer> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.size() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })).observeOn(Schedulers.io()).flatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS887S0100000_3(this, 796), 31)).observeOn(AndroidSchedulers.mainThread()).onErrorReturn(new AFunctionS464S0100000_32((Function1) new ALambdaS887S0100000_3(this, 797), 31)).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 773), 351));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        this.h.getClass();
        this.i.getClass();
        this.L.clear();
        if (!new SSettingKey<Boolean>() { // from class: X.0Oql
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            int size = this.o.size();
            for (int i = 0; i < size; i++) {
                this.o.valueAt(i).recycle();
            }
            int size2 = this.q.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.q.valueAt(i2).recycle();
            }
            return;
        }
        this.o.clear();
        this.q.clear();
    }

    public final void Eh() {
        Room room;
        RoomAuthStatus roomAuthStatus;
        boolean z = false;
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin() && (((room = this.z) == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || roomAuthStatus.enableDigg) && ((!InterfaceC1584170rDY.LJI.LIZ().booleanValue() && !LivePluginProperties.LANDSCAPE_LOCK_ENABLE.LIZ().booleanValue()) || isScreenPortrait() || this.B))) {
            z = true;
        }
        Boolean bool = this.I;
        if (bool != null) {
            bool.booleanValue();
            if (!Intrinsics.areEqual(Boolean.valueOf(z), this.I)) {
                this.I = Boolean.valueOf(z);
                C1608530rqq.LIZ(this.z, "Self Digg Status Changed", this.B, isScreenPortrait(), this.G);
                return;
            }
            return;
        }
        this.I = Boolean.valueOf(z);
        C1608530rqq.LIZ(this.z, "First Set Self Digg Status", this.B, isScreenPortrait(), this.G);
    }

    public final Bitmap Fh() {
        Set<Bitmap> customBitmaps = this.s;
        Intrinsics.checkNotNullExpressionValue(customBitmaps, "customBitmaps");
        if ((!customBitmaps.isEmpty()) && this.v) {
            Set<Bitmap> customBitmaps2 = this.s;
            Intrinsics.checkNotNullExpressionValue(customBitmaps2, "customBitmaps");
            return (Bitmap) CollectionsKt___CollectionsKt.random(customBitmaps2, Random.Default);
        }
        Resources resources = null;
        if (this.context == null) {
            return null;
        }
        Room room = this.z;
        if (room != null && room.isMediaRoom()) {
            int iIntValue = ((Number) CollectionsKt___CollectionsKt.random(this.p, Random.Default)).intValue();
            Bitmap bitmap = this.q.get(iIntValue);
            if (bitmap == null) {
                Context context = this.context;
                if (context != null) {
                    resources = context.getResources();
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_4444;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, iIntValue, options);
                this.q.put(iIntValue, bitmapDecodeResource);
                return bitmapDecodeResource;
            }
            return bitmap;
        }
        int iIntValue2 = ((Number) CollectionsKt___CollectionsKt.random(this.n, Random.Default)).intValue();
        Bitmap bitmap2 = this.o.get(iIntValue2);
        if (bitmap2 != null) {
            return bitmap2;
        }
        Context context2 = this.context;
        if (context2 != null) {
            resources = context2.getResources();
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inPreferredConfig = Bitmap.Config.ARGB_4444;
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(resources, iIntValue2, options2);
        this.o.put(iIntValue2, bitmapDecodeResource2);
        return bitmapDecodeResource2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0rrk] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0rhW] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0rhc] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0rqb] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0rr8] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0rr6] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.0rrQ] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0rrP] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.0rXl] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0r2U] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0rhd] */
    public DiggWidget() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.E = publishSubjectCreate;
        this.L = new InterfaceC1608830rrK() { // from class: X.0rrj
            public static boolean LIZIZ = true;

            @Override // X.InterfaceC1608830rrK
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC1608830rrK
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.InterfaceC1608830rrK
            public final void clear() {
            }

            @Override // X.InterfaceC1608830rrK
            public final boolean LIZ() {
                return LIZIZ;
            }

            @Override // X.InterfaceC1608830rrK
            public final void LIZIZ(boolean z) {
                LIZIZ = z;
            }
        };
        this.N = true;
        this.f6624O = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(50));
        this.P = new SettingKey<Boolean>() { // from class: X.0826
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        final ?? r2 = new InterfaceC1579420r5t<AbstractC1602760rhX>() { // from class: X.0r2U
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool, Object obj) {
                View view = this.LIZ.contentView;
                if (view != null) {
                    view.setVisibility(0);
                }
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool, Object obj) {
                this.LIZ.contentView.setVisibility(8);
            }
        };
        this.Q = new AbstractC1579410r5s<AbstractC1602760rhX>(r2) { // from class: X.0rhW
            public final Set<AbstractC1602760rhX> LJFF = SetsKt__SetsKt.setOf((Object[]) new AbstractC1602760rhX[]{new AbstractC1602760rhX() { // from class: X.0rhY
                public static final String LIZJ = "ClearScreen";

                @Override // X.AbstractC1579430r5u
                public final String LIZIZ() {
                    return LIZJ;
                }
            }, C1602790rha.LIZIZ, C1602780rhZ.LIZIZ, C1602800rhb.LIZIZ, C1602740rhV.LIZIZ});
            public final Set<AbstractC1602760rhX> LJI = SetsKt__SetsKt.emptySet();

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1602760rhX> LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1602760rhX> LIZJ() {
                return this.LJI;
            }
        };
        final ?? r22 = new InterfaceC1579420r5t<AbstractC1602830rhe>() { // from class: X.0rhd
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool, Object obj) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                if (Intrinsics.areEqual(obj, C1602850rhg.LIZIZ)) {
                    DiggWidget diggWidget = this.LIZ;
                    diggWidget.Lg(diggWidget.e);
                    DiggWidget diggWidget2 = this.LIZ;
                    diggWidget2.Lg(diggWidget2.d);
                    return;
                }
                C1608970rrY c1608970rrY = this.LIZ.d;
                if (c1608970rrY != null && (viewPropertyAnimatorAnimate2 = c1608970rrY.animate()) != null) {
                    viewPropertyAnimatorAnimate2.cancel();
                }
                SimpleDraweeView simpleDraweeView = this.LIZ.e;
                if (simpleDraweeView != null && (viewPropertyAnimatorAnimate = simpleDraweeView.animate()) != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                C1608970rrY c1608970rrY2 = this.LIZ.d;
                if (c1608970rrY2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(c1608970rrY2);
                }
                SimpleDraweeView simpleDraweeView2 = this.LIZ.e;
                if (simpleDraweeView2 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIL(simpleDraweeView2);
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool, Object obj) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                if (Intrinsics.areEqual(obj, C1602850rhg.LIZIZ)) {
                    DiggWidget diggWidget = this.LIZ;
                    diggWidget.Kg(diggWidget.e);
                    DiggWidget diggWidget2 = this.LIZ;
                    diggWidget2.Kg(diggWidget2.d);
                    return;
                }
                C1608970rrY c1608970rrY = this.LIZ.d;
                if (c1608970rrY != null && (viewPropertyAnimatorAnimate2 = c1608970rrY.animate()) != null) {
                    viewPropertyAnimatorAnimate2.cancel();
                }
                SimpleDraweeView simpleDraweeView = this.LIZ.e;
                if (simpleDraweeView != null && (viewPropertyAnimatorAnimate = simpleDraweeView.animate()) != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                C1608970rrY c1608970rrY2 = this.LIZ.d;
                if (c1608970rrY2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(c1608970rrY2);
                }
                SimpleDraweeView simpleDraweeView2 = this.LIZ.e;
                if (simpleDraweeView2 == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(simpleDraweeView2);
            }
        };
        this.R = new AbstractC1579410r5s<AbstractC1602830rhe>(r22) { // from class: X.0rhc
            public final Set<AbstractC1602830rhe> LJFF = SetsKt__SetsKt.setOf((Object[]) new AbstractC1602830rhe[]{C1602860rhh.LIZIZ, C1602840rhf.LIZIZ, C1602850rhg.LIZIZ});
            public final Set<AbstractC1602830rhe> LJI = SetsKt__SetsKt.emptySet();

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1602830rhe> LIZIZ() {
                return this.LJFF;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1602830rhe> LIZJ() {
                return this.LJI;
            }
        };
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(LivePhotoEditExperiments.DEFAULT));
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.W = publishSubjectCreate2;
        Observable observableObserveOn = publishSubjectCreate2.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.f6625X = observableObserveOn;
        this.Z = new Runnable() { // from class: X.0rqb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.f6626Y = false;
            }
        };
        this.H0 = new HashMap();
        this.L0 = LIVE_INTERACTIVITY_DEGRADE_SETTING_CONFIG.INSTANCE.getValue();
        this.P0 = new C1608700rr7(0L, false, false, false, false, 63);
        this.V0 = new C1608680rr5(false, false, 0L, false, 15);
        this.b1 = new InterfaceC1602710rhS<C1608700rr7>() { // from class: X.0rr8
            @Override // X.InterfaceC1602710rhS
            public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
                C1608700rr7 newConfig = (C1608700rr7) interfaceC1591640rPb;
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                this.LIZ.P0 = newConfig;
            }
        };
        this.g1 = new InterfaceC1602710rhS<C1608680rr5>() { // from class: X.0rr6
            @Override // X.InterfaceC1602710rhS
            public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
                C1608680rr5 newConfig = (C1608680rr5) interfaceC1591640rPb;
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                DiggWidget diggWidget = this.LIZ;
                diggWidget.V0 = newConfig;
                if (diggWidget.j != null) {
                    Math.max(200L, newConfig.LIZJ);
                }
            }
        };
        this.p1 = true;
        this.u1 = new Runnable() { // from class: X.0rrQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.p1 = true;
            }
        };
        this.v1 = Math.max(1, DiggABHelper.LIZ().getPerformanceMonitorInterval());
        this.y1 = DiggABHelper.LIZ().getFlowLikeDelayTime() * 1000;
        this.C1 = new Runnable() { // from class: X.0rrP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.x1 = false;
            }
        };
        this.H1 = new PanelCoverListener() { // from class: X.0rXl
            @Override // X.InterfaceC1596740rXp
            public final boolean LIZJ(C1596670rXi panelInfo) {
                Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
                return true;
            }

            @Override // X.InterfaceC1596740rXp
            public final String getName() {
                return "DiggWidget";
            }

            @Override // X.InterfaceC1596740rXp
            public final View LIZIZ() {
                return this.LIZJ.contentView;
            }

            @Override // com.bytedance.android.live.room.api.panel.PanelCoverListener
            public final void LJI() {
                if (!this.LIZJ.P.booleanValue()) {
                    super.LJI();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hide, listener = ");
                    sb.append("DiggWidget");
                    ALogger.i("PanelCoverListener", StringBuilderCache.release(sb));
                    LJ(C1602850rhg.LIZIZ, true);
                }
                this.LIZJ.Jh(false);
            }

            @Override // com.bytedance.android.live.room.api.panel.PanelCoverListener
            public final void LJII() {
                if (!this.LIZJ.P.booleanValue()) {
                    super.LJII();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show, listener = ");
                    sb.append("DiggWidget");
                    ALogger.i("PanelCoverListener", StringBuilderCache.release(sb));
                    LJ(C1602850rhg.LIZIZ, false);
                }
                this.LIZJ.Jh(true);
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Long lValueOf;
        String idStr;
        String string;
        InterfaceC1162204Zt<User> user;
        User value;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        InterfaceC1608730rrA interfaceC1608730rrA;
        ALogger.i("preview_digg", "DiggWidget, onUnLoad");
        CompositeDisposable compositeDisposable = this.f6627m;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.v = false;
        this.f6623J = false;
        this.f6626Y = false;
        this.H = null;
        this.I = null;
        this.b = Boolean.FALSE;
        this.S = false;
        KeyEvent.Callback callback = this.h.LIZIZ.c;
        if ((callback instanceof InterfaceC1608730rrA) && (interfaceC1608730rrA = (InterfaceC1608730rrA) callback) != null) {
            interfaceC1608730rrA.clear();
        }
        C1608640rr1 c1608640rr1 = this.i;
        c1608640rr1.LIZJ(0, false);
        C1608970rrY c1608970rrY = c1608640rr1.LJI.d;
        if ((c1608970rrY instanceof InterfaceC1608730rrA) && c1608970rrY != null) {
            c1608970rrY.clear();
        }
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.j;
        if (othersDiggAnimationControllerImpl != null) {
            othersDiggAnimationControllerImpl.LJ();
        }
        Boolean bool = C1608720rr9.LIZ;
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null && (value2 = room.getValue()) != null) {
            lValueOf = Long.valueOf(value2.getRoomId());
        } else {
            lValueOf = null;
        }
        RoomContext dataContext2 = getDataContext();
        if (dataContext2 != null && (user = dataContext2.getUser()) != null && (value = user.getValue()) != null) {
            idStr = value.getIdStr();
        } else {
            idStr = null;
        }
        if (lValueOf == null || (string = lValueOf.toString()) == null) {
            string = "0";
        }
        if (idStr == null) {
            idStr = "0";
        }
        if (C1608720rr9.LIZ.booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (C1608720rr9.LIZJ > 0) {
                linkedHashMap.put("other_like_time_ms", String.valueOf(C1608720rr9.LIZIZ));
                linkedHashMap.put("other_like_cnt", String.valueOf(C1608720rr9.LIZJ));
            }
            if (C1608720rr9.LJ > 0) {
                linkedHashMap.put("others_like_anim_create_time", String.valueOf(C1608720rr9.LIZLLL));
                linkedHashMap.put("others_like_anim_create_cnt", String.valueOf(C1608720rr9.LJ));
            }
            linkedHashMap.put("room_id", string);
            linkedHashMap.put("user_id", idStr);
            C2359291HGy.LIZLLL().sendLog("ttlive_like_performance", linkedHashMap, new Object[0]);
        }
        C1608720rr9.LIZJ = 0;
        C1608720rr9.LIZIZ = 0L;
        C1608720rr9.LJ = 0;
        C1608720rr9.LIZLLL = 0L;
        C1709406fx c1709406fx = C1709906g2.k;
        DataCenter dataCenter = this.dataCenter;
        c1709406fx.getClass();
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
        if (c1709906g2LIZIZ != null) {
            c1709906g2LIZIZ.al1().setValue(null);
        }
        runOnLivePreview(AFLambdaS380S0000000_22.get$arr$(118));
        this.L1 = 0;
        this.T = 0;
        IMessageManager iMessageManager = this.D;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.Z);
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.dataCenter), this.C1);
        this.x1 = false;
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.C;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.C = null;
        this.L.clear();
        this.f6628t = -10086L;
        ((HashMap) this.H0).clear();
        this.u = null;
        IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
        if (iPerformanceStrategyManager != null) {
            iPerformanceStrategyManager.unregisterPerformanceStrategyTask(220);
        }
        InterfaceC1602690rhQ interfaceC1602690rhQ = this.M;
        if (interfaceC1602690rhQ != null) {
            interfaceC1602690rhQ.LIZJ().LIZ(this.b1);
            interfaceC1602690rhQ.LIZIZ().LIZ(this.g1);
        }
        this.M = null;
        C07YI c07yiLIZ = C1460470o02.LIZ(this.dataCenter, this.y);
        if (c07yiLIZ != null) {
            c07yiLIZ.P40(this.H1);
        }
    }

    public final void prepareViewOnLoad() {
        UserInfoDiggBridge userInfoDiggBridge;
        Long l;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        boolean z;
        Room room;
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1608350rqY interfaceC1608350rqYLIZIZ;
        this.h.getClass();
        C1608640rr1 c1608640rr1 = this.i;
        c1608640rr1.getClass();
        ((InterfaceC918970Zue) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().observeCurrentUser().observeOn(Schedulers.io()).flatMap(new AFunctionS464S0100000_32((Function1) AFLambdaS355S0000000_3.get$arr$(494), 31)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(272), 31)).observeOn(AndroidSchedulers.mainThread()).as(c1608640rr1.LJI.autoDispose())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1608640rr1, 753), 351), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(170), 351));
        Kh();
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        this.K = publishSubjectCreate;
        if (publishSubjectCreate != null) {
            Disposable disposableSubscribe2 = publishSubjectCreate.buffer(publishSubjectCreate.debounce(300L, TimeUnit.MILLISECONDS)).filter(new C1608810rrI(AFLambdaS375S0000000_18.get$arr$(0))).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS887S0100000_3(this, 795), 351));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            Ig(disposableSubscribe2);
        }
        InterfaceC1608390rqc interfaceC1608390rqc = new InterfaceC1608390rqc() { // from class: com.bytedance.android.livesdk.interactivity.like.DiggWidget$prepareViewOnLoad$doubleLikeListener$1
            @Override // X.InterfaceC1608390rqc
            public final void LJIIIIZZ(DoubleLikeManager vm, C1597420rYv detail) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(detail, "detail");
            }

            @Override // X.InterfaceC1608390rqc
            public final void LIZ(InterfaceC1608350rqY vm, int i) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Disposable disposable = this.a.k;
                if (disposable != null) {
                    disposable.dispose();
                }
                DiggWidget diggWidget = this.a;
                diggWidget.h.LIZ = false;
                diggWidget.i.LIZJ(0, false);
                DiggWidget diggWidget2 = this.a;
                int i2 = diggWidget2.x;
                if (i2 > 0) {
                    diggWidget2.x = i2 + Math.min(i, i2);
                }
            }

            @Override // X.InterfaceC1608390rqc
            public final void LJIIIZ(InterfaceC1608350rqY vm, List<? extends DoubleLikeUserDetail> userRank) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(userRank, "userRank");
                if (userRank.isEmpty()) {
                    return;
                }
                Disposable disposable = this.a.k;
                if (disposable != null) {
                    disposable.dispose();
                }
                Observable observableZip = Observable.zip(DoubleLikeUtils.LIZJ(userRank), Observable.interval(800L, TimeUnit.MILLISECONDS), new BiFunction() { // from class: X.06w1
                    @Override // io.reactivex.functions.BiFunction
                    public final Object apply(Object t1, Object t2) {
                        Intrinsics.checkNotNullParameter(t1, "t1");
                        Intrinsics.checkNotNullParameter(t2, "t2");
                        return t1;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
                this.a.k = observableZip.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this.a, 772), 351), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(273), 351));
                DiggWidget diggWidget = this.a;
                Disposable disposable2 = diggWidget.k;
                if (disposable2 != null) {
                    diggWidget.Ig(disposable2);
                }
            }

            @Override // X.InterfaceC1608390rqc
            public final void LJIIJJI(InterfaceC1608350rqY vm, C1597420rYv detail) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(detail, "detail");
                DiggWidget diggWidget = this.a;
                diggWidget.h.LIZ = true;
                diggWidget.i.LIZJ((int) detail.LIZLLL, true);
                DiggWidget diggWidget2 = this.a;
                diggWidget2.f6626Y = true;
                C1608640rr1 c1608640rr12 = diggWidget2.i;
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(diggWidget2.context.getResources(), R.drawable.__res_0x7f0866dc);
                Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
                c1608640rr12.getClass();
                if (c1608640rr12.LIZIZ()) {
                    float fLIZJ = C1621630sBy.LIZJ(34.0f) + (Random.Default.nextInt(-32, 32) / 2);
                    PointF pointF = new PointF(fLIZJ, C1621630sBy.LIZJ(192.0f));
                    PointF pointF2 = new PointF(fLIZJ, C1621630sBy.LIZJ(112.0f));
                    C1608970rrY c1608970rrYLIZ = c1608640rr12.LIZ();
                    if (c1608970rrYLIZ != null) {
                        c1608970rrYLIZ.LIZLLL(bitmapDecodeResource, pointF, pointF2, 6, 200L);
                    }
                }
                GlobalHandler.LIZIZ().postDelayed(this.a.Z, PageSessionHandleDelay.DEFAULT);
                DiggWidget diggWidget3 = this.a;
                if (diggWidget3.x > 0) {
                    diggWidget3.x = 0;
                }
            }

            @Override // X.InterfaceC1608390rqc
            public final void LJII(DoubleLikeManager vm, int i, int i2, Text normalText, Text joinText) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(normalText, "normalText");
                Intrinsics.checkNotNullParameter(joinText, "joinText");
                Bitmap bitmap = this.a.i.LIZ;
                if (i > 0 && bitmap != null) {
                    Bitmap bitmapLIZ = DoubleLikeUtils.LIZ(i * 2, bitmap);
                    Bitmap bitmapFh = this.a.Fh();
                    if (bitmapFh != null) {
                        this.a.i.LJ(bitmapLIZ, bitmapFh);
                    }
                }
            }
        };
        InterfaceC1608350rqY interfaceC1608350rqYWh = wh();
        if (interfaceC1608350rqYWh != null) {
            interfaceC1608350rqYWh.cV0(interfaceC1608390rqc, true);
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(this, interfaceC1608390rqc, 17));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        Ig(disposableLIZ);
        if (this.dataCenter != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            userInfoDiggBridge = new UserInfoDiggBridge(dataCenter);
        } else {
            userInfoDiggBridge = null;
        }
        this.l = userInfoDiggBridge;
        if (userInfoDiggBridge != null && (interfaceC1608350rqYLIZIZ = userInfoDiggBridge.LIZIZ()) != null) {
            interfaceC1608350rqYLIZIZ.cV0(userInfoDiggBridge, true);
        }
        if (this.P.booleanValue()) {
            LIZLLL();
            LIZLLL();
        }
        Disposable disposableLIZ2 = Disposables.LIZ(new AActionS592S0100000_32(this, 34));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ2, "fromAction(...)");
        Ig(disposableLIZ2);
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.dataCenter, getDataContext());
        if (interfaceC1583400rCJLIZ != null) {
            List<IImageModel> list = interfaceC1583400rCJLIZ.getLikeIconInfo().getValue().a;
            if (list != null) {
                Dh(list);
            }
            Disposable disposableSubscribe3 = interfaceC1583400rCJLIZ.getLikeIconInfo().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 770), 351));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            Ig(disposableSubscribe3);
            Oh(interfaceC1583400rCJLIZ.getLikeIconInfo().getValue());
        }
        if (PadConfigUtils.LIZJ()) {
            UIUtils.updateLayoutMargin(this.d, -3, -3, C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(42.0f));
            C1609090rrk c1609090rrk = this.a;
            C1621630sBy.LIZJ(8.0f);
            c1609090rrk.getClass();
            C1609090rrk c1609090rrk2 = this.a;
            C1621630sBy.LIZJ(42.0f);
            c1609090rrk2.getClass();
            runOnLivePreview(new ALambdaS916S0100000_32(this, 771));
        } else {
            if (!this.B) {
                isScreenPortrait();
            }
            int i = V1;
            int i2 = DoubleLikeUtils.LJIIJ;
            UIUtils.updateLayoutMargin(this.d, -3, -3, -3, i);
            getClass();
            runOnLivePreview(new ALambdaS916S0100000_32(this, 775));
            UIUtils.updateLayoutMargin(this.e, -3, -3, -3, i2);
        }
        C1608530rqq.LIZ(this.z, "prepareViewOnLoad", this.B, isScreenPortrait(), this.G);
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.Z);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && Intrinsics.areEqual(dataCenter2.get("pre_entry_like_event", (String) Boolean.FALSE), Boolean.TRUE)) {
            OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.j;
            if (othersDiggAnimationControllerImpl != null) {
                othersDiggAnimationControllerImpl.LIZLLL(20, this.V0.LIZJ);
            }
            Eh();
            RoomContext dataContext = getDataContext();
            if (dataContext != null && dataContext.LLFZ()) {
                l = (Long) InteractivityOpt.LIZJ(VS_DIGG_TAP_MAX_INTERVAL.INSTANCE);
            } else {
                l = (Long) InteractivityOpt.LIZJ(DIGG_TAP_MAX_INTERVAL.INSTANCE);
            }
            RoomContext dataContext2 = getDataContext();
            if (dataContext2 == null || !dataContext2.LLFZ() || (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) == null || (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) == null || !c06xkProvideVSPlayerViewControlService.getLockStatus()) {
                if (this.L.LIZLLL() && !Ah() && !uh()) {
                    if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                        Ih();
                        PublishSubject<Unit> publishSubject = this.K;
                        if (publishSubject != null) {
                            publishSubject.onNext(Unit.INSTANCE);
                        }
                    } else {
                        Disposable disposable = this.F;
                        if (disposable == null || disposable.isDisposed()) {
                            Kh();
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        this.w = jElapsedRealtime;
                        try {
                            if (jElapsedRealtime - jElapsedRealtime <= l.longValue()) {
                                OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl2 = this.j;
                                if (othersDiggAnimationControllerImpl2 != null) {
                                    othersDiggAnimationControllerImpl2.LIZLLL = false;
                                    othersDiggAnimationControllerImpl2.LJ();
                                    ALogger.d("PauseAnim", "OthersDiggAnimationControllerImpl pause");
                                }
                                Disposable disposable2 = this.C;
                                if (disposable2 != null) {
                                    disposable2.dispose();
                                }
                                boolean z2 = InteractivityOpt.LIZ;
                                if (!z2) {
                                    Intrinsics.checkNotNull(l);
                                    disposableSubscribe = ((InterfaceC918970Zue) Observable.timer(l.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, CameraPositionConfigMaxFrameSize.DEFAULT), 351));
                                } else {
                                    Intrinsics.checkNotNull(l);
                                    disposableSubscribe = Observable.timer(l.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 769), 351));
                                }
                                this.C = disposableSubscribe;
                                this.x++;
                                if (this.B) {
                                    Bh();
                                    C1608770rrE c1608770rrE = C1608770rrE.LIZ;
                                    Object objLIZJ = InteractivityOpt.LIZJ(c1608770rrE);
                                    Intrinsics.checkNotNullExpressionValue(objLIZJ, "getSettingValue(...)");
                                    int iIntValue = ((Number) objLIZJ).intValue();
                                    int i3 = this.x;
                                    if (i3 < 0 || i3 >= iIntValue) {
                                        Object objLIZJ2 = InteractivityOpt.LIZJ(c1608770rrE);
                                        Intrinsics.checkNotNullExpressionValue(objLIZJ2, "getSettingValue(...)");
                                        int iIntValue2 = ((Number) objLIZJ2).intValue();
                                        Object objLIZJ3 = InteractivityOpt.LIZJ(C1608780rrF.LIZ);
                                        Intrinsics.checkNotNullExpressionValue(objLIZJ3, "getSettingValue(...)");
                                        int iIntValue3 = ((Number) objLIZJ3).intValue();
                                        int i4 = this.x;
                                        if (iIntValue2 <= i4 && i4 < iIntValue3) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z || !this.A || ((room = this.z) != null && room.isMediaRoom())) {
                                            xh();
                                            if (State.CLEAR == null && th() != null) {
                                                int i5 = C1608490rqm.LIZIZ;
                                                Intrinsics.throwUninitializedPropertyAccessException("avatarScaleView");
                                                throw null;
                                            }
                                        } else if (th() == null) {
                                            if (xh() != null) {
                                                State state = State.CLEAR;
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.throwUninitializedPropertyAccessException("avatarScaleView");
                                            throw null;
                                        }
                                    } else {
                                        xh();
                                        if (State.CLEAR == null) {
                                            th();
                                        }
                                    }
                                }
                                this.E.onNext(1);
                                InterfaceC1608350rqY interfaceC1608350rqYWh2 = wh();
                                if (interfaceC1608350rqYWh2 != null) {
                                    interfaceC1608350rqYWh2.Z71();
                                }
                                C1709406fx c1709406fx = C1709906g2.k;
                                DataCenter dataCenter3 = this.dataCenter;
                                c1709406fx.getClass();
                                C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter3);
                                if (c1709906g2LIZIZ != null && (interfaceC1162204ZtZk1 = c1709906g2LIZIZ.Zk1()) != null) {
                                    interfaceC1162204ZtZk1.setValue(Long.valueOf(System.currentTimeMillis()));
                                }
                                if (z2) {
                                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0rrH
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            View view = this.a.c;
                                            if (view != null) {
                                                view.performHapticFeedback(1, 2);
                                            }
                                        }
                                    });
                                } else {
                                    View view = this.c;
                                    if (view != null) {
                                        view.performHapticFeedback(1, 2);
                                    }
                                }
                            } else {
                                this.x = 0;
                            }
                        } finally {
                            this.w = jElapsedRealtime;
                        }
                    }
                } else {
                    uh();
                    Ih();
                }
            }
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.lambda$put$1("pre_entry_like_event", Boolean.FALSE);
            }
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.b = bool;
    }

    public final void Ig(Disposable disposable) {
        CompositeDisposable compositeDisposable = this.f6627m;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    @Override // X.InterfaceC1708806fr
    public final boolean C8(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return gf(event, zh(), null, false, false, false);
    }

    public final boolean Nh(long j) {
        if (this.f6628t != j) {
            List<? extends IImageModel> list = (List) ((HashMap) this.H0).get(Long.valueOf(j));
            if (list != null) {
                Dh(list);
                this.f6628t = j;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Qh(long j) {
        boolean z;
        int i;
        if (j > DiggABHelper.LJFF) {
            z = true;
        } else {
            z = false;
        }
        C1608970rrY c1608970rrY = this.d;
        if (c1608970rrY != null) {
            c1608970rrY.f = z;
            if (z) {
                i = 39;
            } else {
                i = 75;
            }
            c1608970rrY.g = i;
        }
    }

    public final void Jh(boolean z) {
        Room room;
        Room room2;
        if (((Boolean) this.f6624O.getValue()).booleanValue() && (room = this.z) != null && room.isGameRoom() == 1 && !PadConfigUtils.LIZJ() && (room2 = this.z) != null && !room2.isMergeVSRoom()) {
            this.N = z;
        }
    }

    public final void Kg(final View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
            viewPropertyAnimatorAnimate.alpha(0.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: X.0rXm
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("listener = ");
                    getClass();
                    sb.append("DiggWidget");
                    sb.append(", onAnimationEnd GONE");
                    ALogger.i("PanelCoverListener", StringBuilderCache.release(sb));
                    UtilityKotlinExtentionsKt.LJIJI(view);
                    View view2 = view;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                }
            }).start();
        }
    }

    public final void Lg(final View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
            view.setAlpha(0.0f);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: X.0rXo
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = view;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("listener = ");
                    getClass();
                    sb.append("DiggWidget");
                    sb.append(", onAnimationStart VISIBLE");
                    ALogger.i("PanelCoverListener", StringBuilderCache.release(sb));
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
            }).start();
        }
    }

    public final void Mh(ArrayList arrayList) {
        Object next;
        long j;
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((HashMap) this.H0).containsKey(Long.valueOf(((C1888507Lc) next).LIZ))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1888507Lc c1888507Lc = (C1888507Lc) next;
        if (c1888507Lc != null) {
            j = c1888507Lc.LIZ;
        } else {
            j = -10086;
        }
        Nh(j);
    }

    public final void onEvent(C1625106Hu c1625106Hu) {
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (!DataCenterExtensionsKt.common(dataCenter).isPortrait() && this.isViewValid) {
            UIUtils.updateLayoutMargin(this.contentView, -c1625106Hu.LIZJ, -3, -c1625106Hu.LIZLLL, -3);
            UIUtils.updateLayoutMargin(this.d, -3, -3, c1625106Hu.LIZLLL - C1621630sBy.LIZJ(10.0f), -3);
            UIUtils.updateLayoutMargin(this.e, -3, -3, c1625106Hu.LIZLLL - C1621630sBy.LIZJ(10.0f), -3);
        }
    }

    public final void Oh(LikeIconInfo likeIconInfo) {
        List<IImageModel> list;
        if (!DiggABHelper.LIZ) {
            return;
        }
        ((HashMap) this.H0).clear();
        List<IImageModel> list2 = likeIconInfo.a;
        if (list2 != null) {
            ((HashMap) this.H0).put(-10086L, list2);
        }
        Map<Long, LikeIconList> map = likeIconInfo.c;
        if (map != null) {
            for (Map.Entry<Long, LikeIconList> entry : map.entrySet()) {
                LikeIconList value = entry.getValue();
                if (value != null && (list = value.b) != null) {
                    ((HashMap) this.H0).put(entry.getKey(), list);
                }
            }
            if (isScreenPortrait()) {
                Lh();
                return;
            }
            ArrayList arrayList = (ArrayList) this.dataCenter.get("landscape_toolbar_button_change", (String) new ArrayList());
            Intrinsics.checkNotNull(arrayList);
            Mh(arrayList);
        }
    }

    @Override // X.InterfaceC1708806fr
    public final void c9(int i) {
        if (i != 0) {
            if (i != 4 && i != 8) {
                return;
            }
            if (this.P.booleanValue()) {
                LJ(C1602840rhf.LIZIZ, true);
            } else {
                C1608970rrY c1608970rrY = this.d;
                if (c1608970rrY != null) {
                    c1608970rrY.setVisibility(4);
                }
                SimpleDraweeView simpleDraweeView = this.e;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(4);
                }
            }
            this.G = true;
            Jh(false);
            return;
        }
        if (this.P.booleanValue()) {
            LJ(C1602840rhf.LIZIZ, false);
        } else {
            C1608970rrY c1608970rrY2 = this.d;
            if (c1608970rrY2 != null) {
                c1608970rrY2.setVisibility(0);
            }
            SimpleDraweeView simpleDraweeView2 = this.e;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setVisibility(0);
            }
        }
        this.G = false;
        Jh(true);
    }

    public final void onEvent(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        int i = 0;
        z = false;
        boolean z = false;
        i = 0;
        if (!VrUtils.LJIILLIIL(this.dataCenter, false)) {
            return;
        }
        if (this.P.booleanValue()) {
            C1602750rhW c1602750rhW = this.Q;
            C1602790rha c1602790rha = C1602790rha.LIZIZ;
            if (vrLandscapeEnterImmersedMode != null && vrLandscapeEnterImmersedMode.isHide()) {
                z = true;
            }
            c1602750rhW.LJ(c1602790rha, z);
            return;
        }
        View view = this.contentView;
        if (view == null) {
            return;
        }
        if (vrLandscapeEnterImmersedMode != null && vrLandscapeEnterImmersedMode.isHide()) {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        if (i == 1 || i == 4 || i == 16 || i == 32) {
            if (this.P.booleanValue()) {
                LJ(C1602800rhb.LIZIZ, true);
            } else {
                View view = this.contentView;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                }
            }
        }
        if (i == 2) {
            C639820OwT c639820OwT = C639800OwR.LIZ;
            if (c639820OwT.LIZ && c639820OwT.LIZIZ && isViewValid()) {
                ALogger.d("PauseAnim", "DiggWidget pauseFlowAnimation");
                OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i.LJI.j;
                if (othersDiggAnimationControllerImpl != null) {
                    othersDiggAnimationControllerImpl.LIZLLL = false;
                    othersDiggAnimationControllerImpl.LJ();
                    ALogger.d("PauseAnim", "OthersDiggAnimationControllerImpl pause");
                }
                C1608970rrY c1608970rrYLIZ = this.i.LIZ();
                if (c1608970rrYLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pauseFlowAnimation size=");
                    sb.append(((LinkedList) c1608970rrYLIZ.a).size());
                    ALogger.d("PauseAnim", StringBuilderCache.release(sb));
                    Iterator<InterfaceC1608960rrX> it = c1608970rrYLIZ.a.iterator();
                    while (it.hasNext()) {
                        it.next().pause();
                    }
                }
                this.S = true;
                return;
            }
            return;
        }
        if (i == 256) {
            View view2 = this.contentView;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
            this.L.LIZIZ(false);
            DiggCountFlipperLayoutControllerImpl diggCountFlipperLayoutControllerImplVh = vh();
            if (diggCountFlipperLayoutControllerImplVh != null) {
                DiggCountFlipperLayout diggCountFlipperLayout = diggCountFlipperLayoutControllerImplVh.LIZJ;
                if (diggCountFlipperLayout != null) {
                    diggCountFlipperLayout.setCanFlip(false);
                }
                DiggCountFlipperLayout diggCountFlipperLayout2 = diggCountFlipperLayoutControllerImplVh.LJ;
                if (diggCountFlipperLayout2 != null) {
                    diggCountFlipperLayout2.setCanFlip(false);
                }
                DiggCountFlipperLayout diggCountFlipperLayout3 = diggCountFlipperLayoutControllerImplVh.LJI;
                if (diggCountFlipperLayout3 != null) {
                    diggCountFlipperLayout3.setCanFlip(false);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        if (i == 1 || i == 4 || i == 16 || i == 32) {
            if (this.P.booleanValue()) {
                LJ(C1602800rhb.LIZIZ, false);
            } else {
                View view = this.contentView;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
            }
        }
        if (i == 2) {
            C639820OwT c639820OwT = C639800OwR.LIZ;
            if (c639820OwT.LIZ && c639820OwT.LIZIZ && isViewValid()) {
                ALogger.d("PauseAnim", "DiggWidget resumeFlowAnimation");
                OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.i.LJI.j;
                if (othersDiggAnimationControllerImpl != null) {
                    othersDiggAnimationControllerImpl.LIZLLL = true;
                    ALogger.d("PauseAnim", "OthersDiggAnimationControllerImpl resume");
                }
                C1608970rrY c1608970rrYLIZ = this.i.LIZ();
                if (c1608970rrYLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resumeFlowAnimation size=");
                    sb.append(((LinkedList) c1608970rrYLIZ.a).size());
                    ALogger.d("PauseAnim", StringBuilderCache.release(sb));
                    if (!c1608970rrYLIZ.a.isEmpty()) {
                        Iterator<InterfaceC1608960rrX> it = c1608970rrYLIZ.a.iterator();
                        while (it.hasNext()) {
                            it.next().resume();
                        }
                    }
                }
                this.S = false;
                return;
            }
            return;
        }
        if (i == 256) {
            View view2 = this.contentView;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view2);
            }
            this.L.LIZIZ(true);
            DiggCountFlipperLayoutControllerImpl diggCountFlipperLayoutControllerImplVh = vh();
            if (diggCountFlipperLayoutControllerImplVh != null) {
                DiggCountFlipperLayout diggCountFlipperLayout = diggCountFlipperLayoutControllerImplVh.LIZJ;
                if (diggCountFlipperLayout != null) {
                    diggCountFlipperLayout.setCanFlip(true);
                }
                DiggCountFlipperLayout diggCountFlipperLayout2 = diggCountFlipperLayoutControllerImplVh.LJ;
                if (diggCountFlipperLayout2 != null) {
                    diggCountFlipperLayout2.setCanFlip(true);
                }
                DiggCountFlipperLayout diggCountFlipperLayout3 = diggCountFlipperLayoutControllerImplVh.LJI;
                if (diggCountFlipperLayout3 != null) {
                    diggCountFlipperLayout3.setCanFlip(true);
                }
            }
        }
    }

    public final void Dh(List<? extends IImageModel> list) {
        Observable observableEmpty;
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) listFilterNotNull, (Iterable) this.r);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listPlus) {
            String uri = ((IImageModel) obj).getUri();
            Object arrayList = linkedHashMap.get(uri);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(uri, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List) entry.getValue()).size() == 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        if (!linkedHashMap2.isEmpty()) {
            this.s.clear();
            ArrayList<IImageModel> arrayList2 = this.r;
            arrayList2.clear();
            arrayList2.addAll(listFilterNotNull);
            ArrayList<IImageModel> arrayList3 = this.r;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator<IImageModel> it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(LiveImageUtils.LJIIJ(it.next()));
            }
            observableEmpty = Observable.merge(arrayList4);
        } else {
            observableEmpty = Observable.empty();
        }
        if (observableEmpty == null) {
            this.s.clear();
            this.r.clear();
            observableEmpty = Observable.empty();
        }
        this.u = ((InterfaceC918970Zue) observableEmpty.filter(new C1608810rrI(AFLambdaS367S0000000_13.get$arr$(17))).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZLLL(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 758), 351), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 759), 351), new AActionS592S0100000_32(this, 33));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        ToolbarBehaviorData toolbarBehaviorData;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        boolean zIsScreenPortrait;
        ArrayList arrayList;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -1989436139:
                    if (!key.equals("landscape_toolbar_button_change") || !DiggABHelper.LIZ || isScreenPortrait() || (arrayList = (ArrayList) kVData.getData(new ArrayList())) == null) {
                        return;
                    }
                    Mh(arrayList);
                    return;
                case -1506136963:
                    if (!key.equals("cmd_all_widget_loaded")) {
                        return;
                    }
                    GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.dataCenter), this.C1, this.y1);
                    return;
                case -1143525893:
                    if (!key.equals("data_is_portrait") || (bool2 = (Boolean) kVData.getData(Boolean.TRUE)) == null) {
                        return;
                    }
                    bool2.booleanValue();
                    Boolean bool3 = (Boolean) kVData.getData();
                    if (bool3 != null) {
                        zIsScreenPortrait = bool3.booleanValue();
                    } else {
                        zIsScreenPortrait = isScreenPortrait();
                    }
                    if (!zIsScreenPortrait) {
                        return;
                    }
                    UIUtils.updateLayoutMargin(this.contentView, 0, -3, 0, -3);
                    UIUtils.updateLayoutMargin(this.d, -3, -3, 0, -3);
                    UIUtils.updateLayoutMargin(this.e, -3, -3, 0, -3);
                    return;
                case -887333561:
                    if (!key.equals("match_is_public_interact_tab") || (bool = (Boolean) kVData.getData()) == null) {
                        return;
                    }
                    bool.booleanValue();
                    Boolean bool4 = (Boolean) kVData.getData();
                    if (bool4 != null) {
                        zBooleanValue = bool4.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (this.P.booleanValue()) {
                        LJ(C1602780rhZ.LIZIZ, !zBooleanValue);
                        return;
                    } else if (zBooleanValue) {
                        this.contentView.setVisibility(0);
                        return;
                    } else {
                        this.contentView.setVisibility(8);
                        return;
                    }
                case -435307162:
                    if (!key.equals("cmd_specific_behavior_un_loaded")) {
                        return;
                    }
                    break;
                case 1995521258:
                    if (!key.equals("cmd_specific_behavior_loaded")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (!DiggABHelper.LIZ || isScreenLandscape() || (toolbarBehaviorData = (ToolbarBehaviorData) kVData.getData(null)) == null) {
                return;
            }
            if (!((HashMap) this.H0).containsKey(Long.valueOf(toolbarBehaviorData.LIZLLL))) {
                return;
            }
            Lh();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        boolean z;
        Room room;
        RoomAuthStatus roomAuthStatus;
        String idStr;
        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl;
        DiggCountFlipperLayoutControllerImpl diggCountFlipperLayoutControllerImplVh;
        Room room2;
        Room room3;
        RoomAuthStatus roomAuthStatus2;
        if (iMessage instanceof C259880A0h) {
            if (this.isAppBackground) {
                return;
            }
            C259880A0h c259880A0h = (C259880A0h) iMessage;
            if (this.isViewValid && (room3 = this.z) != null && (roomAuthStatus2 = room3.mRoomAuthStatus) != null && roomAuthStatus2.enableDigg) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = this.H;
            if (bool != null) {
                bool.booleanValue();
                if (!Intrinsics.areEqual(Boolean.valueOf(z), this.H)) {
                    this.H = Boolean.valueOf(z);
                    C1608530rqq.LIZ(this.z, "Show Other Digg Status Changed", this.B, isScreenPortrait(), this.G);
                }
            } else {
                this.H = Boolean.valueOf(z);
                C1608530rqq.LIZ(this.z, "First Set Show Other Digg Status", this.B, isScreenPortrait(), this.G);
            }
            if (this.isViewValid && (room = this.z) != null && (roomAuthStatus = room.mRoomAuthStatus) != null && roomAuthStatus.enableDigg) {
                this.V = c259880A0h.d;
                if (!isRunOnLivePreview() && (room2 = this.z) != null) {
                    room2.diggCount = c259880A0h.d;
                }
                if (this.L.LIZLLL()) {
                    if (!C1609500rsP.LIZ.getValue().booleanValue() && (diggCountFlipperLayoutControllerImplVh = vh()) != null) {
                        diggCountFlipperLayoutControllerImplVh.LJI(c259880A0h.d);
                    }
                    this.W.onNext(Long.valueOf(c259880A0h.d));
                    User user = c259880A0h.getUser();
                    if (user != null) {
                        idStr = user.getIdStr();
                    } else {
                        idStr = null;
                    }
                    if (!Intrinsics.areEqual(idStr, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) && !this.V0.LIZLLL && !isRunOnLivePreview()) {
                        DisplayControlInfo displayControlInfo = c259880A0h.f;
                        if ((displayControlInfo == null || displayControlInfo.showIcons) && !this.x1 && (othersDiggAnimationControllerImpl = this.j) != null) {
                            othersDiggAnimationControllerImpl.LIZLLL(c259880A0h.e, this.V0.LIZJ);
                        }
                    } else {
                        OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl2 = this.j;
                        if (othersDiggAnimationControllerImpl2 != null) {
                            othersDiggAnimationControllerImpl2.LJ();
                        }
                    }
                    if (this.B) {
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.DIGG_FIRST_RECEIVE_MESSAGE_SHOWN;
                        pluginProperty.getClass();
                        if (!((Boolean) C289870BHq.LIZIZ(pluginProperty)).booleanValue()) {
                            pluginProperty.LIZJ(Boolean.TRUE);
                            RoomMessage roomMessageLIZJ = C2572909vw.LIZJ(this.y, C1621630sBy.LJJIII(R.string.__res_0x7f11953a));
                            Intrinsics.checkNotNull(roomMessageLIZJ);
                            C1588460rKT.LIZLLL(roomMessageLIZJ, PSMessageAction.SYSTEM);
                            IMessageManager iMessageManager = this.D;
                            if (iMessageManager != null) {
                                iMessageManager.insertMessage(roomMessageLIZJ);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (iMessage instanceof RoomStatsMessage) {
            Qh(((RoomStatsMessage) iMessage).getTotal());
        }
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [X.0rrR] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) throws Resources.NotFoundException {
        DataCenterCommonFields dataCenterCommonFieldsCommon;
        ALogger.i("preview_digg", "DiggWidget, onInit");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.xq3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LiveViewStub) {
            ALogger.i("preview_digg", "selfViewStub is LiveViewStub");
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1608970rrY c1608970rrY = new C1608970rrY(context);
            this.d = c1608970rrY;
            c1608970rrY.setHasFixSize(true);
            C1608970rrY c1608970rrY2 = this.d;
            if (c1608970rrY2 != null) {
                ((LiveViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflateWithView(c1608970rrY2);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof C1608970rrY) {
            ALogger.i("preview_digg", "selfViewStub is BottomSelfDiggOptimizeView");
            this.d = (C1608970rrY) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            ALogger.i("preview_digg", "selfViewStub type error");
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            this.d = new C1608970rrY(context2);
        }
        this.e = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.f6i);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter)) != null) {
            this.B = dataCenterCommonFieldsCommon.isAnchor();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.z0_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof LiveViewStub) {
            ALogger.i("preview_digg", "tapViewStub is LiveViewStub");
            Context context3 = this.context;
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            C1609270rs2 c1609270rs2 = new C1609270rs2(context3);
            this.c = c1609270rs2;
            ((LiveViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).inflateWithView(c1609270rs2);
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof C1609270rs2) {
            ALogger.i("preview_digg", "tapViewStub is DiggTapOptimizeView");
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            ALogger.i("preview_digg", "tapViewStub type error");
            Context context4 = this.context;
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            this.c = new C1609270rs2(context4);
        }
        C1608970rrY c1608970rrY3 = this.d;
        if (c1608970rrY3 != null) {
            c1608970rrY3.setVisibility(0);
        }
        SimpleDraweeView simpleDraweeView = this.e;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(0);
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        this.f = (DiggTabCountView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.f6x);
        if (isRunOnLivePreview() && new SSettingKey<Boolean>() { // from class: X.0OrC
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ALogger.i("digg_widget_obtainTypedArray", "get new in preview");
            if (this.n.isEmpty()) {
                ALogger.i("digg_widget_obtainTypedArray", "drawableIds is empty");
                TypedArray typedArrayObtainTypedArray = this.context.getResources().obtainTypedArray(R.array.__res_0x7f030069);
                int length = typedArrayObtainTypedArray.length();
                for (int i = 0; i < length; i++) {
                    this.n.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i, 0)));
                }
                typedArrayObtainTypedArray.recycle();
            }
            if (this.p.isEmpty()) {
                ALogger.i("digg_widget_obtainTypedArray", "mediaDrawableIds is empty");
                TypedArray typedArrayObtainTypedArray2 = this.context.getResources().obtainTypedArray(R.array.__res_0x7f03006d);
                int length2 = typedArrayObtainTypedArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    this.p.add(Integer.valueOf(typedArrayObtainTypedArray2.getResourceId(i2, 0)));
                }
                typedArrayObtainTypedArray2.recycle();
            }
        } else {
            ALogger.i("digg_widget_obtainTypedArray", "get origin");
            TypedArray typedArrayObtainTypedArray3 = this.context.getResources().obtainTypedArray(R.array.__res_0x7f030069);
            int length3 = typedArrayObtainTypedArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                this.n.add(Integer.valueOf(typedArrayObtainTypedArray3.getResourceId(i3, 0)));
            }
            typedArrayObtainTypedArray3.recycle();
            TypedArray typedArrayObtainTypedArray4 = this.context.getResources().obtainTypedArray(R.array.__res_0x7f03006d);
            int length4 = typedArrayObtainTypedArray4.length();
            for (int i4 = 0; i4 < length4; i4++) {
                this.p.add(Integer.valueOf(typedArrayObtainTypedArray4.getResourceId(i4, 0)));
            }
            typedArrayObtainTypedArray4.recycle();
        }
        this.h.getClass();
        C1608640rr1 c1608640rr1 = this.i;
        UIUtils.updateLayout(c1608640rr1.LJI.d, (int) UtilityKotlinExtentionsKt.LJIIIZ(68.0f), (int) UtilityKotlinExtentionsKt.LJIIIZ(220.0f));
        C1609090rrk c1609090rrk = c1608640rr1.LJI.a;
        UtilityKotlinExtentionsKt.LJIIIZ(68.0f);
        c1609090rrk.getClass();
        C1609090rrk c1609090rrk2 = c1608640rr1.LJI.a;
        UtilityKotlinExtentionsKt.LJIIIZ(200.0f);
        c1609090rrk2.getClass();
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        IImageModel avatarThumb = currentUser.getAvatarThumb();
        if (avatarThumb != null) {
            ((InterfaceC918970Zue) Observable.just(avatarThumb).observeOn(Schedulers.io()).flatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS887S0100000_3(avatarThumb, 794), 31)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(271), 31)).observeOn(AndroidSchedulers.mainThread()).as(c1608640rr1.LJI.autoDispose())).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1608640rr1, 752), 351), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(169), 351));
        }
        this.j = new OthersDiggAnimationControllerImpl(new InterfaceC1609450rsK(this) { // from class: X.0rrR
            public final C1608650rr2 LIZ;

            @Override // X.InterfaceC1609450rsK
            public final C1608650rr2 LIZ() {
                return this.LIZ;
            }

            {
                this.LIZ = new C1608650rr2(this);
            }
        });
        ALogger.i("preview_digg", "DiggWidget, success");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v9, types: [X.0rst, com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room;
        long id;
        InterfaceC1602690rhQ value;
        RoomContext roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        View view;
        C07YI c07yiLIZ;
        RoomContext roomContext2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn12;
        boolean z;
        RoomContext roomContext3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn13;
        C1608970rrY c1608970rrY;
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1608730rrA interfaceC1608730rrA;
        int currentPerformanceLevel;
        IStrategyService iStrategyService;
        InterfaceC1162204Zt<C1625106Hu> interfaceC1162204ZtUl1;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZJ;
        InterfaceC1702406ep<InterfaceC1602690rhQ> interfaceC1702406epJk1;
        ALogger.i("preview_digg", "DiggWidget, onLoad");
        this.f6627m = new CompositeDisposable();
        int i = 0;
        this.x = 0;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        DataCenterCommonFields dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter);
        IRoom room2 = dataCenterCommonFieldsCommon.getRoom();
        Object obj = null;
        if (room2 instanceof Room) {
            room = (Room) room2;
        } else {
            room = null;
        }
        this.z = room;
        this.A = dataCenterCommonFieldsCommon.isPortrait();
        this.B = dataCenterCommonFieldsCommon.isAnchor();
        if (this.z != null) {
            Qh(Integer.valueOf(r2.getUserCount()).intValue());
        }
        Room room3 = this.z;
        if (room3 != null) {
            id = room3.getId();
        } else {
            id = 0;
        }
        this.y = id;
        C1608530rqq.LIZ(this.z, "onLoad", this.B, isScreenPortrait(), this.G);
        RoomContext roomContext4 = getRoomContext();
        if (roomContext4 != null && (interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContext4)) != null && (interfaceC1702406epJk1 = interfaceC1583400rCJLIZJ.jk1()) != null) {
            value = interfaceC1702406epJk1.getValue();
        } else {
            value = null;
        }
        this.M = value;
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LIKE_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.DOUBLE_LIKE_HEART_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ROOM_STATS.getWsMethod(), this);
        } else {
            iMessageManager = null;
        }
        this.D = iMessageManager;
        DataCenter dataCenter2 = this.dataCenter;
        dataCenter2.observe("match_is_public_interact_tab", this);
        dataCenter2.observe("data_is_portrait", this);
        dataCenter2.observe("cmd_specific_behavior_loaded", this);
        dataCenter2.observe("cmd_specific_behavior_un_loaded", this);
        dataCenter2.observe("landscape_toolbar_button_change", this);
        dataCenter2.observe("cmd_all_widget_loaded", this);
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (interfaceC1162204ZtUl1 = dataContext.Ul1()) != null) {
            onEvent(interfaceC1162204ZtUl1.getValue());
            ((InterfaceC918970Zue) interfaceC1162204ZtUl1.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new DiggWidget$initEvents$2$1(this), 351));
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(FullDialogHoverEvent.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 756), 351));
        if (VrUtils.LJIILLIIL(this.dataCenter, false)) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(VrLandscapeEnterImmersedMode.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 757), 351));
        }
        InterfaceC1602690rhQ interfaceC1602690rhQ = this.M;
        if (interfaceC1602690rhQ != null) {
            interfaceC1602690rhQ.LIZJ().LIZIZ(this.b1);
            interfaceC1602690rhQ.LIZIZ().LIZIZ(this.g1);
        }
        if (this.L0.useStrategyPlatform && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null) {
            LiveData factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "flow_like_degrade_level", 0, false, false, 12, null);
            if (factor$default != null) {
                factor$default.observe(this, new AObjectS169S0100000_32(this, 58));
            }
            LiveData factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "tap_like_degrade_level", 0, false, false, 12, null);
            if (factor$default2 != null) {
                factor$default2.observe(this, new AObjectS169S0100000_32(this, 59));
            }
        }
        DiggTabCountView diggTabCountView = this.f;
        if (diggTabCountView != null && !diggTabCountView.i && C1408820mej.LIZ.getValue().booleanValue()) {
            diggTabCountView.i = true;
            ALogger.i("DiggTabCountView", "set typeface in trySetTypeface");
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(diggTabCountView.getContext().getAssets(), "font/ttlive_base_gift_combo_font.ttf");
                diggTabCountView.b.setTypeface(typefaceCreateFromAsset);
                diggTabCountView.c.setTypeface(typefaceCreateFromAsset);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(diggTabCountView.d, R.id._16e_res_0x7f0ab6d9)).setTypeface(typefaceCreateFromAsset);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(diggTabCountView.d, R.id._16d_res_0x7f0ab6d8)).setTypeface(typefaceCreateFromAsset);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.v.dig13", "trySetTypeface", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("DiggTabCountView", O.C("load font asset exception: ", e.getMessage()));
            }
        }
        C1709406fx c1709406fx = C1709906g2.k;
        C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(this.dataCenter);
        if (c1709906g2LIZIZ != null) {
            c1709906g2LIZIZ.al1().setValue(this);
        }
        runOnLivePreview(new ALambdaS916S0100000_32(this, 762));
        boolean z2 = DiggABHelper.LIZ;
        C1610410rts.LIZ(this.B);
        runOnLiveInner(new ALambdaS863S0100000_32(this, 276));
        runOnLivePreview(new ALambdaS916S0100000_32(this, 764));
        if (!this.L0.useStrategyPlatform && (!this.B || C1408640meR.LIZ.getValue().booleanValue())) {
            final InterfaceC1602690rhQ interfaceC1602690rhQ2 = this.M;
            final RoomContext roomContext5 = getRoomContext();
            ?? r7 = new BasePerformanceStrategyTask(interfaceC1602690rhQ2, roomContext5) { // from class: X.0rst
                public final InterfaceC1602690rhQ LIZ;
                public final RoomContext LIZIZ;

                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final boolean onTriggerEnhance(int i2, Map<String, String> map, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
                    return false;
                }

                public final boolean LIZ() {
                    if (this.LIZIZ == null || !C1408640meR.LIZ.getValue().booleanValue()) {
                        return false;
                    }
                    LiveMode streamType = this.LIZIZ.getRoom().getValue().getStreamType();
                    if (!this.LIZIZ.isAnchor().getValue().booleanValue()) {
                        return false;
                    }
                    if (streamType != LiveMode.MEDIA && streamType != LiveMode.VIDEO) {
                        return false;
                    }
                    return true;
                }

                {
                    this.LIZ = interfaceC1602690rhQ2;
                    this.LIZIZ = roomContext5;
                }

                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final void onTriggerOrigin(Map<String, String> extraInfo, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
                    HashMap map = new HashMap();
                    map.put(Scene.SCENE_SERVICE, "digg");
                    iPerformanceStrategyMonitor.updatePerformanceNotifyMonitor(map, 0);
                    if (LIZ()) {
                        C1609910rt4 c1609910rt4 = new C1609910rt4(DegradeScene.PERFORMANCE_FRAME, DegradeSceneLevel.Default.NONE, DegradeDimension.ROOM);
                        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                        InterfaceC1602690rhQ interfaceC1602690rhQ3 = this.LIZ;
                        if (interfaceC1602690rhQ3 != null) {
                            interfaceC1602690rhQ3.LIZ(c1609910rt4, extraInfo);
                        }
                    } else {
                        C1609910rt4 c1609910rt42 = new C1609910rt4(DegradeScene.PERFORMANCE_FRAME, DegradeSceneLevel.Default.NONE, DegradeDimension.GLOBAL);
                        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                        InterfaceC1602690rhQ interfaceC1602690rhQ4 = this.LIZ;
                        if (interfaceC1602690rhQ4 != null) {
                            interfaceC1602690rhQ4.LIZ(c1609910rt42, extraInfo);
                        }
                    }
                    iPerformanceStrategyMonitor.updatePerformanceExecuteMonitor(map, 0);
                }

                @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                public final boolean onTriggerDegrade(int i2, Map<String, String> extraInfo, IPerformanceStrategyMonitor iPerformanceStrategyMonitor) {
                    C1609910rt4 c1609910rt4;
                    HashMap map = new HashMap();
                    map.put(Scene.SCENE_SERVICE, "digg");
                    iPerformanceStrategyMonitor.updatePerformanceNotifyMonitor(map, i2);
                    if (!LIZ()) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 11) {
                                    c1609910rt4 = new C1609910rt4(DegradeScene.PERFORMANCE_FRAME, DegradeSceneLevel.PerformanceFrame.LOW_BATTERY, DegradeDimension.GLOBAL);
                                }
                            } else {
                                c1609910rt4 = new C1609910rt4(DegradeScene.PERFORMANCE_FRAME, DegradeSceneLevel.PerformanceFrame.LEVEL_TWO, DegradeDimension.GLOBAL);
                            }
                        } else {
                            c1609910rt4 = new C1609910rt4(DegradeScene.PERFORMANCE_FRAME, DegradeSceneLevel.PerformanceFrame.LEVEL_ONE, DegradeDimension.GLOBAL);
                        }
                        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                        InterfaceC1602690rhQ interfaceC1602690rhQ3 = this.LIZ;
                        if (interfaceC1602690rhQ3 != null) {
                            interfaceC1602690rhQ3.LIZ(c1609910rt4, extraInfo);
                        }
                    }
                    iPerformanceStrategyMonitor.updatePerformanceExecuteMonitor(map, i2);
                    return false;
                }
            };
            this.g = r7;
            IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager != 0) {
                iPerformanceStrategyManager.registerPerformanceStrategyTask(220, r7);
            }
            IPerformanceStrategyManager iPerformanceStrategyManager2 = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager2 != null) {
                currentPerformanceLevel = iPerformanceStrategyManager2.getCurrentPerformanceLevel();
            } else {
                currentPerformanceLevel = 0;
            }
            C1609800rst c1609800rst = this.g;
            if (c1609800rst != null) {
                IPerformanceStrategyMonitor iPerformanceStrategyMonitor = new IPerformanceStrategyMonitor() { // from class: X.0rrJ
                    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor
                    public final void updatePerformanceExecuteMonitor(Map<String, String> map, int i2) {
                    }

                    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor
                    public final void updatePerformanceNotifyMonitor(Map<String, String> map, int i2) {
                    }
                };
                if (currentPerformanceLevel == 1 || currentPerformanceLevel == 2 || currentPerformanceLevel == 11) {
                    c1609800rst.onTriggerDegrade(currentPerformanceLevel, new HashMap(), iPerformanceStrategyMonitor);
                }
            }
        }
        KeyEvent.Callback callback = this.c;
        if ((callback instanceof InterfaceC1608730rrA) && (interfaceC1608730rrA = (InterfaceC1608730rrA) callback) != null) {
            interfaceC1608730rrA.load();
        }
        Lazy lazy = DiggABHelper.LIZJ;
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        if (((C1608930rrU) value2).LIZ) {
            Object value3 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            if (((C1608930rrU) value3).LIZIZ && isScreenPortrait()) {
                if (((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardRecorder().LIZIZ(this.dataCenter, CardTypeAndPriority.AssembledIntroduceCard.getType(), MsgWindowPosition.BOTTOM_RIGHT)) {
                    if (this.P.booleanValue()) {
                        LJ(C1602860rhh.LIZIZ, true);
                    } else {
                        C1608970rrY c1608970rrY2 = this.d;
                        if (c1608970rrY2 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(c1608970rrY2);
                        }
                        SimpleDraweeView simpleDraweeView = this.e;
                        if (simpleDraweeView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(simpleDraweeView);
                        }
                    }
                    ALogger.i("DiggHide", "onLoad digg view gone");
                }
                Disposable disposableSubscribe = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(this.dataCenter).LIZIZ().LIZ().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 774), 351));
                if (disposableSubscribe != null) {
                    Ig(disposableSubscribe);
                }
            }
        }
        this.f6626Y = false;
        Room room4 = this.z;
        IMessageManager iMessageManager2 = this.D;
        InterfaceC1608350rqY interfaceC1608350rqYWh = wh();
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        this.L = new DiggEnableHelper(room4, iMessageManager2, interfaceC1608350rqYWh, dataCenter3);
        DataCenter dataCenter4 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
        if (!DataCenterExtensionsKt.isPortrait(dataCenter4, true)) {
            DataCenter dataCenter5 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter5, "dataCenter");
            if (DataCenterExtensionsKt.room(dataCenter5).isMergeVSRoom() && (c1608970rrY = this.d) != null && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, c1608970rrY, null, PlayerViewControl.KEY.DiggSelf, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, false, false, false);
            }
        }
        if (this.P.booleanValue()) {
            C1602750rhW c1602750rhW = this.Q;
            C1602780rhZ c1602780rhZ = C1602780rhZ.LIZIZ;
            DataCenter dataCenter6 = this.dataCenter;
            Boolean bool = Boolean.TRUE;
            if (dataCenter6 != null) {
                Object obj2 = dataCenter6.get("match_is_public_interact_tab", (String) null);
                if (obj2 instanceof Boolean) {
                    obj = obj2;
                }
                Boolean bool2 = (Boolean) obj;
                if (bool2 != null) {
                    bool = bool2;
                }
            }
            c1602750rhW.LJ(c1602780rhZ, !bool.booleanValue());
            C1602750rhW c1602750rhW2 = this.Q;
            C1602790rha c1602790rha = C1602790rha.LIZIZ;
            if (VrUtils.LJIILLIIL(this.dataCenter, false) && (roomContext3 = getRoomContext()) != null && (interfaceC1162204ZtKn13 = roomContext3.kn1()) != null && interfaceC1162204ZtKn13.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            c1602750rhW2.LJ(c1602790rha, z);
        } else {
            DataCenter dataCenter7 = this.dataCenter;
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.areEqual(dataCenter7.get("match_is_public_interact_tab", (String) bool3), bool3)) {
                this.contentView.setVisibility(0);
            } else {
                this.contentView.setVisibility(8);
            }
            if (VrUtils.LJIILLIIL(this.dataCenter, false) && (roomContext = getRoomContext()) != null && (interfaceC1162204ZtKn1 = roomContext.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue() && (view = this.contentView) != null) {
                view.setVisibility(8);
            }
        }
        if (VrUtils.LIZLLL(this.dataCenter) && isScreenPortrait() && (roomContext2 = getRoomContext()) != null && (interfaceC1162204ZtKn12 = roomContext2.kn1()) != null) {
            if (interfaceC1162204ZtKn12.getValue().booleanValue()) {
                i = 8;
            }
            c9(i);
            Disposable disposableSubscribe2 = interfaceC1162204ZtKn12.onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 765), 351));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            Ig(disposableSubscribe2);
        }
        this.N = true;
        if (isScreenPortrait() && (c07yiLIZ = C1460470o02.LIZ(this.dataCenter, this.y)) != null) {
            c07yiLIZ.PZ0(this.H1, true);
        }
    }

    public final void Jg(InterfaceC1608920rrT interfaceC1608920rrT, int[] iArr) {
        int i;
        C1608970rrY c1608970rrY = this.d;
        if (c1608970rrY == null) {
            return;
        }
        if (iArr == null) {
            iArr = interfaceC1608920rrT.a5();
        }
        int height = 0;
        if (1 < iArr.length) {
            i = iArr[1];
        } else {
            i = 0;
        }
        int[] iArr2 = new int[2];
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
        }
        int i2 = iArr2[1];
        View view2 = this.contentView;
        if (view2 != null) {
            height = view2.getHeight();
        }
        int i3 = (i2 + height) - i;
        if (i3 == LayoutParamExtensionsKt.LJ(c1608970rrY)) {
            return;
        }
        ALogger.i("preview_digg", "set new margin bottom: " + i3);
        this.L1 = i3;
        UIUtils.updateLayoutMargin(c1608970rrY, -3, -3, -3, i3);
        getClass();
    }

    @Override // X.InterfaceC1708806fr
    public final boolean gf(MotionEvent motionEvent, long j, PointF pointF, boolean z, boolean z2, boolean z3) {
        boolean z4;
        Disposable disposableSubscribe;
        int i;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        boolean z5;
        Room room;
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        Eh();
        RoomContext dataContext = getDataContext();
        if (dataContext != null && dataContext.LLFZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4 && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null && c06xkProvideVSPlayerViewControlService.getLockStatus()) {
            ALogger.i("preview_digg", "onScreenTap, return false for vs");
            return false;
        }
        if ((this.L.LIZLLL() || isRunOnLivePreview()) && !Ah() && !uh()) {
            if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                Ih();
                PublishSubject<Unit> publishSubject = this.K;
                if (publishSubject != null) {
                    publishSubject.onNext(Unit.INSTANCE);
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (!isRunOnLivePreview()) {
                    ALogger.i("preview_digg", "onScreenTap, return false for inner not login");
                    return false;
                }
                if (jElapsedRealtime - this.P1 <= j) {
                    this.P1 = SystemClock.elapsedRealtime();
                    ALogger.i("preview_digg", "onScreenTap, return true for live preview not login");
                    return true;
                }
                this.P1 = SystemClock.elapsedRealtime();
                ALogger.i("preview_digg", "onScreenTap, return false for live preview not login");
                return false;
            }
            Disposable disposable = this.F;
            if (disposable == null || disposable.isDisposed()) {
                Kh();
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            try {
                if (jElapsedRealtime2 - this.w > j && !z) {
                    this.x = 0;
                    ALogger.i("preview_digg", "onScreenTap, return false can't digg");
                    return false;
                }
                OthersDiggAnimationControllerImpl othersDiggAnimationControllerImpl = this.j;
                if (othersDiggAnimationControllerImpl != null) {
                    othersDiggAnimationControllerImpl.LIZLLL = false;
                    othersDiggAnimationControllerImpl.LJ();
                    ALogger.d("PauseAnim", "OthersDiggAnimationControllerImpl pause");
                }
                Disposable disposable2 = this.C;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                if (!InteractivityOpt.LIZ) {
                    disposableSubscribe = ((InterfaceC918970Zue) Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 766), 351));
                } else {
                    disposableSubscribe = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 767), 351));
                }
                this.C = disposableSubscribe;
                this.x++;
                if (this.B) {
                    Bh();
                    C1608770rrE c1608770rrE = C1608770rrE.LIZ;
                    Object objLIZJ = InteractivityOpt.LIZJ(c1608770rrE);
                    Intrinsics.checkNotNullExpressionValue(objLIZJ, "getSettingValue(...)");
                    int iIntValue = ((Number) objLIZJ).intValue();
                    int i2 = this.x;
                    if (i2 < 0 || i2 >= iIntValue) {
                        Object objLIZJ2 = InteractivityOpt.LIZJ(c1608770rrE);
                        Intrinsics.checkNotNullExpressionValue(objLIZJ2, "getSettingValue(...)");
                        int iIntValue2 = ((Number) objLIZJ2).intValue();
                        Object objLIZJ3 = InteractivityOpt.LIZJ(C1608780rrF.LIZ);
                        Intrinsics.checkNotNullExpressionValue(objLIZJ3, "getSettingValue(...)");
                        int iIntValue3 = ((Number) objLIZJ3).intValue();
                        int i3 = this.x;
                        if (iIntValue2 > i3 || i3 >= iIntValue3) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5 || !this.A || ((room = this.z) != null && room.isMediaRoom())) {
                            xh();
                            if (State.CLEAR == null && th() != null) {
                                int i4 = C1608490rqm.LIZIZ;
                                Intrinsics.throwUninitializedPropertyAccessException("avatarScaleView");
                                throw null;
                            }
                        } else if (th() == null) {
                            if (xh() != null) {
                                State state = State.CLEAR;
                                throw null;
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("avatarScaleView");
                            throw null;
                        }
                    } else {
                        xh();
                        if (State.CLEAR == null) {
                            th();
                        }
                    }
                }
                Bitmap bitmapFh = Fh();
                if (bitmapFh != null && this.L.LIZJ()) {
                    this.h.LIZIZ(bitmapFh, motionEvent, pointF);
                }
                Bitmap bitmap = this.i.LIZ;
                if (bitmapFh != null && bitmap != null && this.L.LIZ() && !z3) {
                    this.i.LJFF(bitmap, bitmapFh);
                }
                PublishSubject<Integer> publishSubject2 = this.E;
                if (z2) {
                    i = 2;
                } else {
                    i = 1;
                }
                publishSubject2.onNext(Integer.valueOf(i));
                InterfaceC1608350rqY interfaceC1608350rqYWh = wh();
                if (interfaceC1608350rqYWh != null) {
                    interfaceC1608350rqYWh.Z71();
                }
                C1709406fx c1709406fx = C1709906g2.k;
                DataCenter dataCenter = this.dataCenter;
                c1709406fx.getClass();
                C1709906g2 c1709906g2LIZIZ = C1709406fx.LIZIZ(dataCenter);
                if (c1709906g2LIZIZ != null && (interfaceC1162204ZtZk1 = c1709906g2LIZIZ.Zk1()) != null) {
                    interfaceC1162204ZtZk1.setValue(Long.valueOf(System.currentTimeMillis()));
                }
                ALogger.i("preview_digg", "onScreenTap, return true can digg");
                return true;
            } finally {
                this.w = jElapsedRealtime2;
            }
        }
        uh();
        Ih();
        ALogger.i("preview_digg", "onScreenTap, return false for can digg");
        return false;
    }
}
