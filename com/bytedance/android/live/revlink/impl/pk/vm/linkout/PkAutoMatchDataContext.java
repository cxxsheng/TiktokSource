package com.bytedance.android.live.revlink.impl.pk.vm.linkout;

import X.AbstractC20985216xT;
import X.C0AHR;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C17G4;
import X.C20887516hi;
import X.C20903816kL;
import X.C20932316ow;
import X.C20934316pG;
import X.C20936016pX;
import X.C20939916qA;
import X.C20940916qK;
import X.C20948816rb;
import X.C20954716sY;
import X.C20962016tj;
import X.C20965416uH;
import X.C20981316wq;
import X.C20981416wr;
import X.C20982116wy;
import X.C20982316x0;
import X.C20982416x1;
import X.C20985116xS;
import X.C210137174y;
import X.C210148175j;
import X.C21248617yr;
import X.C2482709hO;
import X.C2482809hP;
import X.C658270Pl8;
import X.C951570alE;
import X.InterfaceC1487320ohL;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20867216eR;
import X.InterfaceC20887716hk;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20919816mv;
import X.InterfaceC20920216mz;
import X.InterfaceC20938116ps;
import X.InterfaceC20948216rV;
import X.InterfaceC20961816th;
import X.InterfaceC20983416xB;
import X.InterfaceC20984116xI;
import X.InterfaceC20984416xL;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext;
import com.bytedance.android.livesdk.link.model.BattleNotifyMessageType;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class PkAutoMatchDataContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] S;
    public final MutableLiveData<Long> A;
    public final MutableLiveData B;
    public final MutableLiveData<Long> C;
    public final MutableLiveData D;
    public boolean E;
    public final C951570alE F;
    public final C951570alE G;
    public final C951570alE H;
    public final C951570alE I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6123J;
    public int K;
    public String L;
    public int M;
    public InterfaceC20948216rV N;

    /* renamed from: O, reason: collision with root package name */
    public Disposable f6124O;
    public final InterfaceC20920216mz P;
    public final C20981416wr Q;
    public final C20981316wq R;
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;
    public final InterfaceC1641590siA e;
    public final CompositeDisposable f;
    public final C17G4 g;
    public ILinkerMessage h;
    public boolean i;
    public boolean j;
    public InterfaceC20961816th k;
    public final IRoom l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6125m;
    public Disposable n;
    public int o;
    public final C20982116wy p;
    public boolean q;
    public List<Object> r;
    public final NextLiveData<C210148175j> s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC20984416xL f6126t;
    public InterfaceC20984116xI u;
    public C20954716sY v;
    public Disposable w;
    public String x;
    public final MutableLiveData<AbstractC20985216xT> y;
    public final MutableLiveData z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PKAutoMatchType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PKAutoMatchType[] $VALUES;
        public static final PKAutoMatchType AUTO_MATCH_TYPE_FAST;
        public static final PKAutoMatchType AUTO_MATCH_TYPE_MIDDLE;
        public static final PKAutoMatchType AUTO_MATCH_TYPE_SLOW;
        public int value;

        public static EnumEntries<PKAutoMatchType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static PKAutoMatchType[] values() {
            return (PKAutoMatchType[]) $VALUES.clone();
        }

        static {
            PKAutoMatchType pKAutoMatchType = new PKAutoMatchType("AUTO_MATCH_TYPE_FAST", 0, 1);
            AUTO_MATCH_TYPE_FAST = pKAutoMatchType;
            PKAutoMatchType pKAutoMatchType2 = new PKAutoMatchType("AUTO_MATCH_TYPE_MIDDLE", 1, 2);
            AUTO_MATCH_TYPE_MIDDLE = pKAutoMatchType2;
            PKAutoMatchType pKAutoMatchType3 = new PKAutoMatchType("AUTO_MATCH_TYPE_SLOW", 2, 3);
            AUTO_MATCH_TYPE_SLOW = pKAutoMatchType3;
            PKAutoMatchType[] pKAutoMatchTypeArr = {pKAutoMatchType, pKAutoMatchType2, pKAutoMatchType3};
            $VALUES = pKAutoMatchTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pKAutoMatchTypeArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static PKAutoMatchType valueOf(String str) {
            return (PKAutoMatchType) Enum.valueOf(PKAutoMatchType.class, str);
        }

        public PKAutoMatchType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final C20982316x0 b0() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.b0();
        }
        return null;
    }

    public final InterfaceC1616790s4A<Boolean> dl1() {
        return (InterfaceC1616790s4A) this.G.LIZ(this, S[1]);
    }

    public final InterfaceC20887716hk fl1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.O();
        }
        return null;
    }

    public final IPKLinkBizDataService gl1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    public final InterfaceC1616790s4A<String> hl1() {
        return (InterfaceC1616790s4A) this.F.LIZ(this, S[0]);
    }

    public final InterfaceC20983416xB il1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLZZJLIL();
        }
        return null;
    }

    public final void al1() {
        C210148175j value = this.s.getValue();
        if (value != null) {
            value.LJIIJJI = false;
        }
        this.s.setValue(null);
        this.r = null;
    }

    public final long el1() {
        ILinkAutoMatchModel iLinkAutoMatchModel;
        InterfaceC20984116xI interfaceC20984116xI = this.u;
        if (interfaceC20984116xI instanceof ILinkAutoMatchModel) {
            iLinkAutoMatchModel = (ILinkAutoMatchModel) interfaceC20984116xI;
        } else {
            iLinkAutoMatchModel = null;
        }
        boolean z = false;
        if (iLinkAutoMatchModel != null && iLinkAutoMatchModel.getShowNewTips()) {
            z = true;
        }
        if (z) {
            InterfaceC20984116xI interfaceC20984116xI2 = this.u;
            if (interfaceC20984116xI2 == null) {
                return 60L;
            }
            return interfaceC20984116xI2.getExpectTime();
        }
        InterfaceC20984416xL interfaceC20984416xL = this.f6126t;
        if (interfaceC20984416xL == null) {
            return 60L;
        }
        return interfaceC20984416xL.getWaitSec();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PkAutoMatchDataContext.class, "showPopupEvent", "getShowPopupEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PkAutoMatchDataContext.class, "dismissDialogEvent", "getDismissDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PkAutoMatchDataContext.class, "showMatchInviteDialogEvent", "getShowMatchInviteDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PkAutoMatchDataContext.class, "dismissMatchInviteDialogEvent", "getDismissMatchInviteDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        S = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void cl1() {
        this.f6126t = null;
        dl1().LIZ(Boolean.TRUE);
        Disposable disposable = this.f6125m;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
            this.f6125m = null;
        }
        Disposable disposable2 = this.n;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
            this.n = null;
        }
        this.M = 0;
        this.r = null;
        this.j = false;
        this.y.setValue(C20985116xS.LIZ);
        Disposable disposable3 = this.w;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.q = false;
        Disposable disposable4 = this.f6124O;
        if (disposable4 != null) {
            disposable4.dispose();
        }
    }

    public final void ol1() {
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ;
        if (this.i) {
            InterfaceC20984116xI interfaceC20984116xI = this.u;
            if (interfaceC20984116xI != null) {
                jl1(interfaceC20984116xI, 1, "", null);
                this.u = null;
            }
            this.i = false;
            C210148175j value = this.s.getValue();
            if (value != null) {
                value.LJIIJJI = false;
            }
            this.s.setValue(null);
        }
        ILinkerMessage iLinkerMessage = this.h;
        if (iLinkerMessage != null && (iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(iLinkerMessage)) != null && ((int) iBattleLinkerInviteMessageExtraLIZ.getMatchType()) == 1) {
            C210148175j value2 = this.s.getValue();
            if (value2 != null) {
                value2.LJIIJJI = false;
            }
            this.s.setValue(null);
            InterfaceC20961816th interfaceC20961816th = this.k;
            if (interfaceC20961816th != null) {
                interfaceC20961816th.LJI(iLinkerMessage);
            }
            this.h = null;
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, PkAutoMatchDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkAutoMatchDataContext) this.receiver).pl1(interfaceC1638720sdX);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, PkAutoMatchDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkAutoMatchDataContext) this.receiver).pl1(interfaceC1638720sdX);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, PkAutoMatchDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkAutoMatchDataContext) this.receiver).pl1(interfaceC1638720sdX);
        }
    }

    public static void ll1(IBattleNotifyPointMessage iBattleNotifyPointMessage) {
        boolean z;
        boolean z2 = true;
        if (iBattleNotifyPointMessage.getType() == BattleNotifyMessageType.LargeMatchStart.ordinal()) {
            z = true;
        } else {
            z = false;
        }
        String battleAttachedInfoStr = iBattleNotifyPointMessage.getBattleAttachedInfoStr();
        if (iBattleNotifyPointMessage.getType() != BattleNotifyMessageType.LargeMatchEnd.ordinal()) {
            z2 = false;
        }
        ml1(battleAttachedInfoStr, z, z2);
    }

    public final void bl1(AutoMatchSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C20982316x0 c20982316x0B0 = b0();
        if (c20982316x0B0 != null) {
            c20982316x0B0.LIZIZ(source);
        }
        if (this.s.getValue() != null) {
            Zk1(null);
        }
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        this.q = false;
        Disposable disposable2 = this.f6124O;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void Zk1(ILinkerMessage iLinkerMessage) {
        IRoom iRoom;
        InterfaceC20961816th interfaceC20961816th;
        long jLIZJ;
        String idString;
        String secUid;
        C20903816kL c20903816kLN;
        this.h = iLinkerMessage;
        C210148175j value = this.s.getValue();
        if (value != null && (iRoom = value.LIZIZ) != null && (interfaceC20961816th = this.k) != null) {
            InterfaceC20901816k1 interfaceC20901816k1 = this.d;
            if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
                jLIZJ = c20903816kLN.LIZJ();
            } else {
                jLIZJ = 0;
            }
            long id = iRoom.getId();
            IBaseUser owner = iRoom.getOwner();
            if (owner != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            IBaseUser owner2 = iRoom.getOwner();
            if (owner2 != null) {
                secUid = owner2.getSecUid();
            } else {
                secUid = null;
            }
            interfaceC20961816th.LJFF(new C20962016tj(1, idString, jLIZJ, secUid, id, 0, "click_cancel_auto_match"), null);
        }
        if (iLinkerMessage != null) {
            C1148580fsz c1148580fsz = new C1148580fsz();
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_instead_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public final void kl1(AutoMatchSource autoMatchSource) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.K == 12) {
            str = "game_matching";
        } else {
            str = "single";
        }
        linkedHashMap.put("match_type", str);
        linkedHashMap.put("room_status", "live");
        String str2 = "0";
        linkedHashMap.put("anchor_connect_status", "0");
        IPKLinkBizDataService iPKLinkBizDataServiceGl1 = gl1();
        if (iPKLinkBizDataServiceGl1 != null && iPKLinkBizDataServiceGl1.g11()) {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_rematch", str2);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C20965416uH.LIZ(autoMatchSource));
        if (this.K == 12) {
            String str3 = this.L;
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("open_game_app_id", str3);
        }
        this.p.LIZ(linkedHashMap);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_match_fail_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ql1(long j) {
        InterfaceC20984116xI interfaceC20984116xI = this.u;
        if (interfaceC20984116xI != null) {
            long expectTime = interfaceC20984116xI.getExpectTime();
            if (expectTime <= 0) {
                return;
            }
            if (j == expectTime / 2) {
                InterfaceC1616790s4A<String> interfaceC1616790s4AHl1 = hl1();
                C20982416x1 c20982416x1 = C20982416x1.LIZ;
                c20982416x1.getClass();
                Object objLIZIZ = ((Map) C20982416x1.LJ.getValue(c20982416x1, C20982416x1.LIZIZ[2])).get(Float.valueOf(0.5f));
                if (objLIZIZ == null) {
                    objLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11aad4, new Object[0]);
                }
                interfaceC1616790s4AHl1.LIZ(objLIZIZ);
                return;
            }
            if (j == 0) {
                InterfaceC1616790s4A<String> interfaceC1616790s4AHl12 = hl1();
                C20982416x1 c20982416x12 = C20982416x1.LIZ;
                c20982416x12.getClass();
                Object objLIZIZ2 = ((Map) C20982416x1.LJ.getValue(c20982416x12, C20982416x1.LIZIZ[2])).get(Float.valueOf(0.5f));
                if (objLIZIZ2 == null) {
                    objLIZIZ2 = C1419670mwE.LIZIZ(R.string.__res_0x7f11aad5, new Object[0]);
                }
                interfaceC1616790s4AHl12.LIZ(objLIZIZ2);
                return;
            }
            if (j != expectTime) {
                return;
            }
            InterfaceC1616790s4A<String> interfaceC1616790s4AHl13 = hl1();
            C20982416x1 c20982416x13 = C20982416x1.LIZ;
            c20982416x13.getClass();
            Object objLIZIZ3 = ((Map) C20982416x1.LJ.getValue(c20982416x13, C20982416x1.LIZIZ[2])).get(Float.valueOf(0.5f));
            if (objLIZIZ3 == null) {
                objLIZIZ3 = C1419670mwE.LIZIZ(R.string.__res_0x7f11aad3, new Object[0]);
            }
            interfaceC1616790s4AHl13.LIZ(objLIZIZ3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0193, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, X.C20949516ri.LIZ) != false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pl1(X.InterfaceC1638720sdX r19) {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext.pl1(X.0sdX):void");
    }

    public static void ml1(String str, boolean z, boolean z2) {
        String str2;
        String str3;
        String str4;
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("match_type", "single");
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj != null && c210137174yNj.LJIIJJI() > 0) {
            str2 = "audience_connection";
        } else {
            str2 = "live";
        }
        c1148680ft9.LIZ("room_status", str2);
        if (z) {
            str3 = "strategy_invite";
        } else {
            str3 = "in_poll";
        }
        c1148680ft9.LIZ("strategy_type", str3);
        if (z2) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c1148680ft9.LIZ("if_faild_to_switch", str4);
        C20948816rb.LJI(c1148680ft9, C20948816rb.LJ(IBattleAttachedInfo.Companion, str));
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_match_strategy_result", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void nl1(String str, Integer num, IBattleAttachedInfo iBattleAttachedInfo) {
        String str2;
        InterfaceC20919816mv interfaceC20919816mvLLLLZIL;
        String requestId;
        C20903816kL c20903816kLN;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.p.LIZ(linkedHashMap);
        if (this.K != 8 && this.M != 13) {
            linkedHashMap.put("pk_activity_type", "");
        } else {
            linkedHashMap.put("pk_activity_type", "pk_season");
        }
        String str3 = ProfileManager.VERSION;
        if (num != null && num.intValue() == 13) {
            linkedHashMap.put("if_strategy_invite", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("if_strategy_invite", "0");
        }
        if (this.K == 12) {
            String str4 = this.L;
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put("open_game_app_id", str4);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("from_room_status", "live");
        c1148680ft9.LIZ("anchor_type", str);
        IPKLinkBizDataService iPKLinkBizDataServiceGl1 = gl1();
        if (iPKLinkBizDataServiceGl1 == null || !iPKLinkBizDataServiceGl1.g11()) {
            str3 = "0";
        }
        c1148680ft9.LIZ("is_rematch", str3);
        if (this.K == 12) {
            str2 = "game_matching";
        } else {
            str2 = "single";
        }
        c1148680ft9.LIZ("match_type", str2);
        c1148680ft9.LIZ("connection_type", "random_pk");
        c1148680ft9.LIZ("connection_sub_type", "");
        c1148680ft9.LIZ("invite_mode", "routine_pk");
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        Long lValueOf = null;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            lValueOf = Long.valueOf(c20903816kLN.LIZJ());
        }
        c1148680ft9.LIZ("channel_id", String.valueOf(lValueOf));
        c1148680ft9.LIZ("anchor_connect_status", "2");
        c1148680ft9.LIZ("room_status", "live");
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null && (interfaceC20919816mvLLLLZIL = interfaceC20901816k12.LLLLZIL()) != null && (requestId = interfaceC20919816mvLLLLZIL.getRequestId()) != null) {
            c1148680ft9.LIZ("request_id", requestId);
        }
        c1148680ft9.LIZIZ(linkedHashMap);
        C20948816rb.LJI(c1148680ft9, iBattleAttachedInfo);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_match_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void jl1(InterfaceC20984116xI autoMatchModel, int i, String activityName, String str) {
        IBattleConfigSetting iBattleConfigSetting;
        long id;
        String idString;
        String secUid;
        C20939916qA c20939916qAR1;
        String requestId;
        InterfaceC20919816mv interfaceC20919816mvLLLLZIL;
        IBaseUser owner;
        IBaseUser owner2;
        Intrinsics.checkNotNullParameter(autoMatchModel, "autoMatchModel");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.i = false;
        if (autoMatchModel.getRivalRoom() != null) {
            IRoom rivalRoom = autoMatchModel.getRivalRoom();
            Disposable disposableV61 = null;
            iClientAttachedInfoLIZIZ = null;
            IClientAttachedInfo iClientAttachedInfoLIZIZ = null;
            if (rivalRoom != null && rivalRoom.getOwner() != null && this.l != null) {
                Disposable disposable = this.f6124O;
                if (disposable != null) {
                    disposable.dispose();
                }
                if (i == 13) {
                    iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                    iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.SeasonRank.getType());
                } else {
                    iBattleConfigSetting = null;
                }
                IPKLinkBizDataService iPKLinkBizDataServiceGl1 = gl1();
                if (iPKLinkBizDataServiceGl1 != null) {
                    IRoom rivalRoom2 = autoMatchModel.getRivalRoom();
                    IRoom rivalRoom3 = autoMatchModel.getRivalRoom();
                    if (rivalRoom3 != null) {
                        id = rivalRoom3.getId();
                    } else {
                        id = 0;
                    }
                    IRoom rivalRoom4 = autoMatchModel.getRivalRoom();
                    if (rivalRoom4 != null && (owner2 = rivalRoom4.getOwner()) != null) {
                        idString = owner2.getIdString();
                    } else {
                        idString = null;
                    }
                    IRoom rivalRoom5 = autoMatchModel.getRivalRoom();
                    if (rivalRoom5 != null && (owner = rivalRoom5.getOwner()) != null) {
                        secUid = owner.getSecUid();
                    } else {
                        secUid = null;
                    }
                    String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11a35d, new Object[0]);
                    String battleAttachedInfo = autoMatchModel.getBattleAttachedInfo();
                    InterfaceC20901816k1 interfaceC20901816k1 = this.d;
                    if (interfaceC20901816k1 != null && (c20939916qAR1 = interfaceC20901816k1.R1()) != null) {
                        C20932316ow c20932316ow = C20932316ow.LIZJ;
                        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
                        if (interfaceC20901816k12 == null || (interfaceC20919816mvLLLLZIL = interfaceC20901816k12.LLLLZIL()) == null || (requestId = interfaceC20919816mvLLLLZIL.getRequestId()) == null) {
                            requestId = "";
                        }
                        iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qAR1, c20932316ow, null, requestId, null, null, null, 104);
                    }
                    disposableV61 = iPKLinkBizDataServiceGl1.v61(rivalRoom2, id, idString, secUid, i, 0, new C20940916qK(null, strLIZIZ, 300, activityName, 0, iBattleConfigSetting, battleAttachedInfo, 0, 0L, iClientAttachedInfoLIZIZ, str, null, 4913), new AObjectS134S0000000_43(226), new AObjectS332S0100000_43(this, 476));
                }
                this.f6124O = disposableV61;
                return;
            }
        }
        kl1(AutoMatchSource.ConnectionInfoInvalid);
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.16wr] */
    public PkAutoMatchDataContext(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA) {
        C17G4 roomContext;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Disposable disposableSubscribe3;
        this.b = interfaceC20896516jA;
        this.c = interfaceC1487320ohL;
        this.d = interfaceC20901816k1;
        this.e = interfaceC1641590siA;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.g = roomContext;
        this.p = new C20982116wy();
        this.s = new NextLiveData<>();
        this.x = "";
        MutableLiveData<AbstractC20985216xT> mutableLiveData = new MutableLiveData<>();
        this.y = mutableLiveData;
        this.z = mutableLiveData;
        MutableLiveData<Long> mutableLiveData2 = new MutableLiveData<>();
        this.A = mutableLiveData2;
        this.B = mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3 = new MutableLiveData<>();
        this.C = mutableLiveData3;
        this.D = mutableLiveData3;
        this.F = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.G = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.H = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.I = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.K = 1;
        if (interfaceC20901816k1 != null) {
            interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ();
        } else {
            interfaceC20920216mzLJZ = null;
        }
        this.P = interfaceC20920216mzLJZ;
        this.Q = new C20934316pG() { // from class: X.16wr
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.ol1();
                this.a.al1();
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void U3(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                this.a.dl1().LIZ(Boolean.TRUE);
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                String toUid;
                InterfaceC20901816k1 interfaceC20901816k12;
                C20903316kG c20903316kGLLLIIII;
                IRoom iRoom;
                IBaseUser owner;
                ILinkerReplyContent reply;
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                if (!C20864816e3.LIZ() || ((reply = iLinkerMessage.getReply()) != null && C20891516iM.LIZIZ(reply.getToBizType()))) {
                    ILinkerReplyContent reply2 = iLinkerMessage.getReply();
                    String idString = null;
                    if (reply2 != null) {
                        toUid = reply2.getToUid();
                    } else {
                        toUid = null;
                    }
                    C210148175j value = this.a.s.getValue();
                    if (value != null && (iRoom = value.LIZIZ) != null && (owner = iRoom.getOwner()) != null) {
                        idString = owner.getIdString();
                    }
                    if (Intrinsics.areEqual(toUid, idString)) {
                        this.a.al1();
                        ILinkerReplyContent reply3 = iLinkerMessage.getReply();
                        if (reply3 != null && ((int) reply3.getReplyStatus()) == 1) {
                            C20982316x0 c20982316x0B0 = this.a.b0();
                            if (c20982316x0B0 != null) {
                                c20982316x0B0.LIZIZ(AutoMatchSource.ReceiveReplyWhenMatching);
                            }
                            this.a.getClass();
                        }
                    }
                    ILinkerReplyContent reply4 = iLinkerMessage.getReply();
                    if (reply4 != null && ((int) reply4.getReplyStatus()) == 1 && (interfaceC20901816k12 = this.a.d) != null && (c20903316kGLLLIIII = interfaceC20901816k12.LLLIIII()) != null && c20903316kGLLLIIII.LIZLLL() != null) {
                        this.a.dl1().LIZ(Boolean.TRUE);
                    }
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Hg(C20962016tj params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.ol1();
                this.a.al1();
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                InterfaceC20887716hk interfaceC20887716hkFl1;
                InterfaceC20896516jA interfaceC20896516jA2;
                NextLiveData<Integer> nextLiveDataES;
                Intrinsics.checkNotNullParameter(params, "params");
                if (C20864816e3.LIZ() && !C20891516iM.LIZIZ(params.LJIIIIZZ)) {
                    return;
                }
                PkAutoMatchDataContext pkAutoMatchDataContext = this.a;
                if (!pkAutoMatchDataContext.j && params.LIZ == 1 && (interfaceC20887716hkFl1 = pkAutoMatchDataContext.fl1()) != null) {
                    int iLIZJ = interfaceC20887716hkFl1.LIZJ();
                    PkAutoMatchDataContext pkAutoMatchDataContext2 = this.a;
                    if (!C20863616dr.LIZ(iLIZJ, 4) && (interfaceC20896516jA2 = pkAutoMatchDataContext2.b) != null && (nextLiveDataES = interfaceC20896516jA2.ES()) != null) {
                        nextLiveDataES.setValue(0);
                    }
                }
                PkAutoMatchDataContext pkAutoMatchDataContext3 = this.a;
                pkAutoMatchDataContext3.r = null;
                pkAutoMatchDataContext3.j = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void S4(X.C20986916xk r11, long r12, com.bytedance.android.livesdk.link.model.ILinkInviteResult r14, X.AbstractC20957716t2 r15) {
                /*
                    Method dump skipped, instructions count: 311
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20981416wr.S4(X.16xk, long, com.bytedance.android.livesdk.link.model.ILinkInviteResult, X.16t2):void");
            }
        };
        C20981316wq c20981316wq = new C20981316wq(this);
        this.R = c20981316wq;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 48)), compositeDisposable);
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJ.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe3 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 811))) != null) {
                DisposableKt.bind(disposableSubscribe3, compositeDisposable);
            }
            C2482709hO c2482709hO2 = C2482709hO.LJFF;
            Lazy lazy2 = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO2, "<this>");
            Observable observableI912 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJI.getValue(), false, null);
            if (observableI912 != null && (disposableSubscribe2 = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass3(this), 813))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
            C2482709hO c2482709hO3 = C2482709hO.LJFF;
            Lazy lazy3 = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO3, "<this>");
            Observable observableI913 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIL.getValue(), false, null);
            if (observableI913 != null && (disposableSubscribe = observableI913.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass4(this), 814))) != null) {
                DisposableKt.bind(disposableSubscribe, compositeDisposable);
            }
        }
        this.l = (IRoom) (roomContext != null ? roomContext.sF0() : null);
        C20982316x0 c20982316x0B0 = b0();
        if (c20982316x0B0 != null) {
            c20982316x0B0.LIZ(c20981316wq);
        }
        mutableLiveData.setValue(C20985116xS.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void rl1(long r21, X.InterfaceC20984416xL r23, int r24, int r25, java.lang.String r26, java.lang.String r27, kotlin.jvm.functions.Function1 r28) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext.rl1(long, X.16xL, int, int, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
