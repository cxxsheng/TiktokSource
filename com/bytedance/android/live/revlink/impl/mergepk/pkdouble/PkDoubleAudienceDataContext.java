package com.bytedance.android.live.revlink.impl.mergepk.pkdouble;

import X.C0AYN;
import X.C0IQG;
import X.C0ZSE;
import X.C1627510sLS;
import X.C1640980shB;
import X.C1641780siT;
import X.C17G4;
import X.C17N9;
import X.C183P;
import X.C20864816e3;
import X.C20875416fl;
import X.C20875616fn;
import X.C20877916gA;
import X.C20878116gC;
import X.C20880916ge;
import X.C20881316gi;
import X.C20884716hG;
import X.C20891816iP;
import X.C20892016iR;
import X.C20892216iT;
import X.C20892416iV;
import X.C20898716jW;
import X.C20905416kb;
import X.C20924616nh;
import X.C21000716zy;
import X.C21223317um;
import X.C406200FpX;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1639920sfT;
import X.InterfaceC1641590siA;
import X.InterfaceC20882216gr;
import X.InterfaceC20888916hw;
import X.InterfaceC20889516i2;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912416lj;
import X.InterfaceC20938116ps;
import X.InterfaceC20945216r1;
import Y.AActionS602S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS752S0100000_43;
import Y.AObjectS80S0101000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.revenue.monitor.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class PkDoubleAudienceDataContext extends C1627510sLS implements InterfaceC20882216gr, InterfaceC20912416lj, InterfaceC20889516i2 {
    public final long b;
    public final C20892016iR c;
    public final InterfaceC20896516jA d;
    public final InterfaceC1487320ohL e;
    public final InterfaceC20901816k1 f;
    public final InterfaceC20901616jz g;
    public final CompositeDisposable h;
    public final PkDoubleDataContext i;
    public long j;
    public final String k;
    public final IPkAudienceLoadService.LoadType l;

    /* renamed from: m, reason: collision with root package name */
    public Long f6077m;
    public long n;
    public boolean o;
    public boolean p;
    public final C20891816iP q;
    public final ArrayList<IAnchorLinkUser> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f6078t;

    @Override // X.InterfaceC20912416lj
    public final void a7() {
    }

    @Override // X.InterfaceC20882216gr
    public final void theme() {
    }

    @Override // X.InterfaceC20882216gr
    public final String G81() {
        return this.f6078t;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.g;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.g;
    }

    @Override // X.InterfaceC20882216gr
    public final IPkAudienceLoadService.LoadType getLoadType() {
        return this.l;
    }

    @Override // X.InterfaceC20882216gr
    public final long q2() {
        return this.b;
    }

    @Override // X.InterfaceC20882216gr
    public final int h5() {
        return this.i.f6083m;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BattleStatsFromType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattleStatsFromType[] $VALUES;
        public static final BattleStatsFromType Default;
        public static final BattleStatsFromType Feed;
        public static final BattleStatsFromType NoFinishIM;
        public static final BattleStatsFromType OpenIM;
        public static final BattleStatsFromType PKingInRoom;
        public static final BattleStatsFromType PKingNoBlood;
        public static final BattleStatsFromType SEI;

        public static EnumEntries<BattleStatsFromType> getEntries() {
            return $ENTRIES;
        }

        public static BattleStatsFromType[] values() {
            return (BattleStatsFromType[]) $VALUES.clone();
        }

        static {
            BattleStatsFromType battleStatsFromType = new BattleStatsFromType("Default", 0);
            Default = battleStatsFromType;
            BattleStatsFromType battleStatsFromType2 = new BattleStatsFromType("OpenIM", 1);
            OpenIM = battleStatsFromType2;
            BattleStatsFromType battleStatsFromType3 = new BattleStatsFromType("PKingInRoom", 2);
            PKingInRoom = battleStatsFromType3;
            BattleStatsFromType battleStatsFromType4 = new BattleStatsFromType("SEI", 3);
            SEI = battleStatsFromType4;
            BattleStatsFromType battleStatsFromType5 = new BattleStatsFromType("PKingNoBlood", 4);
            PKingNoBlood = battleStatsFromType5;
            BattleStatsFromType battleStatsFromType6 = new BattleStatsFromType("NoFinishIM", 5);
            NoFinishIM = battleStatsFromType6;
            BattleStatsFromType battleStatsFromType7 = new BattleStatsFromType("Feed", 6);
            Feed = battleStatsFromType7;
            BattleStatsFromType[] battleStatsFromTypeArr = {battleStatsFromType, battleStatsFromType2, battleStatsFromType3, battleStatsFromType4, battleStatsFromType5, battleStatsFromType6, battleStatsFromType7};
            $VALUES = battleStatsFromTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battleStatsFromTypeArr);
        }

        public static BattleStatsFromType valueOf(String str) {
            return (BattleStatsFromType) Enum.valueOf(BattleStatsFromType.class, str);
        }

        public BattleStatsFromType(String str, int i) {
        }
    }

    public final C20884716hG S2() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.f;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.S2();
        }
        return null;
    }

    @Override // X.InterfaceC20882216gr
    public final String lX0() {
        if (C20864816e3.LIZ()) {
            return this.i.b;
        }
        return this.k;
    }

    @Override // X.InterfaceC20882216gr
    public final int duration() {
        InterfaceC20910516lQ interfaceC20910516lQBl1 = this.i.l.bl1();
        if (interfaceC20910516lQBl1 != null) {
            return (int) interfaceC20910516lQBl1.getDuration();
        }
        return 0;
    }

    public final void bl1() {
        if (this.o && this.p) {
            long j = this.n;
            Long l = this.f6077m;
            if (l == null || j != l.longValue()) {
                C21000716zy c21000716zy = C21000716zy.LIZ;
                c21000716zy.getClass();
                if (((Boolean) C21000716zy.LJJIJ.getValue(c21000716zy, C21000716zy.LIZIZ[30])).booleanValue()) {
                    C21223317um.LIZJ(4, "ttlive_PkDoubleDataContext", "link_preload battleID diff recall getBattleStats for backup", null);
                    PkStateMachineController.LIZLLL(this.i.l.p, PkBaseStateMachine.Source.MetaUpdate, "enter_room_in_pk", this.b, 56);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r14 = this;
            com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService$LoadType r1 = r14.l
            com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService$LoadType r0 = com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService.LoadType.MessageLoad
            if (r1 != r0) goto L48
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext$BattleStatsFromType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext.BattleStatsFromType.OpenIM
            int r5 = r0.ordinal()
        Lc:
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext$BattleStatsFromType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext.BattleStatsFromType.OpenIM
            int r0 = r0.ordinal()
            r4 = 0
            r9 = 0
            r3 = 4
            java.lang.String r2 = "ttlive_PkDoubleDataContext"
            if (r5 != r0) goto L4f
            X.16iR r0 = r14.c
            if (r0 == 0) goto L4f
            com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage r0 = r0.LJII
            if (r0 == 0) goto L4f
            r14.Zk1(r4)
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext r0 = r14.i
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r0 = r0.l
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController r1 = r0.p
            X.16iR r0 = r14.c
            com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage r0 = r0.LJII
            r1.LJII(r0)
            X.16hG r5 = r14.S2()
            if (r5 == 0) goto L42
            long r0 = java.lang.System.currentTimeMillis()
            r5.LJIILLIIL = r9
            r5.LJIIZILJ = r9
            r5.LJIILL = r0
        L42:
            java.lang.String r0 = "start pk by open message"
            X.C21223317um.LIZJ(r3, r2, r0, r4)
            return
        L48:
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext$BattleStatsFromType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext.BattleStatsFromType.PKingInRoom
            int r5 = r0.ordinal()
            goto Lc
        L4f:
            X.16hp r0 = X.C20888216hp.LIZ
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto La7
            X.16k1 r0 = r14.f
            if (r0 == 0) goto La7
            X.16iI r6 = r0.U2()
            if (r6 == 0) goto La7
            X.16k1 r0 = r14.f
            if (r0 == 0) goto La4
            X.16ge r0 = r0.LLLLZLL()
            if (r0 == 0) goto La4
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.LIZ()
            if (r0 == 0) goto La4
            long r7 = r0.getId()
        L75:
            X.16iR r0 = r14.c
            if (r0 == 0) goto L7b
            long r9 = r0.LIZ
        L7b:
            long r11 = java.lang.System.currentTimeMillis()
            r13 = 0
            boolean r1 = r6.LIZLLL(r7, r9, r11, r13)
            r0 = 1
            if (r1 != r0) goto La7
            java.lang.String r0 = "link_preload valid preload data register data listener"
            X.C21223317um.LIZJ(r3, r2, r0, r4)
            X.16k1 r0 = r14.f
            if (r0 == 0) goto L9e
            X.16iI r1 = r0.U2()
            if (r1 == 0) goto L9e
            X.16iH r0 = new X.16iH
            r0.<init>(r14, r5)
            r1.LJII(r0)
        L9e:
            java.lang.String r0 = "start pk by battle stats"
            X.C21223317um.LIZJ(r3, r2, r0, r4)
            return
        La4:
            r7 = 0
            goto L75
        La7:
            r14.al1(r5)
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext.LIZIZ():void");
    }

    @Override // X.InterfaceC20882216gr
    public final void lC() throws JSONException {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20924616nh c20924616nhA;
        String str;
        C17G4 roomContext;
        Map<String, String> map;
        String str2;
        Map<String, String> map2;
        if (this.j > 0) {
            C20892416iV c20892416iV = C20892416iV.LIZ;
            c20892416iV.getClass();
            if (((Boolean) C20892416iV.LJIIJJI.getValue(c20892416iV, C20892416iV.LIZIZ[9])).booleanValue()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
                if (jCurrentTimeMillis > 0 && (interfaceC20901816k1 = this.f) != null && (c20924616nhA = interfaceC20901816k1.A()) != null) {
                    LogCommon logCommon = LogCommon.PAGE_SOURCE_LOG;
                    C0IQG<?> c0iqgLIZIZ = C20878116gC.LIZIZ(logCommon);
                    String str3 = "";
                    if (c0iqgLIZIZ == null || (map2 = ((C17N9) c0iqgLIZIZ).getMap()) == null || (str = map2.get("enter_from_merge")) == null) {
                        str = "";
                    }
                    C0IQG<?> c0iqgLIZIZ2 = C20878116gC.LIZIZ(logCommon);
                    if (c0iqgLIZIZ2 != null && (map = ((C17N9) c0iqgLIZIZ2).getMap()) != null && (str2 = map.get("enter_method")) != null) {
                        str3 = str2;
                    }
                    JSONObject jSONObject = new JSONObject();
                    C20881316gi.LIZJ(jSONObject, "duration", jCurrentTimeMillis);
                    C20881316gi.LIZLLL(jSONObject, "enter_from_merge", str);
                    C20881316gi.LIZLLL(jSONObject, "enter_method", str3);
                    C20881316gi.LIZLLL(jSONObject, "business_api_name", "live_pk_audience_load");
                    c20924616nhA.LIZLLL(jSONObject);
                    C1640980shB c1640980shB = new C1640980shB();
                    C1641780siT c1641780siT = c1640980shB.LIZLLL;
                    c1641780siT.LIZ(EventModule.PK);
                    c1641780siT.LIZIZ(EventType.BUSSINESS_API_CALL);
                    C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        Object obj = jSONObject.get(next);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        c406200FpX.LIZ(next, obj);
                    }
                    InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                    C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
                    interfaceC1639920sfT.vi("ttlive_pk_business_api_call", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
                    HashMap map3 = new HashMap();
                    map3.put("business_api_name", "live_pk_audience_load");
                    InterfaceC1487320ohL interfaceC1487320ohL = c20924616nhA.b;
                    int i = 1;
                    if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && roomContext.Qv()) {
                        i = 2;
                    } else if (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).Cc1()) {
                        i = 3;
                    }
                    map3.put("role_type", Integer.valueOf(i));
                    map3.put("android_event_key", "live_pk_audience_load");
                    InterfaceC20945216r1 interfaceC20945216r1LJIIIIZZ = c20924616nhA.LJIIIIZZ();
                    if (interfaceC20945216r1LJIIIIZZ != null) {
                        interfaceC20945216r1LJIIIIZZ.LIZLLL("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.PK, map3, jSONObject, 0L);
                    }
                }
                this.j = 0L;
            }
        }
    }

    @Override // X.InterfaceC20882216gr
    public final void va1(long j) {
        C20891816iP c20891816iP = this.q;
        c20891816iP.LIZJ = true;
        c20891816iP.LIZLLL = j;
        c20891816iP.LIZIZ();
        this.p = true;
        this.n = j;
        bl1();
    }

    public final void al1(final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBattleStatsForAudienceEnterRoom ");
        sb.append(i);
        C21223317um.LJ("PkDoubleAudienceDataContext", StringBuilderCache.release(sb), null);
        this.i.l.p.LIZJ(PkBaseStateMachine.Source.MetaUpdate, "enter_room_in_pk", this.b, new AObjectS752S0100000_43(this, 55), new Function2() { // from class: X.16iC
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                PkDoubleAudienceDataContext pkDoubleAudienceDataContext = this.a;
                int i2 = i;
                ((Long) obj).longValue();
                long jLongValue = ((Long) obj2).longValue();
                C20884716hG c20884716hGS2 = pkDoubleAudienceDataContext.S2();
                if (c20884716hGS2 != null) {
                    pkDoubleAudienceDataContext.i.l.Ov0().LIZ();
                    c20884716hGS2.LIZ(i2, C20867316eS.LIZ(jLongValue));
                }
                return Unit.INSTANCE;
            }
        }, new AObjectS80S0101000_43(i, this, 7));
    }

    public final void Zk1(List<? extends IAnchorLinkUser> list) {
        C20875416fl c20875416flK0;
        String str;
        C20875416fl c20875416flK02;
        C20875416fl c20875416flK03;
        long jLIZ;
        C20905416kb c20905416kbH;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        MutableLiveData mutableLiveDataR3;
        IBaseUser iBaseUser;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20880916ge c20880916geLLLLZLL;
        if (this.s) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.f;
            Object objInvoke = null;
            if (interfaceC20901816k12 != null) {
                c20875416flK0 = interfaceC20901816k12.k0();
            } else {
                c20875416flK0 = null;
            }
            if (c20875416flK0 != null && c20875416flK0.LIZIZ) {
                return;
            }
            InterfaceC20901816k1 interfaceC20901816k13 = this.f;
            if (interfaceC20901816k13 != null && (c20875416flK03 = interfaceC20901816k13.k0()) != null) {
                IPkAudienceLoadService.LoadType loadType = this.l;
                if (loadType != null) {
                    if (loadType == IPkAudienceLoadService.LoadType.RoomSyncLoad) {
                        ArrayList arrayList = new ArrayList();
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                IBaseUser user = ((IPkLinkUserInfo) it.next()).getUser();
                                if (user != null) {
                                    arrayList.add(Long.valueOf(C0AYN.LIZ(user)));
                                }
                            }
                        } else {
                            InterfaceC20901816k1 interfaceC20901816k14 = c20875416flK03.LIZ;
                            if (interfaceC20901816k14 != null && (c20905416kbH = interfaceC20901816k14.h()) != null && (interfaceC20905916kgLJII = c20905416kbH.LJII()) != null && (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) != null && (iBaseUser = (IBaseUser) mutableLiveDataR3.getValue()) != null) {
                                jLIZ = C0AYN.LIZ(iBaseUser);
                            } else {
                                jLIZ = 0;
                            }
                            arrayList.add(Long.valueOf(jLIZ));
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            long jLongValue = ((Number) it2.next()).longValue();
                            if (jLongValue > 0 && ((interfaceC20901816k1 = c20875416flK03.LIZ) == null || (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) == null || jLongValue != c20880916geLLLLZLL.LIZLLL())) {
                                if (Intrinsics.areEqual(String.valueOf(jLongValue), C20875416fl.LIZ())) {
                                    str = "link_guide";
                                    break;
                                }
                            }
                        }
                        str = LiveAudienceAvatarConfig.DEFAULT;
                    } else {
                        str = "transform";
                    }
                } else {
                    str = LiveAudienceAvatarConfig.DEFAULT;
                }
            } else {
                str = "";
            }
            this.f6078t = str;
            if (!C20864816e3.LIZ()) {
                InterfaceC20901816k1 interfaceC20901816k15 = this.f;
                if (interfaceC20901816k15 != null && (c20875416flK02 = interfaceC20901816k15.k0()) != null) {
                    c20875416flK02.LIZIZ(1, null, this.f6078t);
                }
            } else {
                InterfaceC20901816k1 interfaceC20901816k16 = this.f;
                if (interfaceC20901816k16 != null) {
                    objInvoke = new AObjectS134S0000000_43(194).invoke(new C20892216iT(interfaceC20901816k16));
                }
                this.f6078t = String.valueOf(objInvoke);
            }
            this.s = false;
        }
    }

    public PkDoubleAudienceDataContext(long j, String str, C20892016iR c20892016iR, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20888916hw interfaceC20888916hw, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC1628390sMs interfaceC1628390sMs, InterfaceC20897816jN interfaceC20897816jN, InterfaceC20901616jz context, PkBaseDataContext pkBaseDataContext) {
        String str2;
        C20898716jW c20898716jWLLJJL;
        C20877916gA c20877916gAG1;
        C20875616fn c20875616fnI2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl1;
        Disposable disposableLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = j;
        this.c = c20892016iR;
        this.d = interfaceC20896516jA;
        this.e = interfaceC1487320ohL;
        this.f = interfaceC20901816k1;
        this.g = context;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.h = compositeDisposable;
        PkDoubleDataContext pkDoubleDataContext = new PkDoubleDataContext(str, false, interfaceC20896516jA, interfaceC20888916hw, interfaceC1487320ohL, interfaceC20901816k1, interfaceC1641590siA, interfaceC1628390sMs, interfaceC20897816jN, context, this, pkBaseDataContext);
        this.i = pkDoubleDataContext;
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(this, BuildConfig.VERSION_CODE)).getSecond(), compositeDisposable);
        IPkAudienceLoadService.LoadType loadType = (c20892016iR == null || (loadType = c20892016iR.LIZJ) == null) ? IPkAudienceLoadService.LoadType.RoomSyncLoad : loadType;
        this.l = loadType;
        this.f6077m = 0L;
        C20891816iP c20891816iP = new C20891816iP(interfaceC20901816k1);
        this.q = c20891816iP;
        this.r = new ArrayList<>();
        this.s = true;
        this.f6078t = "";
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 41)), compositeDisposable);
        c20891816iP.LJIIJJI = new AObjectS521S0100000_43(this, 191);
        if (interfaceC20901816k1 != null && (c20875616fnI2 = interfaceC20901816k1.i2()) != null && (interfaceC1162204ZtDl1 = c20875616fnI2.dl1()) != null && (disposableLIZ = C0ZSE.LIZ(interfaceC1162204ZtDl1, new AObjectS332S0100000_43(c20891816iP, 409))) != null) {
            DisposableKt.bind(disposableLIZ, c20891816iP.LJIIJ);
        }
        if (c20892016iR != null) {
            this.b = c20892016iR.LIZ;
            this.k = c20892016iR.LIZIZ;
            pkDoubleDataContext.l.T = c20892016iR.LJFF;
            pkDoubleDataContext.f6083m = c20892016iR.LJI;
            this.j = c20892016iR.LJIIIZ;
        }
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        ReadOnlyProperty readOnlyProperty = C21000716zy.LJJJJLL;
        KProperty<?>[] kPropertyArr = C21000716zy.LIZIZ;
        if (((Boolean) readOnlyProperty.getValue(c21000716zy, kPropertyArr[48])).booleanValue() && (((str2 = this.k) == null || str2.length() <= 0) && interfaceC20901816k1 != null && (c20898716jWLLJJL = interfaceC20901816k1.LLJJL()) != null)) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("load_type", loadType.getType());
            InterfaceC20901816k1 interfaceC20901816k12 = c20898716jWLLJJL.LIZ;
            if (interfaceC20901816k12 != null && (c20877916gAG1 = interfaceC20901816k12.G1()) != null) {
                c20877916gAG1.LIZLLL(linkedHashMap);
            }
            c20898716jWLLJJL.LIZLLL(0, 1, "double_pk_guest_uid_error", loadType.getType(), linkedHashMap);
        }
        if (!((Boolean) C21000716zy.LJJIJIIJIL.getValue(c21000716zy, kPropertyArr[32])).booleanValue()) {
            LIZIZ();
        }
    }
}
