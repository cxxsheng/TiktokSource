package X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.1A7X, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7X implements Iterator<C2178431A7i> {
    public final Iterator<C1A7M> a;
    public C2178431A7i b;
    public C2178431A7i c;
    public final /* synthetic */ C1A7I d;

    @Override // java.util.Iterator
    public final C2178431A7i next() {
        if (hasNext()) {
            C2178431A7i c2178431A7i = this.b;
            this.c = c2178431A7i;
            this.b = null;
            return c2178431A7i;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        C2178431A7i c2178431A7i = this.c;
        if (c2178431A7i != null) {
            try {
                this.d.LJIILL(c2178431A7i.a);
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.c = null;
                throw th;
            }
            this.c = null;
            return;
        }
        throw new IllegalStateException("remove() before next()");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        synchronized (this.d) {
            if (this.d.o) {
                return false;
            }
            while (this.a.hasNext()) {
                C2178431A7i c2178431A7iLIZ = this.a.next().LIZ();
                if (c2178431A7iLIZ != null) {
                    this.b = c2178431A7iLIZ;
                    return true;
                }
            }
            return false;
        }
    }

    public C1A7X(C1A7I c1a7i) {
        this.d = c1a7i;
        this.a = new ArrayList(c1a7i.k.values()).iterator();
    }
}
