package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS123S0000000_30;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.ai.api.model.RechargeCacheConfig;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.deal.Entrance;
import com.bytedance.android.live.recharge.deal.FetchFrom;
import com.bytedance.android.live.recharge.service.RechargeRoomService$initMessageManager$1;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21144517i4 implements C07VH, C17W3 {
    public final InterfaceC1641580si9 a;
    public final CompositeDisposable b;
    public final RechargeCacheConfig c;
    public boolean d;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
        this.d = false;
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
        if (this.d) {
            return;
        }
        this.d = true;
        C21145017i9 c21145017i9LJJJJL = C21160317kc.LIZJ(C21163017l3.LIZIZ()).LJJJJL();
        InterfaceC21147217iV interfaceC21147217iV = C21145217iB.LIZ;
        if (interfaceC21147217iV.getEnableCache() && !C21144917i8.LIZ(c21145017i9LJJJJL)) {
            int cacheReqEntrance = interfaceC21147217iV.getCacheReqEntrance();
            FetchFrom fetchFrom = FetchFrom.PreFetch;
            if (cacheReqEntrance != fetchFrom.getValue()) {
                FetchFrom fetchFrom2 = FetchFrom.RechargePanel;
                if (cacheReqEntrance == fetchFrom2.getValue()) {
                    fetchFrom = fetchFrom2;
                }
            }
            Single<InterfaceC21156717k2> singleLIZLLL = C21160317kc.LIZJ(C21163017l3.LIZIZ()).LIZLLL(new C21144217i1(0L, Entrance.Recharge, fetchFrom));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(singleLIZLLL.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 94), 250), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(57), 251)), this.b);
        }
    }

    @Override // X.C17W3
    public final void LJIILL() {
        Flowable<C1485580oeX> flowableCurrentUserStateChange = ((C17PT) C658270Pl8.LIZ(C17PT.class)).currentUserStateChange();
        final AObjectS134S0000000_43 aObjectS134S0000000_43 = new AObjectS134S0000000_43(55);
        RxUtilKt.LIZIZ(flowableCurrentUserStateChange.LJIILJJIL(new Predicate() { // from class: X.17Yo
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object p0) {
                Function1 function1 = aObjectS134S0000000_43;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Boolean) function1.invoke(p0)).booleanValue();
            }
        }).LJJIJLIJ(1L).LJJIJ(new AConsumerS117S0100000_30((Object) new AObjectS123S0000000_30(2), 570)), this.b);
        if (this.c.getEnablePreFetch()) {
            Observable<Long> observableTimer = Observable.timer(this.c.getPreFetchDelay(), TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 95), 246)), this.b);
        }
        if (((C1427620n93) C21146617iP.LJIIL.getValue(null, C21146617iP.LIZ[11])).LIZIZ()) {
            InterfaceC1641580si9 interfaceC1641580si9 = this.a;
            C2481609hD.LIZIZ.getClass();
            RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJIIJZLJL, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new RechargeRoomService$initMessageManager$1(this), 247)), this.b);
        }
    }

    public C21144517i4(InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = roomMessageService;
        this.b = new CompositeDisposable();
        this.c = C21146617iP.LIZJ();
    }
}
