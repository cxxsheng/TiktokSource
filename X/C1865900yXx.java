package X;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1865900yXx<T> implements Function0<T> {
    public final Function0<T> a;
    public final Class<T> b;
    public final String c;
    public final Lazy d;

    @Override // kotlin.jvm.functions.Function0
    public final T invoke() {
        return (T) this.d.getValue();
    }

    public void LIZ(InterfaceC1866910yZa container) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.LJII(this.b, this.c, this);
    }

    public C1865900yXx(Class clazz, String str, Function0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.a = delegate;
        this.b = clazz;
        this.c = str;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36((C1865900yXx) this, (C1865900yXx<Object>) 624));
    }
}
