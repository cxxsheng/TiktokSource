package X;

import io.reactivex.Flowable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import org.reactivestreams.Subscription;

/* renamed from: X.0sT1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632200sT1<T> extends AbstractC1632210sT2<T, T> {
    public final Consumer<? super Subscription> c;
    public final InterfaceC1632300sTB d;
    public final Action e;

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new C1632190sT0(interfaceC1631510sRu, this.c, this.d, this.e));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1632200sT1(Flowable flowable, Consumer consumer, Action action) {
        super(flowable);
        C1632180sSz c1632180sSz = Functions.LJI;
        this.c = consumer;
        this.d = c1632180sSz;
        this.e = action;
    }
}
