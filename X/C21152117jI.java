package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.recharge.deal.Entrance;
import com.bytedance.android.live.recharge.deal.FetchFrom;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17jI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21152117jI implements C07VH, InterfaceC21152217jJ {
    public final C21152417jL a;
    public final InterfaceC21144717i6 b;
    public final InterfaceC21145717iG c;
    public final CompositeDisposable d;
    public boolean e;

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
        this.e = false;
    }

    @Override // X.InterfaceC21152217jJ
    public final BehaviorObservable<C21165417lR> observeDealSet() {
        boolean z;
        C21158117kG c21158117kG = this.a.LJFF;
        if (c21158117kG.LIZIZ != C21165017lN.LIZIZ && !this.e) {
            z = true;
        } else {
            z = false;
        }
        Observable map = C21180417nr.LIZ(c21158117kG, z).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(135), 85));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return new BehaviorObservableImpl(map);
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c.LJJJJJ(new C11II("recharge_panel", null));
        C21171317mO.LIZ.LIZIZ();
        if (Intrinsics.areEqual(this.a.LJFF.LIZIZ, C21165017lN.LIZIZ)) {
            C21223317um.LIZLLL("Recharge/RechargePanelDataUseCase", "cache miss, request deal set");
            requestDealSet();
            return;
        }
        this.e = true;
        C21223317um.LIZLLL("Recharge/RechargePanelDataUseCase", "cache hit");
        InterfaceC21147217iV interfaceC21147217iV = C21145217iB.LIZ;
        if (interfaceC21147217iV.getEnableCache() && interfaceC21147217iV.getEnableRefreshCacheOnEnterPanel()) {
            this.b.LIZLLL(new C21144217i1(0L, Entrance.Recharge, FetchFrom.RechargePanel));
        }
        LIZ((InterfaceC21156717k2) this.a.LJFF.LIZIZ, true);
    }

    @Override // X.InterfaceC21152217jJ
    public final void requestDealSet() {
        C21155217jn c21155217jn = this.a.LIZ;
        InterfaceC21144717i6 interfaceC21144717i6 = this.b;
        C21144217i1 c21144217i1 = new C21144217i1(c21155217jn.LIZLLL * 10, Entrance.Recharge, FetchFrom.RechargePanel);
        C21149917iw.LIZ(c21144217i1, c21155217jn);
        Single<InterfaceC21156717k2> singleLIZLLL = interfaceC21144717i6.LIZLLL(c21144217i1);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Single<InterfaceC21156717k2> singleSubscribeOn = singleLIZLLL.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        DisposableKt.bind(singleSubscribeOn.observeOn(schedulerMainThread).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 258), 86)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 259), 507), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 260), 508)), this.d);
    }

    public final void LIZ(InterfaceC21156717k2 interfaceC21156717k2, boolean z) {
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        InterfaceC21145317iC interfaceC21145317iC = (InterfaceC21145317iC) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC21145317iC.class));
        C21155217jn c21155217jn = this.a.LIZ;
        long jLongValue = ((Number) this.c.LIZJ().getValue()).longValue();
        List<C21156817k3> listLIZJ = interfaceC21156717k2.LIZJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
        Iterator<T> it = listLIZJ.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C21156817k3) it.next()).LIZJ));
        }
        interfaceC21145317iC.LJIIIZ(new C17QE(c21155217jn, jLongValue, arrayList, z));
    }

    public C21152117jI(C21152417jL panelContext, InterfaceC21144717i6 dealRepository, InterfaceC21145717iG walletBalanceService) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(dealRepository, "dealRepository");
        Intrinsics.checkNotNullParameter(walletBalanceService, "walletBalanceService");
        this.a = panelContext;
        this.b = dealRepository;
        this.c = walletBalanceService;
        this.d = new CompositeDisposable();
    }
}
