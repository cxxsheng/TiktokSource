package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.incentive.balance.gemstone.MyIncomeResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.subjects.MaybeSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21189417pJ implements InterfaceC21180817nv {
    public static final C21189417pJ LIZ = new C21189417pJ();
    public static Long LIZIZ;
    public static final PublishSubject<Long> LIZJ;
    public static final C21188917pE LIZLLL;

    @Override // X.InterfaceC21180817nv
    public final AbstractC21185717oi LIZIZ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC21180817nv
    public final Long LIZJ() {
        if (LIZIZ == null) {
            C21223317um.LJ("Incentive/GemstoneBalanceProvider", "gemstone balance is unknown", null);
        }
        return LIZIZ;
    }

    static {
        PublishSubject<Long> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZJ = publishSubjectCreate;
        LIZLLL = C21188917pE.LIZ;
    }

    @Override // X.InterfaceC21180817nv
    public final Observable LIZLLL() {
        Observable observableDistinctUntilChanged = Observable.defer(new Callable() { // from class: X.17pL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Long l = C21189417pJ.LIZIZ;
                if (l != null) {
                    return C21189417pJ.LIZJ.startWith((PublishSubject<Long>) l);
                }
                return C21189417pJ.LIZJ;
            }
        }).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "distinctUntilChanged(...)");
        return observableDistinctUntilChanged;
    }

    @Override // X.InterfaceC21180817nv
    public final Observable<Long> LIZ(C21190417pT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBalance begin, reason = ");
        sb.append(request.LIZ);
        C21223317um.LIZ("Incentive/GemstoneBalanceProvider", StringBuilderCache.release(sb));
        MaybeSubject maybeSubjectCreate = MaybeSubject.create();
        Intrinsics.checkNotNullExpressionValue(maybeSubjectCreate, "create(...)");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        c1643180skj.LIZIZ("req_from", String.valueOf(1));
        Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/growth/task_center/my_income/", TypesJVMKt.getJavaType(Reflection.typeOf(MyIncomeResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(118), 74));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        RxUtilKt.LJ(map).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(maybeSubjectCreate, 234), 468), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(maybeSubjectCreate, 235), 469));
        Observable observableLJIILLIIL = maybeSubjectCreate.LJIILLIIL();
        Intrinsics.checkNotNullExpressionValue(observableLJIILLIIL, "toObservable(...)");
        return observableLJIILLIIL;
    }
}
