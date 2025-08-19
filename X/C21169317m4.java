package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS76S0400000_43;
import android.content.Context;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.order.aio.BuyDiamondException;
import com.bytedance.android.live.recharge.order.aio.OrderResultCode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.ReplaySubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17m4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21169317m4 implements C07VH, InterfaceC21181917o6, AnonymousClass0782 {
    public final InterfaceC21144717i6 a;
    public final InterfaceC21182517oC b;
    public final InterfaceC647230PKc c;
    public final InterfaceC21163617l9 d;
    public final CompositeDisposable e;
    public final PublishSubject<InterfaceC21171617mR> f;
    public final PublishSubject g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.dispose();
    }

    @Override // X.InterfaceC21181917o6
    public final Observable<C21181317o0> buyDiamond(InterfaceC21171617mR request) {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            this.f.onNext(request);
            return LJJLIIIJLLLLLLLZ(request);
        } catch (BuyDiamondException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.ord.aio.aio4", "buydia1", "com/bytedance/android/live/recharge/order/aio/BuyDiamondException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buyDiamond fail, exception = ");
            sb.append(e);
            C21223317um.LJ("AioRechargeOrderService", StringBuilderCache.release(sb), null);
            Observable<C21181317o0> observableJust = Observable.just(e.toBuyDiamondResponse());
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [X.17m3] */
    public final ReplaySubject LJJLIIIJLLLLLLLZ(InterfaceC21171617mR interfaceC21171617mR) {
        Context contextLLLLIIL;
        Single map;
        final InterfaceC21157517kA interfaceC21157517kALIZ = C21154017jb.LIZ();
        InterfaceC21163617l9 interfaceC21163617l9 = this.d;
        if (interfaceC21157517kALIZ != null) {
            contextLLLLIIL = interfaceC21157517kALIZ.LLLLIIL();
        } else {
            contextLLLLIIL = null;
        }
        interfaceC21163617l9.LIZIZ(contextLLLLIIL);
        if (interfaceC21171617mR.getDeal() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buyDiamond, deal = ");
            sb.append(interfaceC21171617mR.getDeal());
            C21223317um.LIZLLL("AioRechargeOrderService", StringBuilderCache.release(sb));
            InterfaceC647230PKc interfaceC647230PKc = this.c;
            InterfaceC21165717lU deal = interfaceC21171617mR.getDeal();
            Intrinsics.checkNotNull(deal);
            map = Single.just(C647240PKd.LIZ(interfaceC647230PKc, deal));
            Intrinsics.checkNotNullExpressionValue(map, "just(...)");
        } else if (interfaceC21171617mR.getCustomPrice() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buyDiamond, customPrice = ");
            sb2.append(interfaceC21171617mR.getCustomPrice());
            C21223317um.LIZLLL("AioRechargeOrderService", StringBuilderCache.release(sb2));
            map = C21144817i7.LIZ(this.a).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(interfaceC21171617mR, 166), 63));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("buyDiamond, dealId = ");
            sb3.append(interfaceC21171617mR.getDealId());
            C21223317um.LIZLLL("AioRechargeOrderService", StringBuilderCache.release(sb3));
            map = C21144817i7.LIZ(this.a).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(interfaceC21171617mR, 167), 64));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        }
        Single map2 = map.map(new AFunctionS475S0100000_43((Object) new AObjectS204S0200000_43(this, interfaceC21171617mR, 27), 62));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        final ReplaySubject replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        final ?? r1 = new Function2() { // from class: X.17m3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InterfaceC21159217kR<Order> interfaceC21159217kRLJFF;
                ReplaySubject replaySubject = replaySubjectCreate;
                C21169317m4 c21169317m4 = this;
                InterfaceC21157517kA interfaceC21157517kA = interfaceC21157517kALIZ;
                Order order = (Order) obj;
                Throwable th = (Throwable) obj2;
                if (th != null) {
                    replaySubject.onError(th);
                } else {
                    Intrinsics.checkNotNull(order);
                    c21169317m4.getClass();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("dispatch intermediate result code ");
                    OrderResultCode orderResultCode = OrderResultCode.Submitted;
                    sb4.append(orderResultCode);
                    C21223317um.LIZLLL("AioRechargeOrderService", StringBuilderCache.release(sb4));
                    C21181317o0 c21181317o0 = new C21181317o0();
                    c21181317o0.LJ(orderResultCode);
                    replaySubject.onNext(c21181317o0);
                    Intrinsics.checkNotNullExpressionValue(C21180417nr.LIZ(order.getState(), true).filter(new C21185617oh()).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new AObjectS76S0400000_43(order, order, c21169317m4, replaySubject, 3), 339)), "subscribe(...)");
                    if (interfaceC21157517kA != null && (interfaceC21159217kRLJFF = interfaceC21157517kA.LJFF()) != null) {
                        interfaceC21159217kRLJFF.setValue(order);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        DisposableKt.bind(map2.subscribe(new BiConsumer() { // from class: X.17oz
            @Override // io.reactivex.functions.BiConsumer
            public final void accept(Object obj, Object obj2) {
                r1.invoke(obj, obj2);
            }
        }), this.e);
        return replaySubjectCreate;
    }

    public static C21181317o0 LJJLIIJ(int i, String str) {
        C21181317o0 c21181317o0 = new C21181317o0();
        c21181317o0.LJ(OrderResultCode.Failure);
        c21181317o0.LIZIZ(i);
        c21181317o0.LIZJ(str);
        return c21181317o0;
    }

    public C21169317m4(InterfaceC21144717i6 dealRepository, InterfaceC21182517oC orderService, InterfaceC647230PKc tokenManager, InterfaceC21163617l9 envService) {
        Intrinsics.checkNotNullParameter(dealRepository, "dealRepository");
        Intrinsics.checkNotNullParameter(orderService, "orderService");
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        Intrinsics.checkNotNullParameter(envService, "envService");
        this.a = dealRepository;
        this.b = orderService;
        this.c = tokenManager;
        this.d = envService;
        this.e = new CompositeDisposable();
        PublishSubject<InterfaceC21171617mR> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f = publishSubjectCreate;
        this.g = publishSubjectCreate;
    }
}
