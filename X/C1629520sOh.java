package X;

import io.reactivex.Completable;
import io.reactivex.MaybeSource;

/* renamed from: X.0sOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629520sOh<T> extends Completable implements InterfaceC1629530sOi<T> {
    public final MaybeSource<T> a;

    @Override // X.InterfaceC1629530sOi
    public final C1629550sOk LIZ() {
        final MaybeSource<T> maybeSource = this.a;
        return new AbstractC1629590sOo<T, T>(maybeSource) { // from class: X.0sOk
            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.LIZLLL(new C1629540sOj(interfaceC1629370sOS));
            }
        };
    }

    public C1629520sOh(MaybeSource<T> maybeSource) {
        this.a = maybeSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.LIZLLL(new C1629510sOg(interfaceC1629260sOH));
    }
}
