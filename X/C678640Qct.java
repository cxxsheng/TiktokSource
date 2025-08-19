package X;

import Y.AOSubscribeS365S0200000_16;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678640Qct extends AbstractFetcher<C678150Qc6, C678590Qco, C678150Qc6, C678590Qco> {
    public final boolean LIZ = false;
    public final boolean LIZIZ = false;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return req;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<C678590Qco> requestActual(C678150Qc6 c678150Qc6) {
        C678150Qc6 req = c678150Qc6;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable<C678590Qco> observableCreate = Observable.create(new AOSubscribeS365S0200000_16(req, this, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object resp) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp;
    }
}
