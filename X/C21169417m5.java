package X;

import Y.ACallableS430S0100000_43;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS109S0000000_15;
import Y.AObjectS1S0100100_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17m5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21169417m5 implements C07VH, InterfaceC21181817o5 {
    public final InterfaceC21144717i6 a;
    public final InterfaceC647230PKc b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21181817o5
    public final Observable<InterfaceC21165717lU> createCustomDeal(InterfaceC21177117nK param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCustomDeal called on thread ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C21223317um.LIZ("Recharge/AioRechargeDealService", StringBuilderCache.release(sb));
        Single<R> map = C21144817i7.LIZ(this.a).map(new AFunctionS475S0100000_43((Object) new AObjectS1S0100100_43(param.getCustomPrice(), param, 0), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Observable observableDefer = Observable.defer(new ACallableS430S0100000_43(map, 2));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        Observable<InterfaceC21165717lU> observableDoOnDispose = observableDefer.map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 43), 2)).doOnSubscribe(new AConsumerS102S0100000_15((Object) new AObjectS109S0000000_15(0), 1)).doOnDispose(new Action() { // from class: X.0P9Z
            @Override // io.reactivex.functions.Action
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createCustomDeal unsubscribed on thread ");
                sb2.append(ThreadMethodProxy.currentThread().getName());
                C21223317um.LIZ("Recharge/AioRechargeDealService", StringBuilderCache.release(sb2));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    public C21169417m5(InterfaceC21144717i6 dealRepository, InterfaceC647230PKc tokenManager) {
        Intrinsics.checkNotNullParameter(dealRepository, "dealRepository");
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.a = dealRepository;
        this.b = tokenManager;
    }
}
