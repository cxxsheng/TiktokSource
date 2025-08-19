package X;

import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17o3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21181617o3 {
    public final InterfaceC21181217nz LIZ;
    public final Observable<C21178117nU> LIZIZ;

    public C21181617o3(InterfaceC21181217nz balanceRepository, PublishSubject incomeExchangeResult) {
        Intrinsics.checkNotNullParameter(balanceRepository, "balanceRepository");
        Intrinsics.checkNotNullParameter(incomeExchangeResult, "incomeExchangeResult");
        this.LIZ = balanceRepository;
        this.LIZIZ = incomeExchangeResult;
    }
}
