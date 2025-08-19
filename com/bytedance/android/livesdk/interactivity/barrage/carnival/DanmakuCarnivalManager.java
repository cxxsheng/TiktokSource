package com.bytedance.android.livesdk.interactivity.barrage.carnival;

import X.AbstractC1597600rZD;
import X.C06AH;
import X.C1414570mo0;
import X.C1578090r3k;
import X.C1585160rF9;
import X.C1594060rTV;
import X.C1602400rgx;
import X.C1718006hL;
import X.C909600ZfX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import X.InterfaceC1597730rZQ;
import X.InterfaceC1599330rc0;
import X.InterfaceC1599400rc7;
import X.InterfaceC1602420rgz;
import X.InterfaceC1702406ep;
import X.InterfaceC915640ZpH;
import X.RunnableC1602440rh1;
import X.RunnableC1602450rh2;
import X.RunnableC1602460rh3;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.NativePSTopViewType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ShowFinishType;
import com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.carnival.ui.ChatCarnivalView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.push.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DanmakuCarnivalManager implements InterfaceC1599330rc0, InterfaceC1597730rZQ {
    public static final /* synthetic */ int z = 0;
    public final DataCenter a;
    public final InterfaceC1591810rPs b;
    public final InterfaceC1599400rc7 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public long i;
    public InterfaceC915640ZpH j;
    public final Lazy k;
    public InterfaceC1597590rZC l;

    /* renamed from: m, reason: collision with root package name */
    public C1602400rgx f6582m;
    public final TransmitHandler n;
    public InterfaceC1602420rgz o;
    public Disposable p;
    public Disposable q;
    public long r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6583t;
    public final RunnableC1602460rh3 u;
    public final RunnableC1602450rh2 v;
    public final RunnableC1602440rh1 w;
    public final StateMachine<State, Event, SideEffect> x;
    public final String y;

    public static abstract class Event {

        public static final class Carnival extends Event {
            public static final Carnival INSTANCE = new Carnival();
        }

        public static final class End extends Event {
            public static final End INSTANCE = new End();
        }

        public static final class StartEnd extends Event {
            public static final StartEnd INSTANCE = new StartEnd();
        }

        public static final class Stop extends Event {
            public static final Stop INSTANCE = new Stop();
        }

        public static final class WarmUp extends Event {
            public static final WarmUp INSTANCE = new WarmUp();
        }

        public static final class Countdown extends Event {
            public final boolean directIn;

            private Object[] getObjects() {
                return new Object[]{Boolean.valueOf(this.directIn)};
            }

            public final Countdown copy(boolean z) {
                return new Countdown(z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Countdown) {
                    return CheckNpe.checkEqual(((Countdown) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            @Override // com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager.Event
            public String toString() {
                return CheckNpe.toStringFormat("DanmakuCarnivalManager$Event$Countdown:%s", getObjects());
            }

            public final boolean getDirectIn() {
                return this.directIn;
            }

            public Countdown(boolean z) {
                this.directIn = z;
            }
        }

        public static final class Start extends Event {
            public final InterfaceC915640ZpH msg;

            private Object[] getObjects() {
                return new Object[]{this.msg};
            }

            public final Start copy(InterfaceC915640ZpH msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                return new Start(msg);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Start) {
                    return CheckNpe.checkEqual(((Start) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            @Override // com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager.Event
            public String toString() {
                return CheckNpe.toStringFormat("DanmakuCarnivalManager$Event$Start:%s", getObjects());
            }

            public final InterfaceC915640ZpH getMsg() {
                return this.msg;
            }

            public Start(InterfaceC915640ZpH msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.msg = msg;
            }
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    public static abstract class SideEffect {

        public static final class EndingCarnival extends SideEffect {
            public static final EndingCarnival INSTANCE = new EndingCarnival();
        }

        public static final class InCarnival extends SideEffect {
            public static final InCarnival INSTANCE = new InCarnival();
        }

        public static final class StopCarnival extends SideEffect {
            public static final StopCarnival INSTANCE = new StopCarnival();
        }

        public static final class WarmingUp extends SideEffect {
            public static final WarmingUp INSTANCE = new WarmingUp();
        }

        public static final class StartCountdown extends SideEffect {
            public final boolean directIn;

            private Object[] getObjects() {
                return new Object[]{Boolean.valueOf(this.directIn)};
            }

            public final StartCountdown copy(boolean z) {
                return new StartCountdown(z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof StartCountdown) {
                    return CheckNpe.checkEqual(((StartCountdown) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            @Override // com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager.SideEffect
            public String toString() {
                return CheckNpe.toStringFormat("DanmakuCarnivalManager$SideEffect$StartCountdown:%s", getObjects());
            }

            public final boolean getDirectIn() {
                return this.directIn;
            }

            public StartCountdown(boolean z) {
                this.directIn = z;
            }
        }

        public static final class Started extends SideEffect {
            public final InterfaceC915640ZpH msg;

            private Object[] getObjects() {
                return new Object[]{this.msg};
            }

            public final Started copy(InterfaceC915640ZpH msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                return new Started(msg);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Started) {
                    return CheckNpe.checkEqual(((Started) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            @Override // com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager.SideEffect
            public String toString() {
                return CheckNpe.toStringFormat("DanmakuCarnivalManager$SideEffect$Started:%s", getObjects());
            }

            public final InterfaceC915640ZpH getMsg() {
                return this.msg;
            }

            public Started(InterfaceC915640ZpH msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.msg = msg;
            }
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    @Override // X.InterfaceC1599330rc0
    public final long LIZJ() {
        return this.r;
    }

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.y;
    }

    @Override // X.InterfaceC1599330rc0
    public final boolean LIZ() {
        return getCurrentMsg() instanceof GeneralCarnivalMessage;
    }

    @Override // X.InterfaceC1599330rc0
    public final boolean LJ() {
        return getCurrentMsg() instanceof ChatCarnivalMessage;
    }

    public static abstract class State {

        public static final class Countdown extends State {
            public static final Countdown INSTANCE = new Countdown();
        }

        public static final class Ending extends State {
            public static final Ending INSTANCE = new Ending();
        }

        public static final class Idle extends State {
            public static final Idle INSTANCE = new Idle();
        }

        public static final class InCarnival extends State {
            public static final InCarnival INSTANCE = new InCarnival();
        }

        public static final class Start extends State {
            public static final Start INSTANCE = new Start();
        }

        public static final class WarmUp extends State {
            public static final WarmUp INSTANCE = new WarmUp();
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    public final LimitQueue<ChatCarnivalMessage> LJIIIZ() {
        return (LimitQueue) this.k.getValue();
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        this.l = null;
        LJIIJ("onUnload");
    }

    @Override // X.InterfaceC1599330rc0
    public final InterfaceC915640ZpH getCurrentMsg() {
        InterfaceC915640ZpH interfaceC915640ZpH;
        if (this.f && (interfaceC915640ZpH = this.j) != null && interfaceC915640ZpH.getMessageId() > 0) {
            return this.j;
        }
        return null;
    }

    @Override // X.InterfaceC1599330rc0
    public final void reset() {
        if (!this.d && this.e) {
            LJIIJ("reset");
            Disposable disposable = this.p;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.q;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            LJIIIZ().clear();
            QmiHandler.removeCallbacksAndMessages2(this.n, null);
            this.x.transition(Event.Stop.INSTANCE, null);
            this.e = false;
        }
    }

    public final boolean LJIIJJI() {
        IVSPlayerService iVSPlayerService;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1591810rPs interfaceC1591810rPs = this.b;
        if (interfaceC1591810rPs == null || !Intrinsics.areEqual(interfaceC1591810rPs.LJJJJZI(), Boolean.TRUE) || !this.b.x0() || (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) == null || (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(this.a)) == null || (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(this.a)) == null || (interfaceC1162204ZtZk1 = c1718006hLProvideContext.Zk1()) == null || interfaceC1162204ZtZk1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1599330rc0
    public final void init() {
        InterfaceC1702406ep<C1594060rTV> interfaceC1702406epZ21;
        InterfaceC1702406ep<C1585160rF9> interfaceC1702406epHd0;
        BarrageSetting barrageSettingLIZ;
        if (!this.d && !this.e) {
            LJIIJ("init");
            boolean z2 = true;
            this.e = true;
            if (DataCenterMiddlewareExKt.isMiddlewarePortrait(this.a, true) || !C06AH.LIZ().LIZLLL() || (barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ()) == null || barrageSettingLIZ.isCarnivalBarrageOpen()) {
                z2 = false;
            }
            this.g = z2;
            InterfaceC1599400rc7 interfaceC1599400rc7 = this.c;
            if (interfaceC1599400rc7 != null && (interfaceC1702406epHd0 = interfaceC1599400rc7.Hd0()) != null) {
                interfaceC1702406epHd0.LIZ(new ALambdaS916S0100000_32(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
            }
            InterfaceC1599400rc7 interfaceC1599400rc72 = this.c;
            if (interfaceC1599400rc72 != null && (interfaceC1702406epZ21 = interfaceC1599400rc72.z21()) != null) {
                interfaceC1702406epZ21.LIZ(new ALambdaS916S0100000_32(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
            }
            Boolean value = C1414570mo0.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.f6583t = value.booleanValue();
            LJIILL(null);
        }
    }

    @Override // X.InterfaceC1599330rc0
    public final void release() {
        if (this.d) {
            return;
        }
        LJIIJ(BuildConfig.BUILD_TYPE);
        this.d = true;
        this.e = false;
        this.o = null;
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.q;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LJIIIZ().clear();
        QmiHandler.removeCallbacksAndMessages2(this.n, null);
        InterfaceC1599400rc7 interfaceC1599400rc7 = this.c;
        if (interfaceC1599400rc7 != null) {
            LJIILLIIL(interfaceC1599400rc7, AFLambdaS390S0000000_32.get$arr$(246));
        }
        this.f = false;
        this.r = -1L;
        this.f6582m = null;
        this.l = null;
        LJIILL(null);
    }

    public final void LJIILIIL() {
        ChatCarnivalMessage chatCarnivalMessagePoll;
        if (this.o == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processNextMsg release=");
            sb.append(this.d);
            sb.append(" disabled=");
            sb.append(this.g);
            sb.append(" running=");
            sb.append(this.f);
            sb.append(" msgNum=");
            sb.append(LJIIIZ().size());
            sb.append(" listener not set");
            LJIIJ(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("processNextMsg release=");
            sb2.append(this.d);
            sb2.append(" disabled=");
            sb2.append(this.g);
            sb2.append(" running=");
            sb2.append(this.f);
            sb2.append(" msgNum=");
            sb2.append(LJIIIZ().size());
            sb2.append(" listener set");
            LJIIJ(StringBuilderCache.release(sb2));
        }
        if (!this.d && !this.g && (chatCarnivalMessagePoll = LJIIIZ().poll()) != null) {
            if (this.f) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("carnival is running. discard msg. id=");
                sb3.append(chatCarnivalMessagePoll.getMessageId());
                LJIIJ(StringBuilderCache.release(sb3));
                return;
            }
            LJIIL(chatCarnivalMessagePoll);
        }
    }

    public final void LJIIJ(String str) {
        ALogger.i("DanmakuCarnivalManager", str);
    }

    @Override // X.InterfaceC1597720rZP
    public final void LIZIZ(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        LJIIJ("onLoad");
        this.l = container;
        container.LIZ(this);
    }

    @Override // X.InterfaceC1597730rZQ
    public final void LJIIIIZZ(InterfaceC1597630rZG view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getType().getPriority() > NativePSTopViewType.ChatCarnival.getPriority()) {
            reset();
        }
    }

    public final void LJIILJJIL(final InterfaceC915640ZpH interfaceC915640ZpH) {
        InterfaceC1597590rZC interfaceC1597590rZC = this.l;
        if (interfaceC1597590rZC != null) {
            interfaceC1597590rZC.LIZIZ(new AbstractC1597600rZD<InterfaceC915640ZpH>(this, interfaceC915640ZpH) { // from class: X.0rgx
                public final /* synthetic */ DanmakuCarnivalManager LJIILIIL;

                @Override // X.InterfaceC1597630rZG
                public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    this.LJIILIIL.LJIIJ("onShowFinish");
                    return CleanStrategy.NONE;
                }

                @Override // X.InterfaceC1597630rZG
                public final void LJII(InterfaceC1597590rZC container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    DanmakuCarnivalManager danmakuCarnivalManager = this.LJIILIIL;
                    danmakuCarnivalManager.f6582m = this;
                    danmakuCarnivalManager.x.transition(new DanmakuCarnivalManager.Event.Start((InterfaceC915640ZpH) this.LJIIL), null);
                }

                @Override // X.InterfaceC1597630rZG
                public final void LIZIZ(DiscardReason reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    DanmakuCarnivalManager danmakuCarnivalManager = this.LJIILIIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((InterfaceC915640ZpH) this.LJIIL).getMessageId());
                    sb.append(" is discard. reason=");
                    sb.append(reason);
                    danmakuCarnivalManager.LJIIJ(StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1597630rZG
                public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    this.LJIILIIL.LJIIJ("onInterrupt");
                    DanmakuCarnivalManager danmakuCarnivalManager = this.LJIILIIL;
                    danmakuCarnivalManager.f6582m = null;
                    danmakuCarnivalManager.reset();
                    return CleanStrategy.NONE;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(interfaceC915640ZpH, "msg");
                    this.LJIILIIL = this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("carnival_");
                    sb.append(interfaceC915640ZpH.getMessageId());
                    String strRelease = StringBuilderCache.release(sb);
                    NativePSTopViewType nativePSTopViewType = NativePSTopViewType.ChatCarnival;
                    ConflictStrategy conflictStrategy = ConflictStrategy.DISCARD;
                    super(strRelease, nativePSTopViewType, 0L, 0, 0, 0, 0L, conflictStrategy, conflictStrategy, ConflictStrategy.INTERRUPT, false, interfaceC915640ZpH.getHighlightAreaPriorityConfig(), interfaceC915640ZpH, 1024);
                }
            });
        } else {
            this.x.transition(new Event.Start(interfaceC915640ZpH), null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0rh1] */
    public DanmakuCarnivalManager(DataCenter dataCenter) {
        InterfaceC1591810rPs roomDataContext;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L);
        } else {
            roomDataContext = null;
        }
        this.b = roomDataContext;
        this.c = C1578090r3k.LIZIZ();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(310));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanmakuCarnivalManager_<init>_mainHandler");
        this.n = transmitHandler;
        this.r = -1L;
        this.u = new RunnableC1602460rh3(this);
        this.v = new RunnableC1602450rh2(this);
        this.w = new Runnable() { // from class: X.0rh1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.x.transition(new DanmakuCarnivalManager.Event.Countdown(false), null);
            }
        };
        this.x = C909600ZfX.LIZ(new ALambdaS916S0100000_32(this, 517));
        this.y = "DanmakuCarnivalManager";
    }

    @Override // X.InterfaceC1599330rc0
    public final void LJFF(InterfaceC1602420rgz interfaceC1602420rgz) {
        boolean z2;
        InterfaceC915640ZpH interfaceC915640ZpH;
        InterfaceC1602420rgz interfaceC1602420rgz2;
        if (interfaceC1602420rgz != null) {
            LJIIJ("setListener");
        } else {
            LJIIJ("setListener null");
        }
        if (interfaceC1602420rgz != null && !Intrinsics.areEqual(this.o, interfaceC1602420rgz)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o = interfaceC1602420rgz;
        if (z2 && this.e && !Intrinsics.areEqual(this.x.LIZIZ(), State.Idle.INSTANCE) && (interfaceC915640ZpH = this.j) != null && (interfaceC1602420rgz2 = this.o) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncListenerState to ");
            sb.append(this.x.LIZIZ());
            LJIIJ(StringBuilderCache.release(sb));
            State stateLIZIZ = this.x.LIZIZ();
            if (Intrinsics.areEqual(stateLIZIZ, State.WarmUp.INSTANCE)) {
                interfaceC1602420rgz2.LJI(this, interfaceC915640ZpH, true);
                interfaceC1602420rgz2.LJFF(this, interfaceC915640ZpH);
            } else {
                if (!Intrinsics.areEqual(stateLIZIZ, State.InCarnival.INSTANCE)) {
                    return;
                }
                interfaceC1602420rgz2.LJI(this, interfaceC915640ZpH, this.h);
                if (this.h) {
                    interfaceC1602420rgz2.LJFF(this, interfaceC915640ZpH);
                }
                interfaceC1602420rgz2.LIZLLL(this, interfaceC915640ZpH);
            }
        }
    }

    public final void LJIILL(String str) {
        if (!this.f6583t) {
            return;
        }
        try {
            Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live_comment_activity", str)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update monitor tag ");
            sb.append(str);
            LJIIJ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.car35.dan20", "umotag", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere("carnival add monitor tag failed", null, e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update monitor tag ");
            sb2.append(str);
            sb2.append(" failed");
            ALogger.e("DanmakuCarnivalManager", StringBuilderCache.release(sb2), e);
        }
    }

    @Override // X.InterfaceC1599330rc0
    public final void LJI(boolean z2) {
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs;
        if (!this.d && z2 != this.g) {
            ChatCarnivalMessage value = null;
            Long lValueOf = null;
            value = null;
            if (!DataCenterMiddlewareExKt.isMiddlewarePortrait(this.a, true)) {
                if (z2) {
                    this.g = true;
                    if (this.f) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("disable carnival danmaku and force stop carnival. msgId=");
                        InterfaceC915640ZpH interfaceC915640ZpH = this.j;
                        if (interfaceC915640ZpH != null) {
                            lValueOf = Long.valueOf(interfaceC915640ZpH.getMessageId());
                        }
                        sb.append(lValueOf);
                        LJIIJ(StringBuilderCache.release(sb));
                        this.x.transition(Event.Stop.INSTANCE, null);
                        return;
                    }
                    LJIIJ("disable carnival danmaku");
                    return;
                }
                InterfaceC1599400rc7 interfaceC1599400rc7 = this.c;
                if (interfaceC1599400rc7 != null && (interfaceC1162704ZyGs = interfaceC1599400rc7.gs()) != null) {
                    value = interfaceC1162704ZyGs.getValue();
                }
                this.g = false;
                if (value != null && value.getMessageId() > 0 && (value.f == 0 || value.LJIILJJIL() > ImSdkSlowDbOpCostLimitSettings.DEFAULT)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("enable and resume carnival. msgId=");
                    sb2.append(value.getMessageId());
                    LJIIJ(StringBuilderCache.release(sb2));
                    LJIIL(value);
                    return;
                }
                LJIIJ("enable carnival");
                LJIILIIL();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        if (r3 != 3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
    
        if (r3 != 3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016b, code lost:
    
        if (com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.isMiddlewarePortrait(r10.a, true) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016d, code lost:
    
        r1 = "portrait";
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016f, code lost:
    
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append("on carnival message. not support in ");
        r2.append(r1);
        r2.append(". supportShowType=");
        r2.append(r11.A);
        com.bytedance.android.live.core.log.ALogger.e("DanmakuCarnivalManager", com.bytedance.memoryx.StringBuilderCache.release(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x018f, code lost:
    
        r1 = "landscape";
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(final com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage r11) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager.LJIIL(com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage):void");
    }

    public static void LJIILLIIL(InterfaceC1599400rc7 interfaceC1599400rc7, Function1 function1) {
        if (!interfaceC1599400rc7.k30()) {
            function1.invoke(interfaceC1599400rc7);
        }
    }

    @Override // X.InterfaceC1599330rc0
    public final void LIZLLL(ChatCarnivalView view, ViewGroup.LayoutParams layoutParams) {
        InterfaceC1597590rZC interfaceC1597590rZC;
        Intrinsics.checkNotNullParameter(view, "view");
        C1602400rgx c1602400rgx = this.f6582m;
        if (c1602400rgx != null && (interfaceC1597590rZC = this.l) != null) {
            interfaceC1597590rZC.LIZLLL(c1602400rgx, view, layoutParams);
        }
    }

    @Override // X.InterfaceC1597730rZQ
    public final void LJII(InterfaceC1597630rZG view, ShowFinishType type) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type != ShowFinishType.DESTROY && type != ShowFinishType.INTERRUPT && view.getType().getPriority() > NativePSTopViewType.ChatCarnival.getPriority()) {
            init();
        }
    }
}
