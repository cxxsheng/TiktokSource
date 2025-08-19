package X;

import Y.AFunctionS241S0000000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.platform.business.api.ExchangeApi;
import com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17mO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21171317mO implements InterfaceC21145817iH {
    public static final C21171317mO LIZ = new C21171317mO();
    public static final C21158117kG LIZIZ;
    public static final C21158117kG LIZJ;

    @Override // X.InterfaceC21145817iH
    public final C21158117kG LIZ() {
        return LIZJ;
    }

    static {
        C21158117kG c21158117kG = new C21158117kG(new C17O8() { // from class: X.17pA
            @Override // X.C17O8
            public final ExchangeInfo LIZ() {
                return new ExchangeInfo(-1, -1, false, null, 0, 0, 0, 0, 0, 0, false, false, 0, false, -1L);
            }
        });
        LIZIZ = c21158117kG;
        LIZJ = c21158117kG;
    }

    @Override // X.InterfaceC21145817iH
    public final BehaviorSubject LIZIZ() {
        Observable observableEmpty;
        int i;
        C21223317um.LIZ("Incentive/UserIncomeRepository", "updateIncomeInfo begin");
        if (C21178417nX.LIZJ) {
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            if (C17OA.LIZ() != 0) {
                i = 1;
            } else {
                i = 0;
            }
            c1635670sYc.LIZ("exchange_type", Integer.valueOf(i).toString());
            Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet_api/get_user_income/", TypesJVMKt.getJavaType(Reflection.typeOf(IIncomeBalanceInfoDy.class)), C21171817mT.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS241S0000000_43(0));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            observableEmpty = map.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(123), 82));
            Intrinsics.checkNotNull(observableEmpty);
        } else if (C1641000shD.LIZJ()) {
            observableEmpty = ((ExchangeApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(ExchangeApi.class)).getHSExchangeInfo("https://polaris.zijieapi.com/luckycat/polaris/wallet/marketing/v1/exchange/info", "flame_exchange_dou_coin", "20009").map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(124), 79));
            Intrinsics.checkNotNull(observableEmpty);
        } else if (C21178417nX.LIZ) {
            observableEmpty = Observable.empty();
            Intrinsics.checkNotNull(observableEmpty);
        } else {
            throw new IllegalArgumentException("get_user_income API is not implemented yet");
        }
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        RxUtilKt.LJ(observableEmpty).doOnEach(new Observer<C17O8>() { // from class: X.17mN
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(C17O8 t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C21223317um.LIZ("Incentive/UserIncomeRepository", "updateIncomeInfo success");
                C21171317mO.LIZIZ.setValue(t2);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C21223317um.LIZIZ("Incentive/UserIncomeRepository", "updateIncomeInfo error", e);
                C1481450oXs.LIZ().getClass();
                InterfaceC21150917j6 interfaceC21150917j6LIZ = C21154617jh.LIZ();
                if (interfaceC21150917j6LIZ != null) {
                    interfaceC21150917j6LIZ.EA();
                    C1636910sac c1636910sac = C1636910sac.LIZ;
                    if (c1636910sac != null) {
                        c1636910sac.LIZ(e);
                    }
                }
            }
        }).subscribe(behaviorSubjectCreate);
        return behaviorSubjectCreate;
    }
}
