package X;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240130iGe<D> {
    public final List<InterfaceC1240140iGf<D>> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Throwable, Unit> LIZJ;
    public final AtomicInteger LIZLLL;
    public volatile int LJ;

    public static void LIZ(C1240130iGe c1240130iGe) {
        if (c1240130iGe.LIZLLL.compareAndSet(1, -1)) {
            c1240130iGe.LIZJ.invoke(null);
        }
    }

    public final void LIZIZ(D d) {
        if ((this.LJ == 0 && this.LIZLLL.compareAndSet(0, 1)) || this.LIZLLL.get() == 1) {
            if (this.LJ == this.LIZ.size()) {
                if (this.LIZLLL.compareAndSet(1, 2)) {
                    this.LIZIZ.invoke();
                }
            } else {
                List<InterfaceC1240140iGf<D>> list = this.LIZ;
                int i = this.LJ;
                this.LJ = i + 1;
                list.get(i).LIZ(this, d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1240130iGe(List<? extends InterfaceC1240140iGf<D>> processors, Function0<Unit> completedListener, Function1<? super Throwable, Unit> failureListener) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        Intrinsics.checkNotNullParameter(completedListener, "completedListener");
        Intrinsics.checkNotNullParameter(failureListener, "failureListener");
        this.LIZ = processors;
        this.LIZIZ = completedListener;
        this.LIZJ = failureListener;
        this.LIZLLL = new AtomicInteger(0);
    }
}
