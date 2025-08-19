package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19778912Ka<T, R> implements C12JG<R> {
    public final InterfaceC1430280nDL<T> LIZ;
    public final Function1<T, R> LIZIZ;

    @Override // X.C12JG
    public final void cancel() {
        this.LIZ.cancel();
    }

    public final R LIZ() {
        return this.LIZIZ.invoke(this.LIZ.LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19778912Ka(InterfaceC1430280nDL<T> origin, Function1<? super T, ? extends R> transformValue) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(transformValue, "transformValue");
        this.LIZ = origin;
        this.LIZIZ = transformValue;
    }
}
