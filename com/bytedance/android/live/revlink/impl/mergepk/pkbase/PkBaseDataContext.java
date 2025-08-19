package com.bytedance.android.live.revlink.impl.mergepk.pkbase;

import X.AbstractC20915216mB;
import X.AbstractC20930516oe;
import X.C0AHR;
import X.C1627510sLS;
import X.C17G4;
import X.C1828840xaB;
import X.C20864816e3;
import X.C20875216fj;
import X.C20875916fq;
import X.C20880916ge;
import X.C20892816iZ;
import X.C20893016ib;
import X.C20895816j3;
import X.C20896316j8;
import X.C20900316jm;
import X.C20911516la;
import X.C20912516lk;
import X.C20915316mC;
import X.C20915416mD;
import X.C20915516mE;
import X.C20915916mI;
import X.C20916016mJ;
import X.C20917316mW;
import X.C20917516mY;
import X.C20917916mc;
import X.C20918016md;
import X.C20918116me;
import X.C20918316mg;
import X.C20918416mh;
import X.C20918516mi;
import X.C20918816ml;
import X.C20918916mm;
import X.C20919216mp;
import X.C20919416mr;
import X.C20919516ms;
import X.C20920316n0;
import X.C20920416n1;
import X.C20930716og;
import X.C20958016t5;
import X.C20959116tG;
import X.C20965616uJ;
import X.C21223317um;
import X.C21248617yr;
import X.C2482709hO;
import X.C2482809hP;
import X.C267190ASk;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC1702406ep;
import X.InterfaceC20888916hw;
import X.InterfaceC20889516i2;
import X.InterfaceC20896116j6;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912116lg;
import X.InterfaceC20916816mR;
import X.InterfaceC20916916mS;
import X.InterfaceC20941316qO;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS345S0200000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleEffectContainerMessage;
import com.bytedance.android.livesdk.link.model.IBattleFinishResponse;
import com.bytedance.android.livesdk.link.model.IBattleFinishResultInfo;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.ILinkStatsMeta;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.IBattleEffectContainerMessageBridget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkBaseDataContext extends C1627510sLS implements InterfaceC20912116lg, InterfaceC20916916mS, InterfaceC20889516i2 {
    public static final /* synthetic */ int V1 = 0;
    public final MutableLiveData<List<IMvpListInfo.IMvpExtra>> A;
    public final MutableLiveData<String> B;
    public final C20920416n1 C;
    public long C1;
    public final C20920316n0 D;
    public final C20895816j3 E;
    public final C20959116tG F;
    public final MutableLiveData<String> G;
    public String H;
    public final C20919416mr H0;
    public long H1;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f6071J;
    public final MutableLiveData<Boolean> K;
    public final MutableLiveData<String> L;
    public long L0;
    public final MutableLiveData<String> L1;
    public Map<String, Long> M;
    public final MutableLiveData<Long> N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Integer> f6072O;
    public final MutableLiveData<Boolean> P;
    public final PublishSubject<Boolean> P0;
    public final MutableLiveData<IAudioPunishInfo> P1;
    public final AObjectS180S0100000_43 Q;
    public final AObjectS180S0100000_43 R;
    public final MutableLiveData<IBattleStatsMeta> S;
    public long T;
    public final MutableLiveData<Long> T1;
    public long U;
    public long V;
    public final CompositeDisposable V0;
    public AbstractC20915216mB W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f6073X;

    /* renamed from: Y, reason: collision with root package name */
    public AbstractC20915216mB f6074Y;
    public InterfaceC20910516lQ Z;
    public final Function0<Integer> b;
    public int b1;
    public final boolean c;
    public final InterfaceC20896516jA d;
    public final InterfaceC20888916hw e;
    public final InterfaceC1487320ohL f;
    public final InterfaceC20901816k1 g;
    public int g1;
    public final InterfaceC1641590siA h;
    public final InterfaceC20897816jN i;
    public final InterfaceC20901616jz j;
    public final Map<PKBizType, List<InterfaceC20916816mR>> k;
    public final PkAnchorLauncher l;

    /* renamed from: m, reason: collision with root package name */
    public final C20916016mJ f6075m;
    public final AnchorLinkUserCenterV2 n;
    public final List<String> o;
    public final PkStateMachineController p;
    public long p1;
    public boolean q;
    public final MutableLiveData r;
    public final MutableLiveData<List<C20896316j8>> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Map<String, PkBaseResult>> f6076t;
    public final MutableLiveData<String> u;
    public String u1;
    public final MutableLiveData<Boolean> v;
    public C20912516lk v1;
    public final MutableLiveData<PlayMode> w;
    public final MutableLiveData<AbstractC20930516oe> x;
    public C20917316mW x1;
    public final MutableLiveData y;
    public boolean y1;
    public final MutableLiveData<List<IMvpListInfo.IMvpExtra>> z;

    @Override // X.InterfaceC20916916mS
    public final void g50(IAnchorLinkUserList.IBizExtra bizExtra) {
        Intrinsics.checkNotNullParameter(bizExtra, "bizExtra");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Deprecated(message = "逐步弃用，用BattlePlayMode判断玩法")
    public static final class PKModType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PKModType[] $VALUES;
        public static final PKModType BreakThrough;
        public static final PKModType Custom;
        public static final PKModType Default;
        public static final PKModType RobC;
        public static final PKModType SeasonRank;
        public static final PKModType Survival;
        public static final PKModType Vote;
        public int type;

        public static EnumEntries<PKModType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static PKModType[] values() {
            return (PKModType[]) $VALUES.clone();
        }

        static {
            PKModType pKModType = new PKModType("Default", 0, 0);
            Default = pKModType;
            PKModType pKModType2 = new PKModType("Vote", 1, 1);
            Vote = pKModType2;
            PKModType pKModType3 = new PKModType("BreakThrough", 2, 2);
            BreakThrough = pKModType3;
            PKModType pKModType4 = new PKModType("Survival", 3, 3);
            Survival = pKModType4;
            PKModType pKModType5 = new PKModType("Custom", 4, 4);
            Custom = pKModType5;
            PKModType pKModType6 = new PKModType("SeasonRank", 5, 5);
            SeasonRank = pKModType6;
            PKModType pKModType7 = new PKModType("RobC", 6, 6);
            RobC = pKModType7;
            PKModType[] pKModTypeArr = {pKModType, pKModType2, pKModType3, pKModType4, pKModType5, pKModType6, pKModType7};
            $VALUES = pKModTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pKModTypeArr);
        }

        public final void setType(int i) {
            this.type = i;
        }

        public static PKModType valueOf(String str) {
            return (PKModType) Enum.valueOf(PKModType.class, str);
        }

        public PKModType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    @Override // X.InterfaceC20912116lg
    public final int Aa0() {
        return this.g1;
    }

    @Override // X.InterfaceC20912116lg
    public final MutableLiveData<Long> BJ() {
        return this.T1;
    }

    @Override // X.InterfaceC20912116lg
    public final AbstractC20915216mB Jb0() {
        return this.f6074Y;
    }

    @Override // X.InterfaceC20912116lg
    public final MutableLiveData<IAudioPunishInfo> Oa1() {
        return this.P1;
    }

    @Override // X.InterfaceC20912116lg
    public final LiveData Tf() {
        return this.L;
    }

    @Override // X.InterfaceC20912116lg
    public final long Tn() {
        return this.T;
    }

    @Override // X.InterfaceC20912116lg
    public final MutableLiveData<Boolean> V00() {
        return this.v;
    }

    @Override // X.InterfaceC20912116lg
    public final MutableLiveData cP0() {
        return this.f6076t;
    }

    @Override // X.InterfaceC20912116lg
    public final C20959116tG dc1() {
        return this.F;
    }

    @Override // X.InterfaceC20912116lg
    public final LiveData getBattleEffectInfo() {
        return this.L1;
    }

    @Override // X.InterfaceC20912116lg
    public final LiveData getBattleStatsMeta() {
        return this.S;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.j;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.j;
    }

    @Override // X.InterfaceC20912116lg
    public final MutableLiveData getTeamMode() {
        return this.w;
    }

    @Override // X.InterfaceC20912116lg
    public final Map<String, Long> j0() {
        return this.M;
    }

    @Override // X.InterfaceC20912116lg
    public final AbstractC20915216mB kT0() {
        return this.W;
    }

    @Override // X.InterfaceC20912116lg
    public final LiveData<AbstractC20930516oe> n61() {
        return this.y;
    }

    @Override // X.InterfaceC20912116lg
    public final int oJ() {
        return this.b1;
    }

    @Override // X.InterfaceC20912116lg
    public final boolean oz0() {
        return this.f6073X;
    }

    @Override // X.InterfaceC20912116lg
    public final List<String> q30() {
        return this.o;
    }

    @Override // X.InterfaceC20912116lg
    public final MutableLiveData ry0() {
        return this.s;
    }

    @Override // X.InterfaceC20912116lg
    public final long u91() {
        return this.V;
    }

    @Override // X.InterfaceC20912116lg
    public final LiveData v20() {
        return this.u;
    }

    @Override // X.InterfaceC20912116lg
    public final long x61() {
        return this.U;
    }

    @Override // X.InterfaceC20912116lg
    public final PkAnchorLauncher zk1() {
        return this.l;
    }

    @Override // X.InterfaceC20912116lg
    public final boolean FM() {
        return this.f6074Y instanceof C20917516mY;
    }

    @Override // X.InterfaceC20912116lg
    public final MutableLiveData Ia0() {
        return this.p.LJIIIIZZ.e;
    }

    @Override // X.InterfaceC20912116lg
    public final long LJJJJLL() {
        return Zk1();
    }

    @Override // X.InterfaceC20912116lg
    public final boolean LJJLI() {
        return this.f6074Y instanceof C20915316mC;
    }

    @Override // X.InterfaceC20912116lg
    public final boolean LLLF() {
        return this.f6074Y instanceof C20918416mh;
    }

    @Override // X.InterfaceC20912116lg
    public final boolean ZS() {
        return this.f6074Y instanceof C20918116me;
    }

    public final InterfaceC20910516lQ bl1() {
        return el1().LIZ;
    }

    public final AbstractC20930516oe cl1() {
        return this.p.LJ();
    }

    public final C20912516lk el1() {
        return cl1().LIZ;
    }

    public final IBattleAttachedInfo fl1() {
        return el1().LJIILJJIL;
    }

    @Override // X.InterfaceC20912116lg
    public final Map<String, IBattleUserInfo> getUserInfoMap() {
        return el1().LIZIZ;
    }

    @Override // X.InterfaceC20912116lg
    public final boolean hm() {
        return this.f6074Y instanceof C20918516mi;
    }

    @Override // X.InterfaceC20912116lg
    public final boolean qi() {
        return this.f6074Y instanceof C20918816ml;
    }

    @Override // X.InterfaceC20912116lg
    public final boolean xf1() {
        return this.f6074Y instanceof C20918316mg;
    }

    @Override // X.InterfaceC20912116lg
    public final LiveData<C20965616uJ> y6() {
        return this.E.j;
    }

    @Override // X.InterfaceC20912116lg
    public final C20917316mW DA0() {
        C20917316mW c20917316mW = this.x1;
        if (c20917316mW == null) {
            return new C20917316mW(0);
        }
        return c20917316mW;
    }

    @Override // X.InterfaceC20912116lg
    public final IBreakthroughConfig MU() {
        C20915316mC c20915316mC;
        AbstractC20915216mB abstractC20915216mB = this.f6074Y;
        if (!(abstractC20915216mB instanceof C20915316mC) || (c20915316mC = (C20915316mC) abstractC20915216mB) == null) {
            return null;
        }
        return c20915316mC.LIZIZ;
    }

    @Override // X.InterfaceC20912116lg
    public final IBattleTitleConfig NU0() {
        InterfaceC20910516lQ interfaceC20910516lQBl1 = bl1();
        if (interfaceC20910516lQBl1 != null) {
            return interfaceC20910516lQBl1.getTitleConfig();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20912116lg
    public final AbstractC20930516oe Ov0() {
        AbstractC20930516oe abstractC20930516oe = (AbstractC20930516oe) this.y.getValue();
        if (abstractC20930516oe == null) {
            return C20930716og.LIZLLL;
        }
        return abstractC20930516oe;
    }

    @Override // X.InterfaceC20912116lg
    public final IBreakthroughInfo XW0() {
        return (IBreakthroughInfo) this.F.j.getValue();
    }

    @Override // X.InterfaceC20912116lg
    public final IBattleShellConfig Xj() {
        C20918116me c20918116me;
        AbstractC20915216mB abstractC20915216mB = this.f6074Y;
        if (!(abstractC20915216mB instanceof C20918116me) || (c20918116me = (C20918116me) abstractC20915216mB) == null) {
            return null;
        }
        return c20918116me.LIZIZ;
    }

    @Override // X.InterfaceC20912116lg
    public final IBattleConfigSetting Xr0() {
        InterfaceC20910516lQ interfaceC20910516lQBl1 = bl1();
        if (interfaceC20910516lQBl1 != null) {
            return interfaceC20910516lQBl1.getBattleConfigSetting();
        }
        return null;
    }

    public final long Zk1() {
        InterfaceC20910516lQ interfaceC20910516lQBl1 = bl1();
        if (interfaceC20910516lQBl1 != null) {
            return interfaceC20910516lQBl1.getBattleId();
        }
        return 0L;
    }

    @Override // X.InterfaceC20912116lg
    public final Map<String, PkBaseResult> dE() {
        return (Map) this.D.h.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PlayMode dl1() {
        return (PlayMode) this.C.e.getValue();
    }

    @Override // X.InterfaceC20912116lg
    public final IVoteSetting getVoteSetting() {
        C20918416mh c20918416mh;
        AbstractC20915216mB abstractC20915216mB = this.f6074Y;
        if (!(abstractC20915216mB instanceof C20918416mh) || (c20918416mh = (C20918416mh) abstractC20915216mB) == null) {
            return null;
        }
        return c20918416mh.LIZIZ;
    }

    @Override // X.InterfaceC20912116lg
    public final Map<String, String> kj0() {
        Map<String, String> map = el1().LJIIL;
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    @Override // X.InterfaceC20912116lg
    public final long lM() {
        IBreakthroughInfo iBreakthroughInfoXW0 = XW0();
        if (iBreakthroughInfoXW0 != null) {
            return iBreakthroughInfoXW0.getStage();
        }
        return 0L;
    }

    @Override // X.InterfaceC20912116lg
    public final IBattleTitleConfig qv0() {
        InterfaceC20910516lQ interfaceC20910516lQBl1 = bl1();
        if (interfaceC20910516lQBl1 != null) {
            return interfaceC20910516lQBl1.getPunishConfig();
        }
        return null;
    }

    @Override // X.InterfaceC20912116lg
    public final int tz0() {
        int i = this.I;
        this.I = BizType.None.ordinal();
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20912116lg
    public final boolean Gh0() {
        AbstractC20930516oe abstractC20930516oe = (AbstractC20930516oe) this.y.getValue();
        if (abstractC20930516oe != null) {
            return abstractC20930516oe.LIZ();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20912116lg
    public final boolean OQ0() {
        AbstractC20930516oe abstractC20930516oe = (AbstractC20930516oe) this.y.getValue();
        if (abstractC20930516oe != null && abstractC20930516oe.LIZ() && C20911516la.LIZ(el1()) == PKBizType.ClassicDouble) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20912116lg
    public final InterfaceC20910516lQ getBattleSettings() {
        if (cl1().LIZIZ()) {
            return this.Z;
        }
        return bl1();
    }

    @Override // X.InterfaceC20912116lg
    public final Map<String, String> getCommonLogParams() {
        C20919416mr c20919416mr = this.H0;
        c20919416mr.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PkBaseDataContext pkBaseDataContext = c20919416mr.LIZ;
        if (pkBaseDataContext.f6073X) {
            String str = pkBaseDataContext.H;
            if (str.length() > 0) {
                linkedHashMap.put("oncemore_source", str);
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC20912116lg
    public final String getFlexActivityId() {
        C20915416mD c20915416mD;
        String str;
        AbstractC20915216mB abstractC20915216mB = this.f6074Y;
        if (!(abstractC20915216mB instanceof C20915416mD) || (c20915416mD = (C20915416mD) abstractC20915216mB) == null || (str = c20915416mD.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    public final IRoom getRoom() {
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.f;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        return (IRoom) iRoomBaseSF0;
    }

    @Override // X.InterfaceC20912116lg
    public final int ql0() {
        C20917516mY c20917516mY;
        IBattleSelfSettingRate iBattleSelfSettingRate;
        AbstractC20915216mB abstractC20915216mB = this.f6074Y;
        if ((abstractC20915216mB instanceof C20917516mY) && (c20917516mY = (C20917516mY) abstractC20915216mB) != null && (iBattleSelfSettingRate = c20917516mY.LIZJ) != null) {
            return (int) iBattleSelfSettingRate.getPkValueType();
        }
        return 0;
    }

    @Override // X.InterfaceC20912116lg
    public final String TD() {
        PlayMode value = this.w.getValue();
        if (value != null) {
            int i = C1828840xaB.LIZ[value.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return "team_pk";
                }
                return "";
            }
            return "individual_pk";
        }
        return "";
    }

    @Override // X.InterfaceC20912116lg
    public final C20919516ms getTitleConfig() {
        IBattleTitleConfig titleConfig;
        C20919516ms c20919516ms = new C20919516ms();
        InterfaceC20910516lQ interfaceC20910516lQBl1 = bl1();
        IBattleTitleConfig punishConfig = null;
        if (interfaceC20910516lQBl1 != null) {
            titleConfig = interfaceC20910516lQBl1.getTitleConfig();
        } else {
            titleConfig = null;
        }
        c20919516ms.LIZ = titleConfig;
        InterfaceC20910516lQ interfaceC20910516lQBl12 = bl1();
        if (interfaceC20910516lQBl12 != null) {
            punishConfig = interfaceC20910516lQBl12.getPunishConfig();
        }
        c20919516ms.LIZIZ = punishConfig;
        return c20919516ms;
    }

    @Override // X.InterfaceC20912116lg
    public final String i80() {
        C20918116me c20918116me;
        IBattleShellConfig iBattleShellConfig;
        String name;
        AbstractC20915216mB abstractC20915216mB = this.f6074Y;
        if ((abstractC20915216mB instanceof C20918116me) && (c20918116me = (C20918116me) abstractC20915216mB) != null && (iBattleShellConfig = c20918116me.LIZIZ) != null && (name = iBattleShellConfig.getName()) != null && name.length() > 0) {
            return name;
        }
        if (this.f6074Y instanceof C20918416mh) {
            return "投票";
        }
        return "PK";
    }

    public final void jl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetBattle, currentPkState=");
        sb.append(this.v1);
        C21223317um.LIZJ(4, "ttlive_PkBaseDataContext", StringBuilderCache.release(sb), null);
        this.G.setValue("");
        if (!this.c) {
            ((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).clearBattlePropCardMessageQueue();
        }
    }

    public final void onResume() {
        this.y1 = false;
        if (cl1().LIZ() && this.C1 > 0) {
            this.H1 += System.currentTimeMillis() - this.C1;
        }
    }

    @Override // X.InterfaceC20912116lg
    public final PKModType pB0() {
        IBattleConfigSetting battleConfigSetting;
        Integer numValueOf;
        InterfaceC20910516lQ interfaceC20910516lQBl1 = bl1();
        if (interfaceC20910516lQBl1 != null && (battleConfigSetting = interfaceC20910516lQBl1.getBattleConfigSetting()) != null && (numValueOf = Integer.valueOf(battleConfigSetting.getModType())) != null) {
            if (numValueOf.intValue() == 1) {
                return PKModType.Vote;
            }
            if (numValueOf.intValue() == 2) {
                return PKModType.BreakThrough;
            }
            if (numValueOf.intValue() == 5) {
                return PKModType.SeasonRank;
            }
        }
        return PKModType.Default;
    }

    public final void gl1() {
        C20875216fj c20875216fjF0;
        String strLIZIZ;
        if (this.c) {
            return;
        }
        long jCurrentTimeMillis = 0;
        if (this.y1 && this.C1 > 0) {
            this.H1 += System.currentTimeMillis() - this.C1;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.g;
        if (interfaceC20901816k1 != null && (c20875216fjF0 = interfaceC20901816k1.F0()) != null) {
            AbstractC20915216mB abstractC20915216mB = this.f6074Y;
            if (abstractC20915216mB != null) {
                strLIZIZ = abstractC20915216mB.LIZIZ();
            } else {
                strLIZIZ = "routine";
            }
            if (this.p1 != 0 && System.currentTimeMillis() >= this.p1) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.p1;
                long j = this.H1;
                if (jCurrentTimeMillis > j) {
                    jCurrentTimeMillis -= j;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get watch duration error pkStartTimeMs:");
                sb.append(this.p1);
                C21223317um.LIZJ(4, "PkBaseDataContext", StringBuilderCache.release(sb), null);
            }
            c20875216fjF0.LIZIZ(this.b.invoke().intValue(), strLIZIZ, jCurrentTimeMillis, this.u1, this.L0);
        }
    }

    public final void kl1() {
        this.f6073X = false;
        this.H = "";
        this.T = System.currentTimeMillis();
        this.W = null;
        this.f6074Y = null;
        this.Z = null;
        this.L0 = 0L;
        this.b1 = 0;
        this.g1 = 0;
        this.p1 = 0L;
        this.u1 = "";
        this.C1 = 0L;
        this.H1 = 0L;
        AbstractC20930516oe abstractC20930516oeCl1 = cl1();
        abstractC20930516oeCl1.getClass();
        if ((abstractC20930516oeCl1 instanceof C20958016t5) && !this.c) {
            gl1();
        }
        jl1();
        if (!C20864816e3.LIZ()) {
            this.p.LJIILL.LIZ(C20918916mm.LIZJ);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$3, reason: invalid class name */
    /* loaded from: classes51.dex */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, PkBaseDataContext.class, "onBaseMessage", "onBaseMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            PkBaseDataContext pkBaseDataContext = (PkBaseDataContext) this.receiver;
            pkBaseDataContext.getClass();
            if (interfaceC1638720sdX != null && (interfaceC1638720sdX instanceof IBattleEffectContainerMessageBridget)) {
                IBattleEffectContainerMessage iBattleEffectContainerMessage = (IBattleEffectContainerMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattleEffectContainerMessage.class);
                if (pkBaseDataContext.Zk1() == iBattleEffectContainerMessage.getBattleId()) {
                    pkBaseDataContext.G.setValue(iBattleEffectContainerMessage.getBattleEffectInfo());
                }
            }
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$4, reason: invalid class name */
    /* loaded from: classes51.dex */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<ILinkMicBattleTeamTaskMessageBridge, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, PkBaseDataContext.class, "onBattleTeamTaskMsg", "onBattleTeamTaskMsg(Lcom/bytedance/android/livesdk/link/model/bridge/ILinkMicBattleTeamTaskMessageBridge;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ILinkMicBattleTeamTaskMessageBridge iLinkMicBattleTeamTaskMessageBridge) {
            invoke2(iLinkMicBattleTeamTaskMessageBridge);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ILinkMicBattleTeamTaskMessageBridge p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            PkBaseDataContext pkBaseDataContext = (PkBaseDataContext) this.receiver;
            pkBaseDataContext.getClass();
            pkBaseDataContext.L.setValue(((ILinkMicBattleTeamTaskMessage) p0.castTo(ILinkMicBattleTeamTaskMessage.class)).getTeamTaskJson());
        }
    }

    @Override // X.InterfaceC20912116lg
    public final boolean OJ0(String linkmicId) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        return ((ArrayList) this.o).contains(linkmicId);
    }

    @Override // X.InterfaceC20912116lg
    public final boolean Np0(boolean z) {
        String fromAnchorID;
        C20880916ge c20880916geLLLLZLL;
        IBattleConfigSetting battleConfigSetting;
        if (z) {
            if (this.f6074Y instanceof C20918016md) {
                InterfaceC20910516lQ interfaceC20910516lQBl1 = bl1();
                String strLJ = null;
                if (interfaceC20910516lQBl1 != null && (battleConfigSetting = interfaceC20910516lQBl1.getBattleConfigSetting()) != null) {
                    fromAnchorID = battleConfigSetting.getFromAnchorID();
                } else {
                    fromAnchorID = null;
                }
                InterfaceC20901816k1 interfaceC20901816k1 = this.g;
                if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
                    strLJ = c20880916geLLLLZLL.LJ();
                }
                if (Intrinsics.areEqual(fromAnchorID, strLJ)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return this.f6074Y instanceof C20918016md;
    }

    public final List<InterfaceC20916816mR> al1(PKBizType pKBizType) {
        if (C20864816e3.LIZ()) {
            List<InterfaceC20916816mR> list = (List) ((LinkedHashMap) this.k).get(pKBizType);
            if (list == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return list;
        }
        Map<PKBizType, List<InterfaceC20916816mR>> map = this.k;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    @Override // X.InterfaceC20916916mS
    public final void c51(IBattleStatsMeta battleStatsMeta) {
        Intrinsics.checkNotNullParameter(battleStatsMeta, "battleStatsMeta");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBattleStatsMeta ");
        sb.append(battleStatsMeta);
        C21223317um.LIZJ(4, "testRank", StringBuilderCache.release(sb), null);
        this.S.setValue(battleStatsMeta);
        String battleEffectInfo = battleStatsMeta.getBattleEffectInfo();
        if (battleEffectInfo != null && battleEffectInfo.length() > 0) {
            this.G.setValue(battleStatsMeta.getBattleEffectInfo());
        }
        this.L.setValue(battleStatsMeta.getTeamTaskJson());
    }

    @Override // X.InterfaceC20916916mS
    public final void Xw(ILinkMicBattleMessage message) {
        PKBizType pKBizTypeLIZIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        String requestSource = message.getRequestSource();
        if (requestSource == null) {
            requestSource = "";
        }
        this.H = requestSource;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveBattleMsg ");
        IBattleMessageSetting battleSetting = message.getBattleSetting();
        PKBizType pKBizTypeLIZIZ2 = null;
        if (battleSetting != null) {
            pKBizTypeLIZIZ = C20911516la.LIZIZ(battleSetting);
        } else {
            pKBizTypeLIZIZ = null;
        }
        sb.append(pKBizTypeLIZIZ);
        C21223317um.LIZJ(4, "pk_biz_handler", StringBuilderCache.release(sb), null);
        IBattleMessageSetting battleSetting2 = message.getBattleSetting();
        if (battleSetting2 != null) {
            pKBizTypeLIZIZ2 = C20911516la.LIZIZ(battleSetting2);
        }
        Iterator<T> it = al1(pKBizTypeLIZIZ2).iterator();
        while (it.hasNext()) {
            ((InterfaceC20916816mR) it.next()).gS(message);
        }
    }

    @Override // X.InterfaceC20916916mS
    /* renamed from: do */
    public final void mo22do(ILinkMicBattleEndPunishMessage message) {
        PKBizType pKBizTypeLIZIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveBattleEndPunishMsg ");
        IBattleMessageSetting battleSetting = message.getBattleSetting();
        PKBizType pKBizTypeLIZIZ2 = null;
        if (battleSetting != null) {
            pKBizTypeLIZIZ = C20911516la.LIZIZ(battleSetting);
        } else {
            pKBizTypeLIZIZ = null;
        }
        sb.append(pKBizTypeLIZIZ);
        C21223317um.LIZJ(4, "pk_biz_handler", StringBuilderCache.release(sb), null);
        IBattleMessageSetting battleSetting2 = message.getBattleSetting();
        if (battleSetting2 != null) {
            pKBizTypeLIZIZ2 = C20911516la.LIZIZ(battleSetting2);
        }
        Iterator<T> it = al1(pKBizTypeLIZIZ2).iterator();
        while (it.hasNext()) {
            ((InterfaceC20916816mR) it.next()).mp0(message);
        }
    }

    @Override // X.InterfaceC20916916mS
    public final void cZ0(ILinkMicBattleFinishMessage message) {
        PkBaseStateMachine.Source sourceLIZIZ;
        PKBizType pKBizTypeLIZIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC20901816k1 interfaceC20901816k1 = this.g;
        PKBizType pKBizTypeLIZIZ2 = null;
        if (interfaceC20901816k1 != null && interfaceC20901816k1.c1() != null) {
            sourceLIZIZ = C20915516mE.LIZIZ(message.getEndReason());
        } else {
            sourceLIZIZ = null;
        }
        if (!this.c && (sourceLIZIZ == PkBaseStateMachine.Source.ChangeMode || (sourceLIZIZ != null && (sourceLIZIZ == PkBaseStateMachine.Source.MultipleInvite || sourceLIZIZ == PkBaseStateMachine.Source.CutShort || sourceLIZIZ == PkBaseStateMachine.Source.RoomClose || sourceLIZIZ == PkBaseStateMachine.Source.NormalToMultiple || sourceLIZIZ == PkBaseStateMachine.Source.RtcLinkerLeave || sourceLIZIZ == PkBaseStateMachine.Source.LinkerLeave)))) {
            gl1();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveBattleFinishMsg ");
        IBattleMessageSetting battleSetting = message.getBattleSetting();
        if (battleSetting != null) {
            pKBizTypeLIZIZ = C20911516la.LIZIZ(battleSetting);
        } else {
            pKBizTypeLIZIZ = null;
        }
        sb.append(pKBizTypeLIZIZ);
        C21223317um.LIZJ(4, "pk_biz_handler", StringBuilderCache.release(sb), null);
        IBattleMessageSetting battleSetting2 = message.getBattleSetting();
        if (battleSetting2 != null) {
            pKBizTypeLIZIZ2 = C20911516la.LIZIZ(battleSetting2);
        }
        Iterator<T> it = al1(pKBizTypeLIZIZ2).iterator();
        while (it.hasNext()) {
            ((InterfaceC20916816mR) it.next()).Mk0(message);
        }
    }

    public final Disposable il1(InterfaceC20916816mR bizHandler, PKBizType pkBizType) {
        Intrinsics.checkNotNullParameter(bizHandler, "bizHandler");
        Intrinsics.checkNotNullParameter(pkBizType, "pkBizType");
        List<InterfaceC20916816mR> arrayList = (List) ((LinkedHashMap) this.k).get(pkBizType);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.k.put(pkBizType, arrayList);
        }
        arrayList.add(bizHandler);
        return Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(arrayList, bizHandler, 32));
    }

    public final void dS(IAnchorLinkUserList iAnchorLinkUserList, boolean z) {
        ILinkStatsMeta linkStatsMeta;
        IBattleStatsMeta battleStatsMeta;
        IAnchorLinkUserList.IBizExtra bizExtra;
        IBattleDataSetting battleSetting;
        IBattleStatsMeta battleStatsMeta2;
        IBattleStatsMeta battleStatsMeta3;
        String battleEffectInfo;
        String battleEffectInfo2;
        IBattleStatsMeta battleStatsMeta4;
        Long lValueOf;
        IOpenGameInfoBridge openGameInfo;
        String appId;
        List<IAnchorLinkUser> onlineUserList;
        String idString;
        InterfaceC20916916mS interfaceC20916916mS;
        Long lValueOf2;
        InterfaceC20910516lQ interfaceC20910516lQ;
        InterfaceC20910516lQ interfaceC20910516lQ2;
        boolean z2 = true;
        if (!this.c) {
            PkStateMachineController pkStateMachineController = this.p;
            String teamTaskJson = null;
            if (iAnchorLinkUserList != null) {
                battleStatsMeta = iAnchorLinkUserList.getBattleStatsMeta();
                bizExtra = iAnchorLinkUserList.getBizExtra();
            } else {
                battleStatsMeta = null;
                bizExtra = null;
            }
            pkStateMachineController.getClass();
            if (battleStatsMeta != null) {
                battleSetting = battleStatsMeta.getBattleSetting();
            } else {
                battleSetting = null;
            }
            if (battleSetting != null && battleSetting.getBattleId() != 0) {
                Long lValueOf3 = Long.valueOf(battleSetting.getBattleId());
                C20912516lk c20912516lk = pkStateMachineController.LJIILIIL;
                if (c20912516lk != null && (interfaceC20910516lQ2 = c20912516lk.LIZ) != null) {
                    lValueOf = Long.valueOf(interfaceC20910516lQ2.getBattleId());
                } else {
                    lValueOf = null;
                }
                if (Intrinsics.areEqual(lValueOf3, lValueOf)) {
                    C21223317um.LIZJ(4, "ttlive_PkStateMachine", "repeat for same battle_id", null);
                } else {
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("force reset for old: ");
                        C20912516lk c20912516lk2 = pkStateMachineController.LJIILIIL;
                        if (c20912516lk2 != null && (interfaceC20910516lQ = c20912516lk2.LIZ) != null) {
                            lValueOf2 = Long.valueOf(interfaceC20910516lQ.getBattleId());
                        } else {
                            lValueOf2 = null;
                        }
                        sb.append(lValueOf2);
                        sb.append("   new: ");
                        sb.append(Long.valueOf(battleSetting.getBattleId()));
                        C21223317um.LIZJ(4, "ttlive_PkStateMachine", StringBuilderCache.release(sb), null);
                        pkStateMachineController.LJIILL.LIZ(C20918916mm.LIZJ);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("battle meta update bizExtra = ");
                    sb2.append(bizExtra);
                    C21223317um.LIZJ(4, "ttlive_PkStateMachine", StringBuilderCache.release(sb2), null);
                    if (bizExtra != null && (interfaceC20916916mS = pkStateMachineController.LJIIIZ) != null) {
                        interfaceC20916916mS.g50(bizExtra);
                    }
                    if (pkStateMachineController.LIZJ.invoke().intValue() == 7) {
                        InterfaceC20941316qO interfaceC20941316qO = pkStateMachineController.LIZIZ;
                        if (interfaceC20941316qO != null) {
                            onlineUserList = interfaceC20941316qO.getOnlineUserList();
                        } else {
                            onlineUserList = null;
                        }
                        HashMap map = new HashMap();
                        if (onlineUserList != null) {
                            for (IAnchorLinkUser iAnchorLinkUser : onlineUserList) {
                                IBattleUserInfo iBattleUserInfo = (IBattleUserInfo) ((FlexModel) C21248617yr.LIZLLL(IBattleUserInfo.class));
                                iBattleUserInfo.setPkRole(C267190ASk.LIZLLL(iAnchorLinkUser));
                                IBaseUser user = iAnchorLinkUser.getUser();
                                if (user != null && (idString = user.getIdString()) != null) {
                                    map.put(idString, iBattleUserInfo);
                                }
                            }
                        }
                    }
                    C20912516lk c20912516lkLIZ = C20915916mI.LIZ(battleStatsMeta);
                    if (bizExtra != null && (openGameInfo = bizExtra.getOpenGameInfo()) != null && (appId = openGameInfo.getAppId()) != null && appId.length() != 0) {
                        pkStateMachineController.LJIILL.LIZ(C20919216mp.LIZJ);
                    } else {
                        pkStateMachineController.LJIILL.LIZ(new C20917916mc(c20912516lkLIZ));
                    }
                }
            } else {
                C21223317um.LIZJ(4, "ttlive_PkStateMachine", "force reset for battle setting error", null);
                pkStateMachineController.LJIILL.LIZ(C20918916mm.LIZJ);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("notifyPkContext ");
            if (iAnchorLinkUserList != null) {
                battleStatsMeta2 = iAnchorLinkUserList.getBattleStatsMeta();
            } else {
                battleStatsMeta2 = null;
            }
            sb3.append(battleStatsMeta2);
            C21223317um.LIZJ(4, "testRank", StringBuilderCache.release(sb3), null);
            MutableLiveData<IBattleStatsMeta> mutableLiveData = this.S;
            if (iAnchorLinkUserList != null) {
                battleStatsMeta3 = iAnchorLinkUserList.getBattleStatsMeta();
            } else {
                battleStatsMeta3 = null;
            }
            mutableLiveData.setValue(battleStatsMeta3);
            if (iAnchorLinkUserList != null && (battleStatsMeta4 = iAnchorLinkUserList.getBattleStatsMeta()) != null) {
                teamTaskJson = battleStatsMeta4.getTeamTaskJson();
            }
            this.L.setValue(teamTaskJson);
            IBattleStatsMeta value = this.S.getValue();
            if (value != null && (battleEffectInfo = value.getBattleEffectInfo()) != null && battleEffectInfo.length() > 0) {
                MutableLiveData<String> mutableLiveData2 = this.G;
                IBattleStatsMeta value2 = this.S.getValue();
                if (value2 == null || (battleEffectInfo2 = value2.getBattleEffectInfo()) == null) {
                    battleEffectInfo2 = "";
                }
                mutableLiveData2.setValue(battleEffectInfo2);
            }
        }
        MutableLiveData<Boolean> mutableLiveData3 = this.P;
        if (iAnchorLinkUserList == null || (linkStatsMeta = iAnchorLinkUserList.getLinkStatsMeta()) == null || !linkStatsMeta.getBattleDisplayEntrance()) {
            z2 = false;
        }
        mutableLiveData3.setValue(Boolean.valueOf(z2));
    }

    @Override // X.InterfaceC20916916mS
    public final void qF(PkBaseStateMachine.Source stateSource, IBattleFinishResponse iBattleFinishResponse, Throwable th) {
        IBattleFinishResultInfo finishInfo;
        IBattleMessageSetting battleSetting;
        Intrinsics.checkNotNullParameter(stateSource, "stateSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFinishCallback ");
        sb.append(C20911516la.LIZ(el1()));
        String strRelease = StringBuilderCache.release(sb);
        PKBizType pKBizTypeLIZIZ = null;
        C21223317um.LIZJ(4, "pk_biz_handler", strRelease, null);
        if (iBattleFinishResponse != null && (finishInfo = iBattleFinishResponse.getFinishInfo()) != null && (battleSetting = finishInfo.getBattleSetting()) != null) {
            pKBizTypeLIZIZ = C20911516la.LIZIZ(battleSetting);
        }
        Iterator<T> it = al1(pKBizTypeLIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC20916816mR) it.next()).HN(stateSource, iBattleFinishResponse, th);
        }
    }

    public final void hl1(boolean z, AbstractC20930516oe abstractC20930516oe, AbstractC20930516oe abstractC20930516oe2, boolean z2) {
        C20912516lk c20912516lk;
        C20912516lk c20912516lk2;
        PKBizType pKBizTypeLIZ;
        PkBaseStateMachine.Source source;
        String strLJ;
        InterfaceC20910516lQ interfaceC20910516lQ;
        String strLJ2;
        InterfaceC20910516lQ interfaceC20910516lQ2;
        PKBizType pKBizTypeLIZ2 = null;
        if (abstractC20930516oe != null) {
            c20912516lk = abstractC20930516oe.LIZ;
        } else {
            c20912516lk = null;
        }
        if (abstractC20930516oe2 != null) {
            c20912516lk2 = abstractC20930516oe2.LIZ;
            if (c20912516lk2 != null && (interfaceC20910516lQ2 = c20912516lk2.LIZ) != null) {
                this.Z = interfaceC20910516lQ2;
            }
        } else {
            c20912516lk2 = null;
        }
        if (z && c20912516lk2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip peanl ");
            InterfaceC20910516lQ interfaceC20910516lQ3 = c20912516lk2.LIZ;
            if (interfaceC20910516lQ3 != null) {
                strLJ2 = C20892816iZ.LJ(interfaceC20910516lQ3);
            } else {
                strLJ2 = null;
            }
            sb.append(strLJ2);
            C21223317um.LIZJ(4, "ttlive_PkBaseDataContext", StringBuilderCache.release(sb), null);
        }
        jl1();
        this.x1 = null;
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("post multiPkFinishEvent ");
            if (c20912516lk != null && (interfaceC20910516lQ = c20912516lk.LIZ) != null) {
                strLJ = C20892816iZ.LJ(interfaceC20910516lQ);
            } else {
                strLJ = null;
            }
            sb2.append(strLJ);
            C21223317um.LJ("ttlive_PkBaseDataContext", StringBuilderCache.release(sb2), null);
        }
        Map<String, PkBaseResult> value = this.f6076t.getValue();
        InterfaceC20910516lQ interfaceC20910516lQ4 = this.Z;
        if (interfaceC20910516lQ4 != null && C20892816iZ.LIZJ(interfaceC20910516lQ4) && value != null) {
            value.isEmpty();
        }
        this.W = this.f6074Y;
        if (abstractC20930516oe2 == null || (source = abstractC20930516oe2.LIZIZ) == null || ((this.b.invoke().intValue() == 7 && !C20864816e3.LIZ()) || (source != PkBaseStateMachine.Source.RtcLinkerLeave && source != PkBaseStateMachine.Source.CutShort && source != PkBaseStateMachine.Source.RoomClose && source != PkBaseStateMachine.Source.NormalToMultiple))) {
            this.f6074Y = null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onFinish ");
        if (c20912516lk2 != null) {
            pKBizTypeLIZ = C20911516la.LIZ(c20912516lk2);
        } else {
            pKBizTypeLIZ = null;
        }
        sb3.append(pKBizTypeLIZ);
        C21223317um.LIZJ(4, "pk_biz_handler", StringBuilderCache.release(sb3), null);
        if (c20912516lk2 != null) {
            pKBizTypeLIZ2 = C20911516la.LIZ(c20912516lk2);
        }
        Iterator<T> it = al1(pKBizTypeLIZ2).iterator();
        while (it.hasNext()) {
            ((InterfaceC20916816mR) it.next()).Sj1(abstractC20930516oe, abstractC20930516oe2, z2);
        }
    }

    public PkBaseDataContext(Function0<Integer> scene, boolean z, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20888916hw interfaceC20888916hw, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN, InterfaceC20901616jz context) {
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        C20875916fq c20875916fqJ2;
        InterfaceC1702406ep<AnchorLinkUserCenterV2> interfaceC1702406epAl1;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = scene;
        this.c = z;
        this.d = interfaceC20896516jA;
        this.e = interfaceC20888916hw;
        this.f = interfaceC1487320ohL;
        this.g = interfaceC20901816k1;
        this.h = interfaceC1641590siA;
        this.i = interfaceC20897816jN;
        this.j = context;
        this.k = new LinkedHashMap();
        AnchorLinkUserCenterV2 value = null;
        if (interfaceC20901816k1 != null && (c20875916fqJ2 = interfaceC20901816k1.j2()) != null && (interfaceC1702406epAl1 = c20875916fqJ2.al1()) != null) {
            value = interfaceC1702406epAl1.getValue();
        }
        this.n = value;
        this.o = new ArrayList();
        PkStateMachineController pkStateMachineController = new PkStateMachineController(interfaceC20901816k1, value, scene, z, getRoom(), interfaceC1641590siA);
        this.p = pkStateMachineController;
        MutableLiveData mutableLiveData = pkStateMachineController.LJII;
        this.r = mutableLiveData;
        MutableLiveData<List<C20896316j8>> mutableLiveData2 = new MutableLiveData<>();
        this.s = mutableLiveData2;
        this.f6076t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
        this.w = new MutableLiveData<>();
        MutableLiveData<AbstractC20930516oe> mutableLiveData3 = new MutableLiveData<>();
        this.x = mutableLiveData3;
        this.y = mutableLiveData3;
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.C = new C20920416n1(mutableLiveData);
        this.D = new C20920316n0(new AObjectS521S0100000_43(this, 152), mutableLiveData, scene, interfaceC1487320ohL, interfaceC20901816k1);
        C20895816j3 c20895816j3 = new C20895816j3(mutableLiveData, mutableLiveData2, interfaceC20896516jA, interfaceC20901816k1, interfaceC1641590siA);
        this.E = c20895816j3;
        C20959116tG c20959116tG = new C20959116tG(c20895816j3.j, c20895816j3.k, new AObjectS521S0100000_43(this, 153), mutableLiveData);
        this.F = c20959116tG;
        MutableLiveData<String> mutableLiveData4 = new MutableLiveData<>();
        this.G = mutableLiveData4;
        this.H = "";
        this.I = BizType.None.ordinal();
        this.f6071J = "";
        this.K = new MutableLiveData<>();
        this.L = new MutableLiveData<>();
        this.N = new MutableLiveData<>();
        this.f6072O = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 98);
        this.Q = aObjectS180S0100000_43;
        AObjectS180S0100000_43 aObjectS180S0100000_432 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 99);
        this.R = aObjectS180S0100000_432;
        this.S = new MutableLiveData<>();
        this.H0 = new C20919416mr(this);
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.P0 = publishSubjectCreate;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.V0 = compositeDisposable;
        this.u1 = "";
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 32)), compositeDisposable);
        this.T = System.currentTimeMillis();
        pkStateMachineController.LIZ();
        pkStateMachineController.LJIIIZ = this;
        if (z) {
            PkAnchorLauncher pkAnchorLauncher = new PkAnchorLauncher(scene, mutableLiveData3, this, getRoom(), interfaceC1487320ohL, interfaceC20901816k1, interfaceC1641590siA, interfaceC20897816jN);
            this.l = pkAnchorLauncher;
            pkAnchorLauncher.LJIIJJI();
        } else {
            this.f6075m = new C20916016mJ(interfaceC20901816k1, scene, getRoom(), this);
            Ia0().observeForever(aObjectS180S0100000_432);
        }
        mutableLiveData.observeForever(aObjectS180S0100000_43);
        c20959116tG.e.observeForever(c20959116tG.l);
        AObjectS332S0100000_43 aObjectS332S0100000_43 = new AObjectS332S0100000_43(this, 315);
        C20893016ib c20893016ibLIZ = C20900316jm.LIZ(this);
        if (c20893016ibLIZ != null) {
            aObjectS332S0100000_43.invoke(c20893016ibLIZ);
        }
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIILLIIL.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe2 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass3(this), 581))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
            Observable observableI912 = interfaceC1641590siA.i91(C2482809hP.LIZLLL(C2482709hO.LJFF), false, null);
            if (observableI912 != null && (disposableSubscribe = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass4(this), 582))) != null) {
                DisposableKt.bind(disposableSubscribe, compositeDisposable);
            }
        }
        this.L1 = mutableLiveData4;
        this.P1 = new MutableLiveData<>();
        this.T1 = new MutableLiveData<>();
    }
}
