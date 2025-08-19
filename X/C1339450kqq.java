package X;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339450kqq implements AutoCloseable {
    public final AtomicReference<Function0<Unit>> a = new AtomicReference<>();
    public final /* synthetic */ C1339460kqr b;

    @Override // java.lang.AutoCloseable
    public final void close() {
        Function0<Unit> function0 = this.a.get();
        if (function0 == null) {
            return;
        }
        AtomicReference<Function0<Unit>> atomicReference = this.a;
        while (!atomicReference.compareAndSet(function0, null)) {
            if (atomicReference.get() != function0) {
                return;
            }
        }
        this.b.a.remove(function0);
    }

    public C1339450kqq(C1339460kqr c1339460kqr) {
        this.b = c1339460kqr;
    }

    public final void LIZ(Function0<Unit> dispose) {
        Intrinsics.checkNotNullParameter(dispose, "dispose");
        AtomicReference<Function0<Unit>> atomicReference = this.a;
        while (!atomicReference.compareAndSet(null, dispose)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        this.b.a.add(dispose);
    }
}
