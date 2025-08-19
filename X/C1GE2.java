package X;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GE2, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GE2<C, D> {
    public final List<C1GE3<C, D>> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Throwable, Unit> LIZJ;
    public final AtomicInteger LIZLLL;
    public volatile int LJ;

    public C1GE2(List processors) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        this.LIZ = processors;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = new AtomicInteger(0);
    }

    public final D LIZIZ(C c) {
        if (((this.LJ != 0 || !this.LIZLLL.compareAndSet(0, 1)) && this.LIZLLL.get() != 1) || this.LJ == this.LIZ.size()) {
            return null;
        }
        List<C1GE3<C, D>> list = this.LIZ;
        int i = this.LJ;
        this.LJ = i + 1;
        return list.get(i).LIZ(this, c);
    }

    public final void LIZ(C c) {
        Function0<Unit> function0;
        if ((this.LJ == 0 && this.LIZLLL.compareAndSet(0, 1)) || this.LIZLLL.get() == 1) {
            if (this.LJ == this.LIZ.size()) {
                if (this.LIZLLL.compareAndSet(1, 2) && (function0 = this.LIZIZ) != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            List<C1GE3<C, D>> list = this.LIZ;
            int i = this.LJ;
            this.LJ = i + 1;
            list.get(i).LIZ(this, c);
        }
    }
}
