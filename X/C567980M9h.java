package X;

/* renamed from: X.0M9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567980M9h {
    public boolean LIZ;
    public InterfaceC567990M9i LIZIZ;
    public Object LIZJ;
    public boolean LIZLLL;

    public final boolean LIZIZ() {
        boolean z;
        synchronized (this) {
            z = this.LIZ;
        }
        return z;
    }

    public final void LIZ() {
        synchronized (this) {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            this.LIZLLL = true;
            InterfaceC567990M9i interfaceC567990M9i = this.LIZIZ;
            Object obj = this.LIZJ;
            if (interfaceC567990M9i != null) {
                try {
                    interfaceC567990M9i.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.LIZLLL = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null) {
                C567920M9b.LIZ(obj);
            }
            synchronized (this) {
                this.LIZLLL = false;
                notifyAll();
            }
        }
    }

    public final void LIZJ(InterfaceC567990M9i interfaceC567990M9i) {
        synchronized (this) {
            while (this.LIZLLL) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.LIZIZ == interfaceC567990M9i) {
                return;
            }
            this.LIZIZ = interfaceC567990M9i;
            if (this.LIZ) {
                interfaceC567990M9i.onCancel();
            }
        }
    }
}
