package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17sA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21207117sA implements C07VH {
    public final InterfaceC21207317sC a;
    public final InterfaceC1636450sZs b;
    public final CompositeDisposable c;
    public final BehaviorSubject<C21207517sE> d;
    public final BehaviorSubject<C21207217sB> e;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.W31();
        this.a.Z3();
        DisposableKt.bind(this.a.iT().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 439), 776)), this.c);
        DisposableKt.bind(this.a.observePayGrade().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 440), 777)), this.c);
    }

    public C21207117sA(InterfaceC21207317sC profitService, InterfaceC1636450sZs roomDataService) {
        Intrinsics.checkNotNullParameter(profitService, "profitService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = profitService;
        this.b = roomDataService;
        this.c = new CompositeDisposable();
        BehaviorSubject<C21207517sE> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C21207517sE());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.d = behaviorSubjectCreateDefault;
        BehaviorSubject<C21207217sB> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(new C21207217sB());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(value)");
        this.e = behaviorSubjectCreateDefault2;
    }
}
