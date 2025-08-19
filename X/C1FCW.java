package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCW, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCW implements InterfaceC700950RUs {
    public InterfaceC699930RQu LIZ;
    public Function1<? super InterfaceC700950RUs, Unit> LIZIZ;

    @Override // X.InterfaceC700950RUs
    public final void logger() {
        C0RQ1 logger = C0RQ1.LIZ;
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZ = logger;
    }

    @Override // X.InterfaceC700950RUs
    public final InterfaceC699930RQu getLogger() {
        if (this.LIZIZ != null) {
            synchronized (this) {
                Function1<? super InterfaceC700950RUs, Unit> function1 = this.LIZIZ;
                if (function1 != null) {
                    Intrinsics.checkNotNull(function1);
                    function1.invoke(this);
                }
                this.LIZIZ = null;
            }
        }
        return this.LIZ;
    }
}
