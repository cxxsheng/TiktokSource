package X;

import io.reactivex.internal.operators.flowable.FlowableGroupBy;

/* renamed from: X.0sU8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632890sU8<K, T> extends AbstractC1632900sU9<K, T> {
    public static final /* synthetic */ int d = 0;
    public final FlowableGroupBy.State<T, K> c;

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.c.subscribe(interfaceC1631510sRu);
    }

    public C1632890sU8(K k, FlowableGroupBy.State<T, K> state) {
        super(k);
        this.c = state;
    }
}
