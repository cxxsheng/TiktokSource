package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.181k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212593181k<T> implements C0EV9<T> {
    public final Lazy a;

    @Override // X.C0EV9
    public final T getValue() {
        return (T) this.a.getValue();
    }

    public C212593181k(Function0<? extends T> function0) {
        this.a = LazyKt__LazyJVMKt.lazy(function0);
    }
}
