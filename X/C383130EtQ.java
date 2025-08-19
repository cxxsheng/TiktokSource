package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EtQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383130EtQ<T> implements InterfaceC383090EtM<C382600EsZ<T>> {
    public final Observable<C382600EsZ<T>> LIZ;

    @Override // X.InterfaceC383090EtM
    public final Observable<C382600EsZ<T>> LIZ() {
        return this.LIZ;
    }

    public C383130EtQ(Observable<C382600EsZ<T>> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
    }
}
