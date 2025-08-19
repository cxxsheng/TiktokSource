package com.bytedance.android.live.profit.fansclub;

import X.AbstractC1635750sYk;
import X.C07VH;
import X.C1486800ogV;
import X.C1635510sYM;
import X.C1635520sYN;
import X.C1635530sYO;
import X.C1635680sYd;
import X.C1635710sYg;
import X.C1635760sYl;
import X.C1635900sYz;
import X.C1647210srE;
import X.C17O1;
import X.C17PT;
import X.C17SV;
import X.C17XG;
import X.C17XI;
import X.C17XJ;
import X.C658270Pl8;
import X.InterfaceC1576830r1i;
import X.InterfaceC1605870rmY;
import X.InterfaceC1635730sYi;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC21085217Wl;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubApiDataSource;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubIMDataSource;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.livesdk.message.model.IEcomFansClubMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FansClubDataService implements C07VH {
    public final InterfaceC1642330sjM a;
    public final FansClubRepository b;
    public final InterfaceC1605870rmY c;
    public final CompositeDisposable d;
    public boolean e;
    public final PublishSubject f;
    public final Observable<AbstractC1635750sYk> g;

    public final IRoom getRoom() {
        return this.a.getRoom();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.dispose();
    }

    public final void LIZIZ() {
        if (C17SV.LIZJ() == 0) {
            FansClubRepository fansClubRepository = this.b;
            FansClubApiDataSource fansClubApiDataSource = fansClubRepository.s;
            if (fansClubApiDataSource == null) {
                Intrinsics.throwUninitializedPropertyAccessException("apiDataSource");
                fansClubApiDataSource = null;
            }
            RxUtilKt.LIZIZ(RxUtilKt.LJIIIIZZ(fansClubApiDataSource.LIZJ(), new ALambdaS927S0100000_43(fansClubRepository, 106)), fansClubRepository.c);
            return;
        }
        this.b.LJIIIZ();
    }

    public final void LIZ() {
        RxUtilKt.LIZIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).currentUserStateChange().LJJIJ(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 100), 99)), this.d);
        RxUtilKt.LIZIZ(this.a.Oh().take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 101), 99)), this.d);
        RxUtilKt.LIZIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).followStateChanged().filter(new C17XI(new ALambdaS927S0100000_43(this, 102))).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 103), 99)), this.d);
    }

    @Override // X.C07VH
    public final void onStart() {
        if (((C17PT) C658270Pl8.LIZ(C17PT.class)).isLogin()) {
            if (C17SV.LIZJ() == 2) {
                ((C17O1) C658270Pl8.LIZ(C17O1.class)).Rq(getRoom().getRoomId(), IGetFansclubHomepageResult.class, null, new ALambdaS980S0100000_43(this, 13), new ALambdaS1027S0100000_43(this, 3), null, this.d);
            } else if (C17SV.LIZJ() == 1) {
                ((InterfaceC21085217Wl) C658270Pl8.LIZ(InterfaceC21085217Wl.class)).XD0(getRoom().getOwner(), "FansClubDataService", getRoom(), true, new ALambdaS927S0100000_43(this, 104));
            } else {
                LIZIZ();
            }
            IRoomAuthStatus roomAuthStatus = getRoom().getRoomAuthStatus();
            if (roomAuthStatus != null && roomAuthStatus.isShopFansClubMode()) {
                this.b.LJIIJ();
            }
        } else {
            LIZ();
        }
        RxUtilKt.LIZIZ(this.g.ofType(C1635520sYN.class).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 99)), this.d);
        RxUtilKt.LIZIZ(this.g.ofType(C1635510sYM.class).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 99)), this.d);
        RxUtilKt.LIZIZ(this.g.ofType(C1635680sYd.class).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass3(this), 99)), this.d);
    }

    /* renamed from: com.bytedance.android.live.profit.fansclub.FansClubDataService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C1635520sYN, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, FansClubDataService.class, "processFansClubMessage", "processFansClubMessage(Lcom/bytedance/android/live/profit/fansclub/FansClubEvent$FansClubMessageEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1635520sYN c1635520sYN) {
            invoke2(c1635520sYN);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1635520sYN p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            FansClubDataService fansClubDataService = (FansClubDataService) this.receiver;
            fansClubDataService.getClass();
            if ((p0 instanceof C1635760sYl) || C1647210srE.LIZLLL(fansClubDataService.getRoom())) {
                fansClubDataService.b.LJIIIZ();
            } else {
                fansClubDataService.b.LJIIJJI(p0.LIZ);
            }
            Long l = p0.LIZIZ;
            if (l != null) {
                l.longValue();
                if (((Boolean) C17SV.LJIILJJIL.getValue(null, C17SV.LIZ[12])).booleanValue()) {
                    if ((p0 instanceof C1635530sYO) || (p0 instanceof C1635760sYl)) {
                        ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter().setAvailableDiamonds(l.longValue());
                    }
                }
            }
        }
    }

    /* renamed from: com.bytedance.android.live.profit.fansclub.FansClubDataService$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C1635510sYM, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, FansClubDataService.class, "processEcomFansClubMessage", "processEcomFansClubMessage(Lcom/bytedance/android/live/profit/fansclub/FansClubEvent$EcomFansClubEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1635510sYM c1635510sYM) {
            invoke2(c1635510sYM);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1635510sYM p0) {
            int level;
            int i;
            Intrinsics.checkNotNullParameter(p0, "p0");
            FansClubRepository fansClubRepository = ((FansClubDataService) this.receiver).b;
            fansClubRepository.getClass();
            C17XJ c17xj = new C17XJ();
            IEcomFansClubMessage.IUserInfo iUserInfo = p0.LIZ;
            boolean z = false;
            if (iUserInfo != null) {
                level = iUserInfo.getLevel();
            } else {
                level = 0;
            }
            c17xj.LIZ = level;
            C17XJ c17xj2 = ((C17XG) fansClubRepository.f6044m.c).LIZ;
            if (c17xj2 != null) {
                i = c17xj2.LIZIZ;
            } else {
                i = 0;
            }
            c17xj.LIZIZ = i;
            if (p0.LIZIZ != 3) {
                z = true;
            }
            c17xj.LIZJ = z;
            C17XG c17xg = new C17XG();
            c17xg.LIZ = c17xj;
            C17XG c17xg2 = (C17XG) fansClubRepository.f6044m.c;
            c17xg.LIZIZ = c17xg2.LIZIZ;
            c17xg.LIZJ = c17xg2.LIZJ;
            fansClubRepository.l.LIZJ(c17xg);
        }
    }

    /* renamed from: com.bytedance.android.live.profit.fansclub.FansClubDataService$onStart$3, reason: invalid class name */
    /* loaded from: classes27.dex */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<C1635680sYd, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, FansClubDataService.class, "processSubscribeInfo", "processSubscribeInfo(Lcom/bytedance/android/live/profit/fansclub/FansClubEvent$SubscribeInfo;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1635680sYd c1635680sYd) {
            invoke2(c1635680sYd);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1635680sYd p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            InterfaceC1576830r1i interfaceC1576830r1iLIZIZ = C1635710sYg.LIZ(((FansClubDataService) this.receiver).c).LIZIZ();
            if (interfaceC1576830r1iLIZIZ != null) {
                interfaceC1576830r1iLIZIZ.lf0("im");
            }
            InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
            if (interfaceC1635730sYiLJIIIIZZ != null) {
                interfaceC1635730sYiLJIIIIZZ.io();
            }
        }
    }

    public FansClubDataService(InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 roomMessageService, FansClubRepository repository, InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = roomDataService;
        this.b = repository;
        this.c = inst;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        FansClubIMDataSource fansClubIMDataSource = new FansClubIMDataSource(roomMessageService);
        RxUtilKt.LIZIZ(fansClubIMDataSource, compositeDisposable);
        PublishSubject publishSubject = fansClubIMDataSource.c;
        this.f = publishSubject;
        Observable observableFilter = publishSubject.filter(new C17XI(new FansClubDataService$onSelfEvent$1(this)));
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        this.g = observableFilter;
    }
}
