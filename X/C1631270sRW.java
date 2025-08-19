package X;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;

/* renamed from: X.0sRW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631270sRW extends Completable {
    public final CompletableSource a;

    public C1631270sRW(CompletableSource completableSource) {
        this.a = completableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(interfaceC1629260sOH);
    }
}
