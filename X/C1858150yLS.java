package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yLS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858150yLS implements Function1<C1835810xlQ, Unit> {
    public final Function1<C1858160yLT, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1858150yLS(Function1<? super C1858160yLT, Unit> function1) {
        this.a = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(C1835810xlQ c1835810xlQ) {
        C1835810xlQ c1835810xlQ2 = c1835810xlQ;
        C1858160yLT c1858160yLT = new C1858160yLT();
        if (c1835810xlQ2 == null) {
            c1858160yLT.LIZ = 0;
            Function1<C1858160yLT, Unit> function1 = this.a;
            if (function1 != null) {
                function1.invoke(c1858160yLT);
            }
        } else {
            c1858160yLT.LIZLLL = c1835810xlQ2.LIZLLL;
            c1858160yLT.LJ = c1835810xlQ2.LJ;
            c1858160yLT.LIZ = c1835810xlQ2.LIZ;
            c1858160yLT.LJFF = c1835810xlQ2.LJFF;
            c1858160yLT.LIZIZ = c1835810xlQ2.LIZIZ;
            c1858160yLT.LIZJ = c1835810xlQ2.LIZJ;
            Function1<C1858160yLT, Unit> function12 = this.a;
            if (function12 != null) {
                function12.invoke(c1858160yLT);
            }
        }
        return Unit.INSTANCE;
    }
}
