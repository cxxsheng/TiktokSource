package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FBT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FBT extends C0FK7 implements C0FKV {
    public boolean n;
    public final boolean o = false;
    public Function1<? super C0F8F, Unit> p;

    @Override // X.C0FKV
    public final boolean LJIILLIIL() {
        return this.o;
    }

    @Override // X.C0FKV
    public final boolean LJLJLLL() {
        return this.n;
    }

    @Override // X.C0FKV
    public final void LJJZZIII(C0FLM c0flm) {
        this.p.invoke(c0flm);
    }

    public C0FBT(boolean z, Function1 function1) {
        this.n = z;
        this.p = function1;
    }
}
