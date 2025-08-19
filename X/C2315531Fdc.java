package X;

import bytekn.foundation.concurrent.lock.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315531Fdc {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final C2316031FeQ LIZIZ = new C2316031FeQ();

    public final void LIZ(Function0<Unit> run) {
        Intrinsics.checkNotNullParameter(run, "run");
        this.LIZ.setValue(true);
        run.invoke();
        C2316031FeQ c2316031FeQ = this.LIZIZ;
        synchronized (c2316031FeQ.LIZ) {
            c2316031FeQ.LIZ.notifyAll();
        }
    }

    public final void LIZIZ(Function0<Unit> run) {
        Intrinsics.checkNotNullParameter(run, "run");
        if (this.LIZ.getValue()) {
            return;
        }
        run.invoke();
        this.LIZIZ.LIZ();
    }
}
