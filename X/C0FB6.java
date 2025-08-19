package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FB6, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FB6 {
    public Function1<? super C0FB6, Unit> LIZ;

    public abstract void LIZ(InterfaceC388360F4l interfaceC388360F4l);

    public Function1<C0FB6, Unit> LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ() {
        Function1<C0FB6, Unit> function1LIZIZ = LIZIZ();
        if (function1LIZIZ != null) {
            function1LIZIZ.invoke(this);
        }
    }

    public void LIZLLL(Function1<? super C0FB6, Unit> function1) {
        this.LIZ = function1;
    }
}
