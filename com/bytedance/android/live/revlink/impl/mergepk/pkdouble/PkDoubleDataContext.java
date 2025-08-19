package com.bytedance.android.live.revlink.impl.mergepk.pkdouble;

import X.AbstractC20915216mB;
import X.AbstractC20930516oe;
import X.C0AHR;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1611370rvQ;
import X.C1627510sLS;
import X.C1639270seQ;
import X.C17G4;
import X.C17PT;
import X.C183P;
import X.C20864816e3;
import X.C20868316ec;
import X.C20869516eo;
import X.C20875216fj;
import X.C20878916gK;
import X.C20880916ge;
import X.C20881816gn;
import X.C20892516iW;
import X.C20892816iZ;
import X.C20900016jj;
import X.C20903316kG;
import X.C20903816kL;
import X.C20905316ka;
import X.C20905716ke;
import X.C20910016lL;
import X.C20912516lk;
import X.C20915316mC;
import X.C20915516mE;
import X.C20916716mQ;
import X.C20918416mh;
import X.C20924216nd;
import X.C20924616nh;
import X.C20926216nx;
import X.C20935816pV;
import X.C20936016pX;
import X.C20939316q4;
import X.C20958016t5;
import X.C20965816uL;
import X.C20965916uM;
import X.C20972416vP;
import X.C21000716zy;
import X.C210257179o;
import X.C21041517Fq;
import X.C21198317qk;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C658270Pl8;
import X.C946800adX;
import X.C959950ayk;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641440shv;
import X.InterfaceC1641590siA;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC20882216gr;
import X.InterfaceC20888916hw;
import X.InterfaceC20889516i2;
import X.InterfaceC20896116j6;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905216kZ;
import X.InterfaceC20905916kg;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912116lg;
import X.InterfaceC20912416lj;
import X.InterfaceC20915016m9;
import X.InterfaceC20916816mR;
import X.InterfaceC20932116ou;
import X.InterfaceC20941316qO;
import X.InterfaceC21046917Hs;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PKBizType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleFinishResponse;
import com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleSeasonPkResultMessage;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishExtra;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleFrontRankMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkDoubleDataContext extends C1627510sLS implements InterfaceC20916816mR, InterfaceC20912416lj, InterfaceC1641440shv, InterfaceC21046917Hs, InterfaceC20905916kg, InterfaceC20889516i2 {
    public static final /* synthetic */ int Z = 0;
    public long A;
    public boolean B;
    public String C;
    public Integer D;
    public String E;
    public String F;
    public int G;
    public final MutableLiveData H;
    public final MutableLiveData I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<IBattleSeasonPkResultMessage> f6079J;
    public final MutableLiveData<Boolean> K;
    public final MutableLiveData<Boolean> L;
    public final MutableLiveData<Boolean> M;
    public final MutableLiveData<C959950ayk> N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Integer> f6080O;
    public final PublishSubject<Boolean> P;
    public final MutableLiveData<Boolean> Q;
    public final C20965816uL R;
    public String S;
    public boolean T;
    public int U;
    public final C20965916uM V;
    public final MutableLiveData<List<C20972416vP<IAnchorLinkUser>>> W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS180S0100000_43 f6081X;

    /* renamed from: Y, reason: collision with root package name */
    public final C20869516eo f6082Y;
    public String b;
    public final InterfaceC20896516jA c;
    public final InterfaceC20888916hw d;
    public final InterfaceC1487320ohL e;
    public final InterfaceC20901816k1 f;
    public final InterfaceC1641590siA g;
    public final InterfaceC1628390sMs h;
    public final InterfaceC20901616jz i;
    public final InterfaceC20912416lj j;
    public final CompositeDisposable k;
    public final PkBaseDataContext l;

    /* renamed from: m, reason: collision with root package name */
    public int f6083m;
    public final int n;
    public int o;
    public final MutableLiveData<IBaseUser> p;
    public final MutableLiveData<String> q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C17G4 f6084t;
    public final C20910016lL u;
    public boolean v;
    public List<String> w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC20912416lj
    public final void a7() {
        this.j.a7();
    }

    @Override // X.InterfaceC1641440shv
    public final void onEnterRoom() {
    }

    @Override // X.InterfaceC1641440shv
    public final void onExitRoom() {
        this.x = true;
    }

    @Override // X.InterfaceC20905916kg
    public final int DE0() {
        return this.o;
    }

    @Override // X.InterfaceC20905916kg
    public final int Dm() {
        return this.G;
    }

    @Override // X.InterfaceC20905916kg
    public final LiveData<List<IMvpListInfo.IMvpExtra>> Ea1() {
        return this.I;
    }

    @Override // X.InterfaceC20905916kg
    public final LiveData<List<IMvpListInfo.IMvpExtra>> Ec1() {
        return this.H;
    }

    @Override // X.InterfaceC20905916kg
    public final C20965916uM IB() {
        return this.V;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean LZ0() {
        return this.y;
    }

    @Override // X.InterfaceC20905916kg
    public final int P70() {
        return this.U;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Boolean> Pj0() {
        return this.M;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData R3() {
        return this.p;
    }

    @Override // X.InterfaceC20905916kg
    public final LiveData UD0() {
        return this.q;
    }

    @Override // X.InterfaceC20905916kg
    public final PublishSubject<Boolean> XI0() {
        return this.P;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean XJ() {
        return this.z;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Boolean> Yp() {
        return this.L;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Boolean> aI0() {
        return this.K;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<C959950ayk> bn0() {
        return this.N;
    }

    @Override // X.InterfaceC20905916kg
    public final String ee0() {
        return this.S;
    }

    @Override // X.InterfaceC20905916kg
    public final Integer fQ() {
        return this.D;
    }

    @Override // X.InterfaceC20905916kg
    public final String getConnectionType() {
        return this.C;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.i;
    }

    @Override // X.InterfaceC20905916kg
    public final String getEndReason() {
        return this.E;
    }

    @Override // X.InterfaceC20905916kg
    public final int getInviteType() {
        return this.n;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.i;
    }

    @Override // X.InterfaceC20905916kg
    public final long getLinkStartTime() {
        return this.A;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean gi0() {
        return this.B;
    }

    @Override // X.InterfaceC20905916kg
    public final MutableLiveData<Integer> md0() {
        return this.f6080O;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean pm() {
        return this.x;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean rI0() {
        return this.T;
    }

    @Override // X.InterfaceC20905916kg
    public final String xO0() {
        return this.F;
    }

    @Override // X.InterfaceC21046917Hs
    public final boolean LJJLI() {
        return this.l.f6074Y instanceof C20915316mC;
    }

    @Override // X.InterfaceC21046917Hs
    public final boolean LLLF() {
        return this.l.f6074Y instanceof C20918416mh;
    }

    @Override // X.InterfaceC21046917Hs
    public final IBattleShellConfig getShellConfig() {
        return this.l.Xj();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes12.dex */
    public static final class BattleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattleType[] $VALUES;
        public static final BattleType ACTIVITY_PK;
        public static final BattleType AGAIN_PK;
        public static final BattleType NORMAL_PK;
        public static final BattleType PLAYBOE3ROUND_PK;

        public static EnumEntries<BattleType> getEntries() {
            return $ENTRIES;
        }

        public static BattleType[] values() {
            return (BattleType[]) $VALUES.clone();
        }

        static {
            BattleType battleType = new BattleType("NORMAL_PK", 0);
            NORMAL_PK = battleType;
            BattleType battleType2 = new BattleType("AGAIN_PK", 1);
            AGAIN_PK = battleType2;
            BattleType battleType3 = new BattleType("PLAYBOE3ROUND_PK", 2);
            PLAYBOE3ROUND_PK = battleType3;
            BattleType battleType4 = new BattleType("ACTIVITY_PK", 3);
            ACTIVITY_PK = battleType4;
            BattleType[] battleTypeArr = {battleType, battleType2, battleType3, battleType4};
            $VALUES = battleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battleTypeArr);
        }

        public static BattleType valueOf(String str) {
            return (BattleType) Enum.valueOf(BattleType.class, str);
        }

        public BattleType(String str, int i) {
        }
    }

    public final C20903316kG LLLIIII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.f;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final boolean isAnchor() {
        C17G4 c17g4 = this.f6084t;
        if (c17g4 == null || !c17g4.Qv()) {
            return false;
        }
        return true;
    }

    public final IRoom getRoom() {
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.e;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        return (IRoom) iRoomBaseSF0;
    }

    @Override // X.InterfaceC20905916kg
    public final boolean L90() {
        List list;
        String strLJ;
        IMvpListInfo.IMvpExtra iMvpExtra;
        C20880916ge c20880916geLLLLZLL;
        Collection collection = (Collection) this.H.getValue();
        if (collection != null && !collection.isEmpty() && (list = (List) this.H.getValue()) != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                InterfaceC20901816k1 interfaceC20901816k1 = this.f;
                String userId = null;
                if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
                    strLJ = c20880916geLLLLZLL.LJ();
                } else {
                    strLJ = null;
                }
                List list2 = (List) this.H.getValue();
                if (list2 != null && (iMvpExtra = (IMvpListInfo.IMvpExtra) list2.get(i)) != null) {
                    userId = iMvpExtra.getUserId();
                }
                if (Intrinsics.areEqual(strLJ, userId)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        r3 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1() {
        /*
            r4 = this;
            boolean r0 = r4.r
            r3 = 0
            if (r0 == 0) goto L42
            X.16kG r0 = r4.LLLIIII()
            r2 = 1
            if (r0 == 0) goto L21
            boolean r0 = r0.LJIJJLI()
            if (r0 != r2) goto L21
            X.16kG r0 = r4.LLLIIII()
            if (r0 == 0) goto L40
            boolean r0 = r0.LJFF()
            if (r0 != r2) goto L40
        L1e:
            r4.B = r3
            return
        L21:
            int r1 = r4.n
            r0 = 13
            if (r1 != r0) goto L34
            X.16kG r0 = r4.LLLIIII()
            if (r0 == 0) goto L40
            boolean r0 = r0.LJFF()
            if (r0 != r2) goto L40
            goto L1e
        L34:
            X.16kG r0 = r4.LLLIIII()
            if (r0 == 0) goto L1e
            boolean r0 = r0.LJFF()
            if (r0 != r2) goto L1e
        L40:
            r3 = 1
            goto L1e
        L42:
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r0 = r4.l
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher r0 = r0.l
            if (r0 == 0) goto L1e
            boolean r3 = r0.LJIIIIZZ
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext.bl1():void");
    }

    public final void dl1() {
        Disposable disposableSubscribe;
        String str = this.b;
        if (str != null && str.length() > 0) {
            C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
            String str2 = this.b;
            if (str2 == null) {
                str2 = "";
            }
            Single<IBaseUser> singleQd1 = c17pt.Qd1(str2);
            if (singleQd1 != null && (disposableSubscribe = singleQd1.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 407), 734), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 408), 735))) != null) {
                DisposableKt.bind(disposableSubscribe, this.k);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not query, uid: ");
        sb.append(this.b);
        C21223317um.LIZ("PkGuestInfoWidget", StringBuilderCache.release(sb));
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, PkDoubleDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkDoubleDataContext) this.receiver).Zk1(interfaceC1638720sdX);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext$2, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, PkDoubleDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkDoubleDataContext) this.receiver).Zk1(interfaceC1638720sdX);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext$3, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, PkDoubleDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkDoubleDataContext) this.receiver).Zk1(interfaceC1638720sdX);
        }
    }

    @Override // X.InterfaceC20916816mR
    public final void gS(ILinkMicBattleMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.T = message.getCanSwitchMulti();
    }

    @Override // X.InterfaceC20916816mR
    public final void mp0(ILinkMicBattleEndPunishMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        a7();
    }

    public final void Zk1(InterfaceC1638720sdX interfaceC1638720sdX) {
        NextLiveData<Boolean> nextLiveDataXN;
        if (interfaceC1638720sdX == null) {
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleFrontRankMessageBridge) {
            InterfaceC20896516jA interfaceC20896516jA = this.c;
            if (interfaceC20896516jA != null && (nextLiveDataXN = interfaceC20896516jA.XN()) != null) {
                nextLiveDataXN.setValue(Boolean.TRUE);
            }
            this.Q.setValue(Boolean.TRUE);
            return;
        }
        if (interfaceC1638720sdX instanceof IBattleSeasonPkResultMessageBridge) {
            this.f6079J.postValue(((FlexModel) interfaceC1638720sdX).castTo(IBattleSeasonPkResultMessage.class));
        } else {
            if (!(interfaceC1638720sdX instanceof ILinkMicBattleTeamTaskMessageBridge)) {
                return;
            }
            ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleTeamTaskMessage.class);
        }
    }

    public final void al1(List list) {
        Object ownerUserIdString;
        Iterator it = list.iterator();
        while (true) {
            ownerUserIdString = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strLIZ = C1639270seQ.LIZ(((IPkLinkUserInfo) next).getUser());
            IRoom room = getRoom();
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            }
            if (!Intrinsics.areEqual(strLIZ, ownerUserIdString)) {
                ownerUserIdString = next;
                break;
            }
        }
        IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) ownerUserIdString;
        if (iPkLinkUserInfo != null) {
            String strLIZ2 = C1639270seQ.LIZ(iPkLinkUserInfo.getUser());
            if (!Intrinsics.areEqual(strLIZ2, this.b)) {
                this.b = strLIZ2;
                dl1();
            }
        }
    }

    @Override // X.InterfaceC20916816mR
    public final void Mk0(ILinkMicBattleFinishMessage message) {
        String initiatorId;
        String string;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20932116ou interfaceC20932116ouLJLLLLLL;
        C20916716mQ c20916716mQX0;
        Intrinsics.checkNotNullParameter(message, "message");
        a7();
        IBattleMessageSetting battleSetting = message.getBattleSetting();
        Map<String, PkBaseResult> mapLIZ = null;
        if (battleSetting != null) {
            initiatorId = battleSetting.getInitiatorId();
        } else {
            initiatorId = null;
        }
        cl1(message.getEndReason(), initiatorId, this.x);
        int endReason = message.getEndReason();
        String str = "0";
        if (endReason != 0) {
            if (endReason != 1) {
                if (endReason != 4) {
                    if (endReason != 5) {
                        if (endReason != 6) {
                            if (endReason != 8) {
                                if (endReason != 16) {
                                    switch (endReason) {
                                        case 12:
                                            if (C20864816e3.LIZ()) {
                                                this.o = 0;
                                                this.x = false;
                                                this.y = false;
                                                this.z = false;
                                                this.A = 0L;
                                                this.B = false;
                                                this.F = "0";
                                                this.G = 0;
                                                this.r = true;
                                                this.s = true;
                                                this.v = false;
                                                this.w = new ArrayList();
                                                break;
                                            }
                                            break;
                                    }
                                    return;
                                }
                            }
                        } else {
                            if (isAnchor() && !this.x) {
                                C20910016lL c20910016lL = this.u;
                                message.getEndReason();
                                message.getKillFinishType();
                                c20910016lL.LJIJJ();
                            }
                            MutableLiveData<Map<String, PkBaseResult>> mutableLiveData = this.l.f6076t;
                            InterfaceC20901816k1 interfaceC20901816k12 = this.f;
                            if (interfaceC20901816k12 != null && (c20916716mQX0 = interfaceC20901816k12.X0()) != null) {
                                Map<String, IBattleUserInfo> battleUserInfoMap = message.getBattleUserInfoMap();
                                if (battleUserInfoMap != null) {
                                    mapLIZ = MapsKt__MapsKt.toMap(battleUserInfoMap);
                                }
                                mapLIZ = c20916716mQX0.LIZ(mapLIZ);
                            }
                            mutableLiveData.setValue(mapLIZ);
                            this.l.q = true;
                            Scheduler schedulerComputation = Schedulers.computation();
                            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                            Observable<Long> observableTimer = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS, schedulerComputation);
                            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                            DisposableKt.bind(observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, message, 68), 733)), this.k);
                            return;
                        }
                    }
                    this.u.LJ();
                    return;
                }
                bl1();
                if (!isAnchor()) {
                    return;
                }
                this.u.LJ();
                return;
            }
            if (!isAnchor() || this.x) {
                return;
            }
            C20910016lL c20910016lL2 = this.u;
            message.getEndReason();
            message.getKillFinishType();
            c20910016lL2.LJIJJ();
            if (C20864816e3.LIZ() || (interfaceC20901816k1 = this.f) == null || (interfaceC20932116ouLJLLLLLL = interfaceC20901816k1.LJLLLLLL()) == null) {
                return;
            }
            interfaceC20932116ouLJLLLLLL.LLL("finish_pk");
            return;
        }
        if (!isAnchor()) {
            return;
        }
        AbstractC20930516oe abstractC20930516oeOv0 = this.l.Ov0();
        abstractC20930516oeOv0.getClass();
        if (!(abstractC20930516oeOv0 instanceof C20958016t5) || this.x) {
            return;
        }
        C20910016lL c20910016lL3 = this.u;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.v) {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_feedback", str);
        List<String> list = this.w;
        if (list == null || (string = list.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("in_advance_reason", string);
        c20910016lL3.LJI(false, false, linkedHashMap);
    }

    @Override // X.InterfaceC20905916kg
    public final void vb(List list, boolean z) {
        this.v = z;
        this.w = list;
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext$7, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
        public AnonymousClass7(Object obj) {
            super(2, obj, PkDoubleDataContext.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
            invoke(list, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((PkDoubleDataContext) this.receiver).al1(p0);
        }
    }

    @Override // X.InterfaceC20916816mR
    public final void Sj1(AbstractC20930516oe abstractC20930516oe, AbstractC20930516oe abstractC20930516oe2, boolean z) {
        if (!isAnchor()) {
            ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).setNeedShowGiftEffectSwitch(true);
        }
        a7();
    }

    public final void cl1(int i, String str, boolean z) {
        C20900016jj c20900016jjS0;
        String strLIZJ;
        String strLJIILIIL;
        C20900016jj c20900016jjS02;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        String ownerUserIdString;
        InterfaceC20901816k1 interfaceC20901816k1 = this.f;
        Integer numValueOf = null;
        if (interfaceC20901816k1 != null) {
            c20900016jjS0 = interfaceC20901816k1.s0();
        } else {
            c20900016jjS0 = null;
        }
        String str2 = "";
        if (c20900016jjS0 == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c20900016jjS0.LIZJ();
        }
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        this.C = strLIZJ;
        InterfaceC1487320ohL interfaceC1487320ohL = this.e;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null && (ownerUserIdString = ((IRoom) iRoomBaseSF0).getOwnerUserIdString()) != null) {
            str2 = Intrinsics.areEqual(ownerUserIdString, str) ? "active" : "passive";
        }
        this.E = str2;
        if (i == 4 || i == 14 || i == 16) {
            if (Intrinsics.areEqual(str2, "active")) {
                this.E = "passive";
            } else {
                this.E = "active";
            }
        }
        this.D = Integer.valueOf(i);
        if (z) {
            this.E = "active";
        }
        C20903316kG c20903316kGLLLIIII = LLLIIII();
        if (c20903316kGLLLIIII != null && c20903316kGLLLIIII.LJIJJLI()) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.f;
            if (interfaceC20901816k12 != null && (c20900016jjS02 = interfaceC20901816k12.s0()) != null) {
                strLJIILIIL = c20900016jjS02.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            this.F = strLJIILIIL;
        } else {
            C20903316kG c20903316kGLLLIIII2 = LLLIIII();
            if (c20903316kGLLLIIII2 != null && c20903316kGLLLIIII2.LJFF()) {
                this.F = ProfileManager.VERSION;
            }
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.f;
        if (interfaceC20901816k13 != null && interfaceC20901816k13.s0() != null) {
            numValueOf = Integer.valueOf(C20905316ka.LIZIZ());
        }
        String strValueOf = String.valueOf(numValueOf);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        this.S = strValueOf;
    }

    @Override // X.InterfaceC20916816mR
    public final void j21(C20912516lk pkInfo, PkBaseStateMachine.Source source, AbstractC20930516oe toState) {
        Map<String, Boolean> followLeadMap;
        InterfaceC20901816k1 interfaceC20901816k1;
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        long startTimeMs;
        long jLIZ;
        String strG81;
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        Intrinsics.checkNotNullParameter(pkInfo, "pkInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (source == PkBaseStateMachine.Source.MetaUpdate) {
            PkBaseDataContext pkBaseDataContext = this.l;
            InterfaceC20901816k1 interfaceC20901816k12 = this.f;
            if (interfaceC20901816k12 == null || (interfaceC20882216grLLLLLLLLL = interfaceC20901816k12.LLLLLLLLL()) == null || (strG81 = interfaceC20882216grLLLLLLLLL.G81()) == null) {
                strG81 = LiveAudienceAvatarConfig.DEFAULT;
            }
            pkBaseDataContext.getClass();
            pkBaseDataContext.u1 = strG81;
        }
        InterfaceC20910516lQ interfaceC20910516lQ = pkInfo.LIZ;
        if (interfaceC20910516lQ != null) {
            this.o = (int) interfaceC20910516lQ.getMatchType();
            if (interfaceC20910516lQ.getPunishStartTimeMs() != 0) {
                startTimeMs = interfaceC20910516lQ.getPunishStartTimeMs() - C946800adX.LIZIZ();
            } else if (interfaceC20910516lQ.getStartTimeMs() != 0) {
                startTimeMs = (interfaceC20910516lQ.getStartTimeMs() - C946800adX.LIZIZ()) + (interfaceC20910516lQ.getDuration() * 1000);
            } else {
                startTimeMs = 0;
            }
            if (interfaceC20910516lQ.getPunishDuration() != 0) {
                jLIZ = interfaceC20910516lQ.getPunishDuration();
            } else {
                jLIZ = C20892816iZ.LIZ(interfaceC20910516lQ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("penal start count down ");
            sb.append((jLIZ * 1000) + startTimeMs);
            C21223317um.LIZLLL("ttlive_PkDoubleDataContext", StringBuilderCache.release(sb));
        }
        if (!isAnchor()) {
            ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).setNeedShowGiftEffectSwitch(true);
            return;
        }
        ILinkMicBattleFinishExtra iLinkMicBattleFinishExtra = pkInfo.LJIILIIL;
        String str = "";
        if (iLinkMicBattleFinishExtra == null || (followLeadMap = iLinkMicBattleFinishExtra.getFollowLeadMap()) == null) {
            return;
        }
        String str2 = this.b;
        if (str2 == null) {
            str2 = "";
        }
        if (!Intrinsics.areEqual(followLeadMap.get(str2), Boolean.TRUE) || (interfaceC20901816k1 = this.f) == null || (iPKLinkBizDataServiceM = interfaceC20901816k1.m()) == null) {
            return;
        }
        String str3 = this.b;
        if (str3 != null) {
            str = str3;
        }
        iPKLinkBizDataServiceM.gk1(str);
    }

    @Override // X.InterfaceC20916816mR
    public final void HN(PkBaseStateMachine.Source stateSource, IBattleFinishResponse iBattleFinishResponse, Throwable exception) {
        int endReason;
        InterfaceC20932116ou interfaceC20932116ouLJLLLLLL;
        boolean z;
        String str;
        String string;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20932116ou interfaceC20932116ouLJLLLLLL2;
        ApiException apiException;
        C20939316q4 c20939316q4X1;
        IBattleFinishResultInfo finishInfo;
        String initiatorId;
        Intrinsics.checkNotNullParameter(stateSource, "stateSource");
        if (isAnchor()) {
            PkBaseStateMachine.Source sourceLIZIZ = null;
            if (iBattleFinishResponse != null && (finishInfo = iBattleFinishResponse.getFinishInfo()) != null) {
                IBattleMessageSetting battleSetting = finishInfo.getBattleSetting();
                if (battleSetting != null) {
                    initiatorId = battleSetting.getInitiatorId();
                } else {
                    initiatorId = null;
                }
                cl1(finishInfo.getEndReason(), initiatorId, this.x);
            }
            PkBaseStateMachine.Source source = PkBaseStateMachine.Source.CutShort;
            boolean z2 = true;
            if (stateSource == source && (exception instanceof ApiServerException) && (apiException = (ApiException) exception) != null && apiException.getErrorCode() == 4004266) {
                C21198317qk.LIZIZ(((ApiServerException) exception).getPrompt(), 0);
                InterfaceC20901816k1 interfaceC20901816k12 = this.f;
                if (interfaceC20901816k12 != null && (c20939316q4X1 = interfaceC20901816k12.x1()) != null) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    c20939316q4X1.LJFF(linkedHashMap);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("finish_pk_failed_when_inviting: ");
                    sb.append(linkedHashMap);
                    C20878916gK.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
                    return;
                }
                return;
            }
            if (iBattleFinishResponse == null) {
                sourceLIZIZ = stateSource;
            } else {
                InterfaceC20901816k1 interfaceC20901816k13 = this.f;
                if (interfaceC20901816k13 != null && interfaceC20901816k13.c1() != null) {
                    IBattleFinishResultInfo finishInfo2 = iBattleFinishResponse.getFinishInfo();
                    if (finishInfo2 != null) {
                        endReason = finishInfo2.getEndReason();
                    } else {
                        endReason = 0;
                    }
                    sourceLIZIZ = C20915516mE.LIZIZ(endReason);
                }
            }
            if (sourceLIZIZ != source && sourceLIZIZ != PkBaseStateMachine.Source.RoomClose && sourceLIZIZ != PkBaseStateMachine.Source.NormalToMultiple) {
                if (sourceLIZIZ == PkBaseStateMachine.Source.RtcLinkerLeave && (interfaceC20901816k1 = this.f) != null && (interfaceC20932116ouLJLLLLLL2 = interfaceC20901816k1.LJLLLLLL()) != null) {
                    interfaceC20932116ouLJLLLLLL2.LLL("rtc_user_leaved_callback");
                }
            } else {
                InterfaceC20901816k1 interfaceC20901816k14 = this.f;
                if (interfaceC20901816k14 != null && (interfaceC20932116ouLJLLLLLL = interfaceC20901816k14.LJLLLLLL()) != null) {
                    interfaceC20932116ouLJLLLLLL.LLL("finish_pk");
                }
            }
            if (stateSource != PkBaseStateMachine.Source.PKTimeUp && stateSource != PkBaseStateMachine.Source.PunishTimeUp) {
                z = true;
            } else {
                z = false;
            }
            if (stateSource != PkBaseStateMachine.Source.PunishTimeUp) {
                AbstractC20930516oe abstractC20930516oeOv0 = this.l.Ov0();
                abstractC20930516oeOv0.getClass();
                if (abstractC20930516oeOv0 instanceof C20958016t5) {
                    C20910016lL c20910016lL = this.u;
                    if (sourceLIZIZ != PkBaseStateMachine.Source.RtcLinkerLeave) {
                        z2 = false;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (this.v) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    linkedHashMap2.put("is_feedback", str);
                    List<String> list = this.w;
                    if (list == null || (string = list.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap2.put("in_advance_reason", string);
                    c20910016lL.LJI(z, z2, linkedHashMap2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20916816mR
    public final void Su0(C20912516lk pkInfo, AbstractC20930516oe fromState, AbstractC20930516oe toState, PkBaseStateMachine.Source source, boolean z, PlayMode playMode) {
        long matchType;
        String strLIZJ;
        C20926216nx c20926216nxLLLIILIL;
        C20926216nx c20926216nxLLLIILIL2;
        C20900016jj c20900016jjS0;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        long jLJFF;
        String inviteMode;
        C20905716ke pkService;
        String voteDes;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ2;
        PkDoubleAnchorDataContext pkDoubleAnchorDataContext;
        C20892516iW c20892516iWJl1;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20924616nh c20924616nhA;
        C20924616nh c20924616nhA2;
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        InterfaceC20915016m9 interfaceC20915016m9L;
        InterfaceC20888916hw interfaceC20888916hw;
        C20875216fj c20875216fjF0;
        String strLIZIZ;
        String strG81;
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        Intrinsics.checkNotNullParameter(pkInfo, "pkInfo");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        Intrinsics.checkNotNullParameter(source, "source");
        IBattleAttachedInfo iBattleAttachedInfo = null;
        if (source == PkBaseStateMachine.Source.MetaUpdate) {
            PkBaseDataContext pkBaseDataContext = this.l;
            InterfaceC20901816k1 interfaceC20901816k12 = this.f;
            if (interfaceC20901816k12 == null || (interfaceC20882216grLLLLLLLLL = interfaceC20901816k12.LLLLLLLLL()) == null || (strG81 = interfaceC20882216grLLLLLLLLL.G81()) == null) {
                strG81 = LiveAudienceAvatarConfig.DEFAULT;
            }
            pkBaseDataContext.getClass();
            pkBaseDataContext.u1 = strG81;
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.f;
        if (interfaceC20901816k13 != null && (c20875216fjF0 = interfaceC20901816k13.F0()) != null) {
            long jZk1 = this.l.Zk1();
            PkBaseDataContext pkBaseDataContext2 = this.l;
            String str = pkBaseDataContext2.u1;
            AbstractC20915216mB abstractC20915216mB = pkBaseDataContext2.f6074Y;
            if (abstractC20915216mB != null) {
                strLIZIZ = abstractC20915216mB.LIZIZ();
            } else {
                strLIZIZ = "routine";
            }
            c20875216fjF0.LIZ(jZk1, str, strLIZIZ);
        }
        InterfaceC20910516lQ interfaceC20910516lQ = pkInfo.LIZ;
        if (interfaceC20910516lQ != null) {
            matchType = interfaceC20910516lQ.getMatchType();
        } else {
            matchType = 0;
        }
        this.o = (int) matchType;
        if (this.r) {
            bl1();
        }
        if (pkInfo.LIZ != null && (interfaceC20888916hw = this.d) != null) {
            interfaceC20888916hw.S60();
        }
        this.K.postValue(Boolean.FALSE);
        InterfaceC20901816k1 interfaceC20901816k14 = this.f;
        if (interfaceC20901816k14 != null && (interfaceC20915016m9L = interfaceC20901816k14.L()) != null) {
            interfaceC20915016m9L.Gb0();
        }
        this.E = "";
        this.G = 0;
        C21041517Fq c21041517Fq = new C21041517Fq(5);
        InterfaceC20896516jA interfaceC20896516jA = this.c;
        if (interfaceC20896516jA != null && (nextLiveDataCm0 = interfaceC20896516jA.cm0()) != null) {
            nextLiveDataCm0.setValue(c21041517Fq);
        }
        InterfaceC20888916hw interfaceC20888916hw2 = this.d;
        if (interfaceC20888916hw2 != null) {
            interfaceC20888916hw2.Lo(c21041517Fq);
        }
        InterfaceC20901816k1 interfaceC20901816k15 = this.f;
        if (interfaceC20901816k15 != null && (c20924616nhA2 = interfaceC20901816k15.A()) != null) {
            int iOrdinal = BattleType.NORMAL_PK.ordinal();
            c20924616nhA2.f4321m = System.currentTimeMillis();
            c20924616nhA2.n = iOrdinal;
        }
        if (isAnchor() && (interfaceC20901816k1 = this.f) != null && (c20924616nhA = interfaceC20901816k1.A()) != null) {
            C20924616nh.LJIJI(c20924616nhA, "live_pk_score_bar_load", null, null, 6);
        }
        boolean z2 = this instanceof PkDoubleAnchorDataContext;
        if (z2) {
            PkDoubleAnchorDataContext pkDoubleAnchorDataContext2 = (PkDoubleAnchorDataContext) this;
            if (pkDoubleAnchorDataContext2 != null) {
                pkDoubleAnchorDataContext2.jl1();
            }
            if (z2 && (pkDoubleAnchorDataContext = (PkDoubleAnchorDataContext) this) != null && (c20892516iWJl1 = pkDoubleAnchorDataContext.jl1()) != null) {
                iBattleAttachedInfo = c20892516iWJl1.LJ;
            }
        }
        C20910016lL c20910016lL = this.u;
        PkBaseDataContext pkBaseDataContext3 = this.l;
        c20910016lL.LJJ(pkBaseDataContext3, this, pkBaseDataContext3.f6073X, this.r);
        if (this.r) {
            C20903316kG c20903316kGLLLIIII = LLLIIII();
            if (c20903316kGLLLIIII != null && (iPKLinkBizDataServiceLJIIIZ2 = c20903316kGLLLIIII.LJIIIZ()) != null && !iPKLinkBizDataServiceLJIIIZ2.jb0()) {
                this.u.LJIJI("pk", iBattleAttachedInfo, this.l.f6071J);
            }
            C20910016lL c20910016lL2 = this.u;
            InterfaceC20912116lg interfaceC20912116lgLJIILIIL = c20910016lL2.LJIILIIL();
            if (!c20910016lL2.LIZIZ) {
                C20903816kL c20903816kL = c20910016lL2.LJ;
                if (c20903816kL != null && c20903816kL.LJIIIIZZ() == 0) {
                    jLJFF = c20910016lL2.LJ.LJFF();
                } else {
                    jLJFF = 0;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (interfaceC20912116lgLJIILIIL != null && interfaceC20912116lgLJIILIIL.pB0() == PkBaseDataContext.PKModType.Vote) {
                    linkedHashMap.put("invite_mode", "vote");
                    if (interfaceC20912116lgLJIILIIL.getVoteSetting() != null) {
                        IVoteSetting voteSetting = interfaceC20912116lgLJIILIIL.getVoteSetting();
                        if (voteSetting == null || (voteDes = voteSetting.getVoteDes()) == null) {
                            voteDes = "";
                        }
                        linkedHashMap.put("theme", voteDes);
                    }
                }
                linkedHashMap.put("anchor_connect_status", "2");
                InterfaceC20897816jN interfaceC20897816jN = c20910016lL2.LIZJ;
                if (interfaceC20897816jN != null && (pkService = interfaceC20897816jN.getPkService()) != null && pkService.getInviteMode().length() > 0) {
                    inviteMode = pkService.getInviteMode();
                } else {
                    inviteMode = "routine_pk";
                }
                linkedHashMap.put("invite_mode", inviteMode);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                C20924216nd c20924216nd = new C20924216nd(c1611370rvQYP0);
                c20924216nd.LIZ("live_function");
                c20924216nd.LIZIZ("live_detail");
                ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
                new C20935816pV(c210257179oQR).LIZLLL(jLJFF);
                ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
                C20903816kL c20903816kLLJIIIIZZ = c20910016lL2.LJIIIIZZ();
                if (c20903816kLLJIIIIZZ != null) {
                    c20903816kLLJIIIIZZ.LJIIL(c20936016pX);
                }
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("pk_transform", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
            this.r = false;
        }
        C20903316kG c20903316kGLLLIIII2 = LLLIIII();
        if (c20903316kGLLLIIII2 != null && (iPKLinkBizDataServiceLJIIIZ = c20903316kGLLLIIII2.LJIIIZ()) != null && this.A == 0) {
            if (iPKLinkBizDataServiceLJIIIZ.getLinkStartTime() > 0) {
                this.A = iPKLinkBizDataServiceLJIIIZ.getLinkStartTime();
            } else {
                this.A = System.currentTimeMillis();
            }
        }
        InterfaceC20901816k1 interfaceC20901816k16 = this.f;
        if (interfaceC20901816k16 == null || (c20900016jjS0 = interfaceC20901816k16.s0()) == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c20900016jjS0.LIZJ();
        }
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        this.C = strLIZJ;
        InterfaceC20901816k1 interfaceC20901816k17 = this.f;
        if (interfaceC20901816k17 != null && (c20926216nxLLLIILIL2 = interfaceC20901816k17.LLLIILIL()) != null) {
            c20926216nxLLLIILIL2.LIZLLL = "";
        }
        InterfaceC20901816k1 interfaceC20901816k18 = this.f;
        if (interfaceC20901816k18 != null && (c20926216nxLLLIILIL = interfaceC20901816k18.LLLIILIL()) != null) {
            c20926216nxLLLIILIL.LJ = "";
        }
        this.N.setValue(new C959950ayk(0, 0, 0, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.16eo, X.16q7] */
    public PkDoubleDataContext(String str, boolean z, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20888916hw interfaceC20888916hw, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC1628390sMs interfaceC1628390sMs, InterfaceC20897816jN interfaceC20897816jN, InterfaceC20901616jz context, InterfaceC20912416lj bizHandler, PkBaseDataContext pkBaseDataContext) {
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        int i;
        int i2;
        C17G4 roomContext;
        Integer num;
        IBaseUser owner;
        InterfaceC20941316qO interfaceC20941316qOI0;
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC20941316qO interfaceC20941316qOI02;
        Disposable disposableLJ;
        C20880916ge c20880916geLLLLZLL;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Disposable disposableSubscribe3;
        IPKLinkBizDataService iPKLinkBizDataServiceM2;
        C20881816gn c20881816gnBf;
        C20881816gn c20881816gnBf2;
        PkBaseDataContext pkBaseDataContext2 = pkBaseDataContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizHandler, "bizHandler");
        this.b = str;
        this.c = interfaceC20896516jA;
        this.d = interfaceC20888916hw;
        this.e = interfaceC1487320ohL;
        this.f = interfaceC20901816k1;
        this.g = interfaceC1641590siA;
        this.h = interfaceC1628390sMs;
        this.i = context;
        this.j = bizHandler;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        if (pkBaseDataContext2 == null) {
            pkBaseDataContext2 = new PkBaseDataContext(new AObjectS46S0000000_43(340), z, interfaceC20896516jA, interfaceC20888916hw, interfaceC1487320ohL, interfaceC20901816k1, interfaceC1641590siA, interfaceC20897816jN, context);
            DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(pkBaseDataContext2, 192)).getSecond(), compositeDisposable);
            if (interfaceC20901816k1 != null) {
                interfaceC20901816k1.LLLLIIIILLL("PkBaseDataContext", pkBaseDataContext2);
            }
        }
        DisposableKt.bind(pkBaseDataContext2.il1(this, PKBizType.ClassicDouble), compositeDisposable);
        this.l = pkBaseDataContext2;
        String idString = null;
        if (interfaceC20901816k1 != null) {
            iPKLinkBizDataServiceM = interfaceC20901816k1.m();
        } else {
            iPKLinkBizDataServiceM = null;
        }
        if (iPKLinkBizDataServiceM != null && (c20881816gnBf2 = iPKLinkBizDataServiceM.Bf()) != null) {
            i = c20881816gnBf2.LIZ;
        } else {
            i = 0;
        }
        this.f6083m = i;
        if (interfaceC20901816k1 != null && (iPKLinkBizDataServiceM2 = interfaceC20901816k1.m()) != null && (c20881816gnBf = iPKLinkBizDataServiceM2.Bf()) != null) {
            i2 = c20881816gnBf.LIZIZ;
        } else {
            i2 = 0;
        }
        this.n = i2;
        this.p = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData = pkBaseDataContext2.B;
        this.q = mutableLiveData;
        this.r = true;
        this.s = true;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.f6084t = roomContext;
        this.u = new C20910016lL(interfaceC20901816k1, z, getRoom(), interfaceC20897816jN);
        this.w = new ArrayList();
        this.C = "";
        if (C21000716zy.LIZ.LJIIJJI()) {
            num = null;
        } else {
            num = 0;
        }
        this.D = num;
        this.E = "";
        this.F = "0";
        this.H = pkBaseDataContext2.z;
        this.I = pkBaseDataContext2.A;
        this.f6079J = new MutableLiveData<>();
        pkBaseDataContext2.D.getClass();
        this.K = new MutableLiveData<>();
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.N = new MutableLiveData<>();
        this.f6080O = new MutableLiveData<>();
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.P = publishSubjectCreate;
        new MutableLiveData();
        this.Q = new MutableLiveData<>();
        pkBaseDataContext2.E.getClass();
        C20965816uL c20965816uL = new C20965816uL(pkBaseDataContext2.f6076t, pkBaseDataContext2.S, interfaceC1487320ohL, interfaceC20901816k1, interfaceC1641590siA, interfaceC1628390sMs);
        this.R = c20965816uL;
        this.S = "0";
        this.T = C20864816e3.LIZ();
        PkBaseDataContext pkBaseDataContext3 = pkBaseDataContext2;
        this.V = new C20965916uM(pkBaseDataContext3, this, interfaceC1487320ohL, interfaceC20901816k1, interfaceC1641590siA);
        new MutableLiveData();
        new MutableLiveData();
        this.W = new MutableLiveData<>();
        this.f6081X = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) NitaOptAB.OPEN_ALL);
        ?? r6 = new C20868316ec() { // from class: X.16eo
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i3, List<? extends IAnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                MutableLiveData<List<C20972416vP<IAnchorLinkUser>>> mutableLiveData2 = this.a.W;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<? extends IAnchorLinkUser> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C20972416vP(it.next()));
                }
                mutableLiveData2.setValue(arrayList);
            }
        };
        this.f6082Y = r6;
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIIJJI.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe3 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 725))) != null) {
                DisposableKt.bind(disposableSubscribe3, compositeDisposable);
            }
            C2482709hO c2482709hO2 = C2482709hO.LJFF;
            Lazy lazy2 = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO2, "<this>");
            Observable observableI912 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIJ.getValue(), false, null);
            if (observableI912 != null && (disposableSubscribe2 = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 726))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
            Observable observableI913 = interfaceC1641590siA.i91(C2482809hP.LIZLLL(C2482709hO.LJFF), false, null);
            if (observableI913 != null && (disposableSubscribe = observableI913.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass3(this), 727))) != null) {
                DisposableKt.bind(disposableSubscribe, compositeDisposable);
            }
        }
        ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).Av(this);
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 39)), compositeDisposable);
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = pkBaseDataContext3.n;
        if (anchorLinkUserCenterV2 != 0) {
            anchorLinkUserCenterV2.LJIJ(r6);
        }
        DisposableKt.bind(c20965816uL.Zk1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 404), 729)), compositeDisposable);
        DisposableKt.bind(c20965816uL.al1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 405), 730)), compositeDisposable);
        if (isAnchor()) {
            if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
                idString = c20880916geLLLLZLL.LJ();
            }
        } else {
            IRoom room = getRoom();
            if (room != null && (owner = room.getOwner()) != null) {
                idString = owner.getIdString();
            }
        }
        String str2 = this.b;
        try {
            JSONObject jSONObject = new JSONObject();
            if (idString != null && idString.length() != 0) {
                jSONObject.put(idString, new JSONArray());
            }
            if (str2 != null && str2.length() != 0) {
                jSONObject.put(str2, new JSONArray());
            }
            if (mutableLiveData != null) {
                mutableLiveData.setValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mer.pkd.pkd1", "inlygued", "java/lang/Throwable", ProfileManager.VERSION);
        }
        AObjectS180S0100000_43 newObserver = this.f6081X;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).registerPkGuestLynxDataObserver(newObserver);
        dl1();
        if (C20864816e3.LIZ()) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.f;
            if (interfaceC20901816k12 != null && (interfaceC20941316qOI02 = interfaceC20901816k12.I0()) != null && (disposableLJ = interfaceC20941316qOI02.LJ(new AnonymousClass7(this))) != null) {
                DisposableKt.bind(disposableLJ, this.k);
            }
            InterfaceC20901816k1 interfaceC20901816k13 = this.f;
            al1((interfaceC20901816k13 == null || (interfaceC20941316qOI0 = interfaceC20901816k13.I0()) == null || (onlineUserList = interfaceC20941316qOI0.getOnlineUserList()) == null) ? CollectionsKt__CollectionsKt.emptyList() : onlineUserList);
        }
    }
}
