package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222617uf implements C07VH {
    public final InterfaceC21150317j0 a;
    public final CompositeDisposable b;
    public final BehaviorSubject<C21223817ur> c;

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(this.a.observeAvailableDiamonds(true, null).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 441), 778)), this.b);
    }

    public C21222617uf(InterfaceC21150317j0 walletService) {
        Intrinsics.checkNotNullParameter(walletService, "walletService");
        this.a = walletService;
        this.b = new CompositeDisposable();
        BehaviorSubject<C21223817ur> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C21223817ur(walletService.getCoinImage(), 0L));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.c = behaviorSubjectCreateDefault;
    }
}
