package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class CallableC1232880i4x implements Callable<Unit> {
    public final int a;
    public final List<Runnable> b;

    @Override // java.util.concurrent.Callable
    public final Unit call() {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        return Unit.INSTANCE;
    }

    public CallableC1232880i4x(C1237680iCh assembler, int i) {
        Intrinsics.checkNotNullParameter(assembler, "assembler");
        this.a = i;
        this.b = new ArrayList();
    }
}
