package X;

import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWJ<S> implements C0DWK<S> {
    public final C0DWK<S> LIZ;

    @Override // X.C0DWK
    public final Observable<S> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C0DWK
    public final S getState() {
        return this.LIZ.getState();
    }

    public C0DWJ(C0DWK<S> realStore) {
        Intrinsics.checkNotNullParameter(realStore, "realStore");
        this.LIZ = realStore;
    }

    @Override // X.C0DWK
    public final void LIZIZ(Function1<? super S, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.LIZIZ(block);
    }

    @Override // X.C0DWK
    public final void LIZJ(Function1<? super S, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        this.LIZ.LIZJ(stateReducer);
    }

    @Override // X.C0DWK
    public final void LIZLLL(Function1<? super S, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        this.LIZ.LIZLLL(stateReducer);
    }
}
