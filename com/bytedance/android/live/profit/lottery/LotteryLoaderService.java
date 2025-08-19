package com.bytedance.android.live.profit.lottery;

import X.C07VH;
import X.C17W3;
import X.C183P;
import X.C21070117Qq;
import X.C21071917Ri;
import X.C21234017wV;
import X.InterfaceC1640640sgd;
import X.InterfaceC1642330sjM;
import com.bytedance.android.live.profit.lottery.LotteryScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LotteryLoaderService implements C07VH, C17W3 {
    public final RevenueInstanceScope a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1640640sgd c;
    public LotteryScope d;
    public Disposable e;

    @Override // X.C17W3
    public final void LJIILL() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LotteryScope lotteryScope = this.d;
        if (lotteryScope != null && C21234017wV.LIZIZ(lotteryScope)) {
            C21234017wV.LIZJ(lotteryScope);
        }
        this.d = null;
        this.e.dispose();
    }

    @Override // X.C17W3
    public final void LIZ() {
        if (!this.b.k6().isMediaRoom() && !this.c.ye1() && C21071917Ri.LJ().LIZ == 1 && this.d == null) {
            Pair pairLIZ = C183P.LIZ(AFLambdaS341S0000000_43.get$arr$(31));
            C21070117Qq c21070117Qq = (C21070117Qq) pairLIZ.getFirst();
            Disposable disposable = (Disposable) pairLIZ.getSecond();
            LotteryScope.__ScopeImpl __scopeimpl = new LotteryScope.__ScopeImpl(this.a);
            __scopeimpl.setLotteryContext(c21070117Qq);
            __scopeimpl.__buildScope();
            this.e = disposable;
            C21234017wV.LIZ(__scopeimpl);
            this.d = __scopeimpl;
        }
    }

    public LotteryLoaderService(RevenueInstanceScope instanceScope, InterfaceC1642330sjM roomDataService, InterfaceC1640640sgd vsService) {
        Intrinsics.checkNotNullParameter(instanceScope, "instanceScope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(vsService, "vsService");
        this.a = instanceScope;
        this.b = roomDataService;
        this.c = vsService;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.e = emptyDisposable;
    }
}
