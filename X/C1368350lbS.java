package X;

import Y.AOSubscribeS774S0100000_29;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368350lbS extends AbstractC413570G3k<C1368300lbN> implements C0G4H {
    public final InterfaceC1368380lbV LIZ;

    public C1368350lbS() {
        C1368370lbU localFilterManager = C1368360lbT.LIZ;
        Intrinsics.checkNotNullParameter(localFilterManager, "localFilterManager");
        this.LIZ = localFilterManager;
    }

    @Override // X.C0G4Y
    public final Observable<C1368300lbN> LJFF() {
        Observable<C1368300lbN> observableCreate = Observable.create(new AOSubscribeS774S0100000_29(this, 3));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
