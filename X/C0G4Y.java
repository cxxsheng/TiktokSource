package X;

import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4Y, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C0G4Y<V, RESP> extends AbstractFetcher<Unit, V, Unit, RESP> implements InterfaceC413760G4d<V, RESP> {
    public abstract Observable<RESP> LJFF();

    @Override // X.InterfaceC413760G4d
    public final Observable<RESP> request() {
        return request(Unit.INSTANCE);
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Unit convertKeyActual(Unit req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Unit req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return LJFF();
    }
}
