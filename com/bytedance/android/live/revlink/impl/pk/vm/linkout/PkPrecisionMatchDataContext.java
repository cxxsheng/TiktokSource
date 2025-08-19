package com.bytedance.android.live.revlink.impl.pk.vm.linkout;

import X.AnonymousClass1711;
import X.AnonymousClass1714;
import X.AnonymousClass1716;
import X.AnonymousClass1717;
import X.C0AHR;
import X.C1627510sLS;
import X.C17G4;
import X.C20952116s8;
import X.C210034170z;
import X.C21198317qk;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1487320ohL;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20915016m9;
import X.InterfaceC20920216mz;
import X.InterfaceC20981816wv;
import X.InterfaceC20983416xB;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS0S1101100_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS1S0100100_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkPrecisionMatchDataContext extends C1627510sLS implements InterfaceC20915016m9 {
    public static final /* synthetic */ int z = 0;
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;
    public final InterfaceC1641590siA e;
    public final InterfaceC20897816jN f;
    public final CompositeDisposable g;
    public final C17G4 h;
    public final boolean i;
    public final IRoom j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ILinkMicBattlePrecisionMatchMessage f6129m;
    public long n;
    public IBattlePrecisionMatch o;
    public boolean p;
    public IBattlePrecisionMatcher q;
    public long r;
    public Long s;

    /* renamed from: t, reason: collision with root package name */
    public long f6130t;
    public final InterfaceC20920216mz u;
    public final AObjectS180S0100000_43 v;
    public final MutableLiveData<ILinkMicBattlePrecisionMatchMessage> w;
    public final MutableLiveData<AnonymousClass1717> x;
    public final C210034170z y;

    @Override // X.InterfaceC20915016m9
    public final IBattlePrecisionMatch IY0() {
        return this.o;
    }

    @Override // X.InterfaceC20915016m9
    public final Long getLinkDuration() {
        return this.s;
    }

    @Override // X.InterfaceC20915016m9
    public final boolean oV0() {
        return this.l;
    }

    @Override // X.InterfaceC20915016m9
    public final boolean uS0() {
        return this.p;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MatchMsgStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MatchMsgStatus[] $VALUES;
        public static final MatchMsgStatus ALL_AGREE;
        public static final MatchMsgStatus OPPO_REJECT;
        public static final MatchMsgStatus SELF_REJECT;
        public static final MatchMsgStatus START;
        public static final MatchMsgStatus UNDEFINED;

        public static EnumEntries<MatchMsgStatus> getEntries() {
            return $ENTRIES;
        }

        public static MatchMsgStatus[] values() {
            return (MatchMsgStatus[]) $VALUES.clone();
        }

        static {
            MatchMsgStatus matchMsgStatus = new MatchMsgStatus("UNDEFINED", 0);
            UNDEFINED = matchMsgStatus;
            MatchMsgStatus matchMsgStatus2 = new MatchMsgStatus("START", 1);
            START = matchMsgStatus2;
            MatchMsgStatus matchMsgStatus3 = new MatchMsgStatus("ALL_AGREE", 2);
            ALL_AGREE = matchMsgStatus3;
            MatchMsgStatus matchMsgStatus4 = new MatchMsgStatus("OPPO_REJECT", 3);
            OPPO_REJECT = matchMsgStatus4;
            MatchMsgStatus matchMsgStatus5 = new MatchMsgStatus("SELF_REJECT", 4);
            SELF_REJECT = matchMsgStatus5;
            MatchMsgStatus[] matchMsgStatusArr = {matchMsgStatus, matchMsgStatus2, matchMsgStatus3, matchMsgStatus4, matchMsgStatus5};
            $VALUES = matchMsgStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(matchMsgStatusArr);
        }

        public static MatchMsgStatus valueOf(String str) {
            return (MatchMsgStatus) Enum.valueOf(MatchMsgStatus.class, str);
        }

        public MatchMsgStatus(String str, int i) {
        }
    }

    @Override // X.InterfaceC20915016m9
    public final String Jv0() {
        IBattlePrecisionMatcher iBattlePrecisionMatcher = this.q;
        if (iBattlePrecisionMatcher != null) {
            return iBattlePrecisionMatcher.getUserId();
        }
        return null;
    }

    public final C20952116s8 LLLLLLZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLLLZ();
        }
        return null;
    }

    public final IPKLinkBizDataService al1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    @Override // X.InterfaceC20915016m9
    public final void Gb0() {
        this.l = false;
        this.p = false;
        this.n = 0L;
        this.r = 0L;
        this.q = null;
        this.f6129m = null;
    }

    public final void Zk1() {
        InterfaceC20983416xB interfaceC20983416xBLLZZJLIL;
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (interfaceC20983416xBLLZZJLIL = interfaceC20901816k1.LLZZJLIL()) != null) {
            interfaceC20983416xBLLZZJLIL.x3();
        }
        this.x.setValue(AnonymousClass1716.LIZ);
        if (!this.p && this.l) {
            C21198317qk.LIZ(R.string.__res_0x7f119c45, 0);
        }
        this.p = false;
        this.l = false;
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, PkPrecisionMatchDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:388:0x066a  */
        /* JADX WARN: Removed duplicated region for block: B:389:0x066d  */
        /* JADX WARN: Removed duplicated region for block: B:396:0x0699  */
        /* JADX WARN: Removed duplicated region for block: B:403:0x06c5  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x016c  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01a0  */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke2(X.InterfaceC1638720sdX r44) {
            /*
                Method dump skipped, instructions count: 1852
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext.AnonymousClass2.invoke2(X.0sdX):void");
        }
    }

    public final void cl1(long j) {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(j * 1000, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Disposable disposableSubscribe = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 473), 817));
        if (disposableSubscribe != null) {
            DisposableKt.bind(disposableSubscribe, this.g);
        } else {
            disposableSubscribe = null;
        }
        this.k = disposableSubscribe;
    }

    public final void bl1(int i, long j, String str) {
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Observable observableLJJJJ;
        Disposable disposableSubscribe;
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null && (observableLJJJJ = interfaceC20981816wvLLZ.LJJJJ(2, j, i, 0L, str)) != null) {
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Observable observableSubscribeOn = observableLJJJJ.subscribeOn(schedulerIo);
            if (observableSubscribeOn != null) {
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S1101100_43(this, str, i, j, 4), 831), new AConsumerS130S0100000_43((Object) new AObjectS0S1101100_43(this, str, i, j, 3), 816))) != null) {
                    DisposableKt.bind(disposableSubscribe, this.g);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.170z, java.lang.Object] */
    public PkPrecisionMatchDataContext(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN) {
        C17G4 roomContext;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        boolean zQv;
        IRoomBase iRoomBaseSF0;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        String secUid;
        Disposable disposableSubscribe;
        MutableLiveData mutableLiveDataCg;
        Disposable disposableSubscribe2;
        this.b = interfaceC20896516jA;
        this.c = interfaceC1487320ohL;
        this.d = interfaceC20901816k1;
        this.e = interfaceC1641590siA;
        this.f = interfaceC20897816jN;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.h = roomContext;
        if (interfaceC20901816k1 != null) {
            interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ();
        } else {
            interfaceC20920216mzLJZ = null;
        }
        this.u = interfaceC20920216mzLJZ;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 12);
        this.v = aObjectS180S0100000_43;
        this.w = new MutableLiveData<>();
        this.x = new MutableLiveData<>();
        ?? r5 = new AnonymousClass1714() { // from class: X.170z
            @Override // X.AnonymousClass1714
            public final void onEnd() {
                InterfaceC20983416xB interfaceC20983416xBLLZZJLIL;
                InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ.d;
                if (interfaceC20901816k12 != null && (interfaceC20983416xBLLZZJLIL = interfaceC20901816k12.LLZZJLIL()) != null) {
                    interfaceC20983416xBLLZZJLIL.x3();
                }
                this.LIZ.x.setValue(AnonymousClass1716.LIZ);
            }

            @Override // X.AnonymousClass1714
            public final void LIZIZ(ILinkMicBattlePrecisionMatchMessage precisionMatchMessage) {
                InterfaceC20983416xB interfaceC20983416xBLLZZJLIL;
                Intrinsics.checkNotNullParameter(precisionMatchMessage, "precisionMatchMessage");
                InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ.d;
                if (interfaceC20901816k12 != null && (interfaceC20983416xBLLZZJLIL = interfaceC20901816k12.LLZZJLIL()) != null) {
                    interfaceC20983416xBLLZZJLIL.y3(precisionMatchMessage);
                }
                this.LIZ.x.setValue(new AnonymousClass1717() { // from class: X.1718
                });
            }

            @Override // X.AnonymousClass1714
            public final void LIZ(long j) {
                InterfaceC20981816wv interfaceC20981816wvLLZ2;
                String activityId;
                InterfaceC20983416xB interfaceC20983416xBLLZZJLIL;
                C20952116s8 c20952116s8LLLLLLZ = this.LIZ.LLLLLLZ();
                int source = 0;
                if (c20952116s8LLLLLLZ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("source", "onAutoReject");
                    c20952116s8LLLLLLZ.LIZIZ(0, "precision_match_timeout_reset", null, linkedHashMap);
                }
                PkPrecisionMatchDataContext pkPrecisionMatchDataContext = this.LIZ;
                if (pkPrecisionMatchDataContext.p) {
                    C21198317qk.LIZ(R.string.__res_0x7f119c58, 0);
                    InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ.d;
                    if (interfaceC20901816k12 != null && (interfaceC20983416xBLLZZJLIL = interfaceC20901816k12.LLZZJLIL()) != null) {
                        interfaceC20983416xBLLZZJLIL.x3();
                    }
                    this.LIZ.x.setValue(AnonymousClass1716.LIZ);
                    PkPrecisionMatchDataContext pkPrecisionMatchDataContext2 = this.LIZ;
                    pkPrecisionMatchDataContext2.p = false;
                    pkPrecisionMatchDataContext2.l = false;
                    Disposable disposable = pkPrecisionMatchDataContext2.k;
                    if (disposable != null) {
                        disposable.dispose();
                        return;
                    }
                    return;
                }
                InterfaceC20901816k1 interfaceC20901816k13 = pkPrecisionMatchDataContext.d;
                if (interfaceC20901816k13 == null || (interfaceC20981816wvLLZ2 = interfaceC20901816k13.LLZ()) == null) {
                    return;
                }
                IBattlePrecisionMatch iBattlePrecisionMatch = this.LIZ.o;
                if (iBattlePrecisionMatch != null) {
                    source = iBattlePrecisionMatch.getSource();
                }
                IBattlePrecisionMatch iBattlePrecisionMatch2 = this.LIZ.o;
                if (iBattlePrecisionMatch2 == null || (activityId = iBattlePrecisionMatch2.getActivityId()) == null) {
                    activityId = "";
                }
                Observable observableLJJJJ = interfaceC20981816wvLLZ2.LJJJJ(2, j, source, 0L, activityId);
                if (observableLJJJJ == null) {
                    return;
                }
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJJJJ.subscribeOn(schedulerIo);
                if (observableSubscribeOn == null) {
                    return;
                }
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                if (observableObserveOn == null) {
                    return;
                }
                PkPrecisionMatchDataContext pkPrecisionMatchDataContext3 = this.LIZ;
                Disposable disposableSubscribe3 = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(j, pkPrecisionMatchDataContext3, 19), 833), new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(j, pkPrecisionMatchDataContext3, 20), 838));
                if (disposableSubscribe3 == null) {
                    return;
                }
                DisposableKt.bind(disposableSubscribe3, this.LIZ.g);
            }
        };
        this.y = r5;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 45)), compositeDisposable);
        if (roomContext != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.i = zQv;
        if (roomContext != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        this.j = iRoom;
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIILIIL.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe2 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 822))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
        }
        AnonymousClass1711 anonymousClass1711LIZ = AnonymousClass1711.LIZIZ.LIZ();
        anonymousClass1711LIZ.getClass();
        ((ArrayList) anonymousClass1711LIZ.LIZ).add(r5);
        if (interfaceC20920216mzLJZ != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null) {
            mutableLiveDataCg.observeForever(aObjectS180S0100000_43);
        }
        if (zQv && iRoom != null && interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null) {
            long id = iRoom.getId();
            IBaseUser owner = iRoom.getOwner();
            if (owner != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            IBaseUser owner2 = iRoom.getOwner();
            Observable observableLJJIL = interfaceC20981816wvLLZ.LJJIL(1, id, secUid, owner2 != null ? owner2.getIdString() : null);
            if (observableLJJIL != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableLJJIL.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(231), 825), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(234), 828))) != null) {
                        DisposableKt.bind(disposableSubscribe, compositeDisposable);
                    }
                }
            }
        }
    }
}
