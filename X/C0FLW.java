package X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.0FLW, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FLW extends C0FK7 implements C0FLF {
    public Function1<? super C8222032z, Boolean> n;
    public Function1<? super C8222032z, Boolean> o;

    @Override // X.C0FLF
    public final boolean LJIILJJIL(C8222032z c8222032z) {
        Function1<? super C8222032z, Boolean> function1 = this.o;
        if (function1 != null) {
            return function1.invoke(c8222032z).booleanValue();
        }
        return false;
    }

    @Override // X.C0FLF
    public final boolean LJIJJ(C8222032z c8222032z) {
        Function1<? super C8222032z, Boolean> function1 = this.n;
        if (function1 != null) {
            return function1.invoke(c8222032z).booleanValue();
        }
        return false;
    }

    public C0FLW(Function1<? super C8222032z, Boolean> function1, Function1<? super C8222032z, Boolean> function12) {
        this.n = function1;
        this.o = function12;
    }
}
