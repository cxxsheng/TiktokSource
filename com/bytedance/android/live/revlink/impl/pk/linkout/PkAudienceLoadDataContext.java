package com.bytedance.android.live.revlink.impl.pk.linkout;

import X.C1606450rnU;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1638940sdt;
import X.C20863616dr;
import X.C20870216ev;
import X.C20877916gA;
import X.C20880716gc;
import X.C20880916ge;
import X.C20892016iR;
import X.C20892816iZ;
import X.C20915516mE;
import X.C20924616nh;
import X.C21000716zy;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C951570alE;
import X.InterfaceC1487320ohL;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20887716hk;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20981816wv;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS67S1200000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.audience.SeiLoadPkSource;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class PkAudienceLoadDataContext extends C1627510sLS implements IPkAudienceLoadService {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final InterfaceC20896516jA b;
    public final InterfaceC20901816k1 c;
    public IRoom d;
    public final InterfaceC1487320ohL e;
    public final InterfaceC1641590siA f;
    public ILinkMicBattleMessage h;
    public long i;
    public String j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f6113m;
    public long n;
    public int o;
    public boolean p;
    public final LiveMode q;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f6114t;
    public IPkAudienceLoadService.LoadType g = IPkAudienceLoadService.LoadType.MessageLoad;
    public final C20880716gc r = new C20880716gc();
    public final C951570alE s = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(80));

    public final C20877916gA G1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.G1();
        }
        return null;
    }

    public final InterfaceC1616790s4A<Pair<C20892016iR, C20870216ev>> Zk1() {
        return (InterfaceC1616790s4A) this.s.LIZ(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PkAudienceLoadDataContext.class, "loadPkWidgetEvent", "getLoadPkWidgetEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService
    public final void reset() {
        this.i = 0L;
        this.j = null;
        this.k = 0L;
        this.l = 0;
        this.f6113m = 0L;
        this.o = 0;
        this.h = null;
        this.n = 0L;
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.linkout.PkAudienceLoadDataContext$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, PkAudienceLoadDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((PkAudienceLoadDataContext) this.receiver).al1(p0);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.linkout.PkAudienceLoadDataContext$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, PkAudienceLoadDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((PkAudienceLoadDataContext) this.receiver).al1(p0);
        }
    }

    public final void al1(InterfaceC1638720sdX interfaceC1638720sdX) {
        int iLIZJ;
        long channelId;
        Set<String> setEmptySet;
        String idString;
        IBaseUser owner;
        Map map;
        IBattleMessageSetting battleSetting;
        String strLJ;
        C20924616nh c20924616nhA;
        InterfaceC20887716hk interfaceC20887716hkO;
        if (interfaceC1638720sdX instanceof ILinkMicMessageBridge) {
            ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicMessage.class);
            if (((int) iLinkMicMessage.getType()) == 100 && iLinkMicMessage.getSwitchPlayMode() == 1 && ((int) iLinkMicMessage.getMatchType()) != 2) {
                this.i = iLinkMicMessage.getChannelId();
                this.j = iLinkMicMessage.get_guestId();
                this.g = IPkAudienceLoadService.LoadType.MessageLoad;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load pk by LinkMicMessage(");
                sb.append(iLinkMicMessage.getMessageId());
                sb.append(") channelId=");
                sb.append(this.i);
                sb.append(" guestUserId=");
                sb.append(this.j);
                C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb), null);
                C20892016iR c20892016iR = new C20892016iR(this.i, this.j, this.g, this.k, this.l, this.f6113m, this.o, null, null, 0L, 896);
                Zk1().LIZ(new Pair<>(c20892016iR, new C20870216ev(1, this.i, C1621630sBy.LJJI(), C1621630sBy.LJIL(), null, this.j, null, c20892016iR, 64)));
                return;
            }
            return;
        }
        if (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge) {
            ILinkMicBattleMessage iLinkMicBattleMessage = (ILinkMicBattleMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleMessage.class);
            InterfaceC20901816k1 interfaceC20901816k1 = this.c;
            if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null) {
                iLIZJ = interfaceC20887716hkO.LIZJ();
            } else {
                iLIZJ = 0;
            }
            boolean zLIZ = C20863616dr.LIZ(iLIZJ, 4);
            boolean zLIZ2 = C20863616dr.LIZ(iLIZJ, 64);
            InterfaceC20901816k1 interfaceC20901816k12 = this.c;
            if (interfaceC20901816k12 != null && (c20924616nhA = interfaceC20901816k12.A()) != null) {
                c20924616nhA.LJ(iLinkMicBattleMessage, zLIZ, zLIZ2);
            }
            if (!zLIZ && !zLIZ2) {
                C21000716zy c21000716zy = C21000716zy.LIZ;
                c21000716zy.getClass();
                if (((Boolean) C21000716zy.LJJJJL.getValue(c21000716zy, C21000716zy.LIZIZ[46])).booleanValue() && (battleSetting = iLinkMicBattleMessage.getBattleSetting()) != null && battleSetting.getBattleType() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("receive multi pk battle in live ");
                    IBattleMessageSetting battleSetting2 = iLinkMicBattleMessage.getBattleSetting();
                    if (battleSetting2 != null) {
                        strLJ = C20892816iZ.LJ(battleSetting2);
                    } else {
                        strLJ = null;
                    }
                    sb2.append(strLJ);
                    C21223317um.LIZJ(4, "ttlive_pk", StringBuilderCache.release(sb2), null);
                    return;
                }
                this.h = iLinkMicBattleMessage;
                IBattleMessageSetting battleSetting3 = iLinkMicBattleMessage.getBattleSetting();
                if (battleSetting3 != null) {
                    channelId = battleSetting3.getChannelId();
                } else {
                    channelId = 0;
                }
                this.i = channelId;
                Map<String, IBattleUserInfo> battleUserInfoMap = iLinkMicBattleMessage.getBattleUserInfoMap();
                if (battleUserInfoMap == null || (map = MapsKt__MapsKt.toMap(battleUserInfoMap)) == null || (setEmptySet = map.keySet()) == null) {
                    setEmptySet = SetsKt__SetsKt.emptySet();
                }
                for (String str : setEmptySet) {
                    IRoom iRoom = this.d;
                    if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                        idString = owner.getIdString();
                    } else {
                        idString = null;
                    }
                    if (!Intrinsics.areEqual(str, idString)) {
                        this.j = str;
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load pk by LinkMicBattleMessage(");
                sb3.append(C1638940sdt.LIZ(iLinkMicBattleMessage));
                sb3.append(") channelId=");
                sb3.append(this.i);
                sb3.append(" guestUserId=");
                sb3.append(this.j);
                C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb3), null);
                IPkAudienceLoadService.LoadType loadType = IPkAudienceLoadService.LoadType.MessageLoad;
                this.g = loadType;
                C20892016iR c20892016iR2 = new C20892016iR(this.i, this.j, loadType, this.k, this.l, this.f6113m, this.o, this.h, null, 0L, CameraPositionConfigMaxFrameSize.DEFAULT);
                Zk1().LIZ(new Pair<>(c20892016iR2, new C20870216ev(1, this.i, C1621630sBy.LJJI(), C1621630sBy.LJIL(), null, this.j, null, c20892016iR2, 64)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0170 A[PHI: r13
      0x0170: PHI (r13v2 java.lang.String) = 
      (r13v1 java.lang.String)
      (r13v6 java.lang.String)
      (r13v6 java.lang.String)
      (r13v6 java.lang.String)
      (r13v6 java.lang.String)
      (r13v6 java.lang.String)
      (r13v6 java.lang.String)
      (r13v7 java.lang.String)
     binds: [B:88:0x016d, B:57:0x00d5, B:59:0x00d9, B:61:0x00e7, B:63:0x00eb, B:65:0x00f1, B:67:0x00fe, B:69:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(boolean r20) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.linkout.PkAudienceLoadDataContext.bl1(boolean):void");
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService
    public final void rz0(String str, SeiLoadPkSource source) {
        InterfaceC20887716hk interfaceC20887716hkO;
        boolean z;
        Long lValueOf;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        String strLIZJ;
        long jLIZLLL;
        Disposable disposableSubscribe;
        IBaseUser owner;
        C20880916ge c20880916geLLLLZLL;
        C20880916ge c20880916geLLLLZLL2;
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        String idString = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20887716hkO = interfaceC20901816k1.O();
        } else {
            interfaceC20887716hkO = null;
        }
        if (interfaceC20887716hkO != null && interfaceC20887716hkO.LJLJJLL(4)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C21223317um.LJ("ttlive_pk", "try loadBySei but pk already loaded", null);
            return;
        }
        if (this.p) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requesting list, intercept loadBySei channelId=");
            sb.append(this.i);
            sb.append(',');
            C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb), null);
            return;
        }
        this.p = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("try loadBySei channelId=");
        sb2.append(this.i);
        sb2.append(" roomId=");
        InterfaceC20901816k1 interfaceC20901816k12 = this.c;
        if (interfaceC20901816k12 != null && (c20880916geLLLLZLL2 = interfaceC20901816k12.LLLLZLL()) != null) {
            lValueOf = Long.valueOf(c20880916geLLLLZLL2.LIZLLL());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(" source=");
        sb2.append(source);
        C21223317um.LJ("ttlive_pk", StringBuilderCache.release(sb2), null);
        int iOrdinal = PkDoubleAudienceDataContext.BattleStatsFromType.SEI.ordinal();
        this.n = System.currentTimeMillis();
        InterfaceC20901816k1 interfaceC20901816k13 = this.c;
        if (interfaceC20901816k13 != null && (interfaceC20981816wvLLZ = interfaceC20901816k13.LLZ()) != null) {
            long j = this.i;
            InterfaceC20901816k1 interfaceC20901816k14 = this.c;
            if (interfaceC20901816k14 != null && interfaceC20901816k14.c1() != null) {
                strLIZJ = C20915516mE.LIZJ(iOrdinal);
            } else {
                strLIZJ = null;
            }
            InterfaceC20901816k1 interfaceC20901816k15 = this.c;
            if (interfaceC20901816k15 != null && (c20880916geLLLLZLL = interfaceC20901816k15.LLLLZLL()) != null) {
                jLIZLLL = c20880916geLLLLZLL.LIZLLL();
            } else {
                jLIZLLL = 0;
            }
            IRoom iRoom = this.d;
            if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                idString = owner.getIdString();
            }
            Observable observableLJIJ = interfaceC20981816wvLLZ.LJIJ(j, 2L, 1, true, strLIZJ, jLIZLLL, idString);
            if (observableLJIJ != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJIJ.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS67S1200000_43(this, str, source, 2), 334), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 152), 335))) != null) {
                        DisposableKt.bind(disposableSubscribe, this.f6114t);
                    }
                }
            }
        }
    }

    public PkAudienceLoadDataContext(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1, IRoom iRoom, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC1641590siA interfaceC1641590siA) {
        LiveMode value;
        NextLiveData<LiveMode> liveMode;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        this.b = interfaceC20896516jA;
        this.c = interfaceC20901816k1;
        this.d = iRoom;
        this.e = interfaceC1487320ohL;
        this.f = interfaceC1641590siA;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f6114t = compositeDisposable;
        if (interfaceC1641590siA != null) {
            Observable observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZIZ(C2482709hO.LJFF), false, null);
            if (observableI91 != null && (disposableSubscribe2 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 336))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
            Observable observableI912 = interfaceC1641590siA.i91(C2482809hP.LIZJ(C2482709hO.LJFF), false, null);
            if (observableI912 != null && (disposableSubscribe = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 337))) != null) {
                DisposableKt.bind(disposableSubscribe, compositeDisposable);
            }
        }
        if (interfaceC20896516jA != null && (liveMode = interfaceC20896516jA.getLiveMode()) != null) {
            value = liveMode.getValue();
        } else {
            value = null;
        }
        this.q = value;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 22)), compositeDisposable);
    }
}
