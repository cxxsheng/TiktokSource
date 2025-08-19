package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LU8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LU8<T> {
    public final Function0<T> LIZ;
    public final Function1<T, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0LU8(Function0<? extends T> get, Function1<? super T, Unit> set) {
        Intrinsics.checkNotNullParameter(get, "get");
        Intrinsics.checkNotNullParameter(set, "set");
        this.LIZ = get;
        this.LIZIZ = set;
    }
}
