package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852610yCW<T> {
    public final Function0<T> LIZ;
    public T LIZIZ;
    public volatile boolean LIZJ;

    public final void LIZ() {
        if (this.LIZJ) {
            return;
        }
        synchronized (this) {
            if (this.LIZJ) {
                return;
            }
            this.LIZIZ = this.LIZ.invoke();
            this.LIZJ = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1852610yCW(Function0<? extends T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }
}
