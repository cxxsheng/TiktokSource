package X;

import io.reactivex.CompletableSource;
import io.reactivex.Flowable;

/* renamed from: X.0sRH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631120sRH<T> extends Flowable<T> {
    public final CompletableSource b;

    public C1631120sRH(CompletableSource completableSource) {
        this.b = completableSource;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.subscribe(new C1631500sRt(interfaceC1631510sRu));
    }
}
