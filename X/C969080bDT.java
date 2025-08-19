package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969080bDT<T> implements InterfaceC374330EfE<T> {
    public Function1<? super T, Unit> LIZ;

    @Override // X.InterfaceC374330EfE
    public final void onChanged(T t2) {
        this.LIZ.invoke(t2);
    }

    public C969080bDT(Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }
}
