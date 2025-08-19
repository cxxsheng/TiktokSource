package X;

import io.reactivex.Flowable;
import org.reactivestreams.Publisher;

/* renamed from: X.0sRC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631070sRC<T> extends Flowable<T> {
    public final Publisher<? extends T> b;

    public C1631070sRC(Publisher<? extends T> publisher) {
        this.b = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.subscribe(interfaceC1631510sRu);
    }
}
