package X;

import java.io.Closeable;

/* renamed from: X.0zIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894870zIg implements Closeable {
    public final Object a = new Object();
    public C1894850zIe b;
    public Runnable c;
    public boolean d;

    public final void LIZ() {
        synchronized (this.a) {
            if (!this.d) {
                this.c.run();
                close();
            } else {
                throw new IllegalStateException("Object already closed");
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.LIZLLL(this);
            this.b = null;
            this.c = null;
        }
    }

    public C1894870zIg(C1894850zIe c1894850zIe, Runnable runnable) {
        this.b = c1894850zIe;
        this.c = runnable;
    }
}
