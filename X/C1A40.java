package X;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.1A40, reason: invalid class name */
/* loaded from: classes41.dex */
public abstract class C1A40 {
    public static final AbstractC2177551A3y c;
    public static final Logger d = Logger.getLogger(C1A40.class.getName());
    public volatile Set<Throwable> a;
    public volatile int b;

    static {
        AbstractC2177551A3y abstractC2177551A3y;
        try {
            final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(C1A40.class, Set.class, "a");
            final AtomicIntegerFieldUpdater atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(C1A40.class, "b");
            abstractC2177551A3y = new AbstractC2177551A3y(atomicReferenceFieldUpdaterNewUpdater, atomicIntegerFieldUpdaterNewUpdater) { // from class: X.1A3x
                public final AtomicReferenceFieldUpdater<C1A40, Set<Throwable>> LIZ;
                public final AtomicIntegerFieldUpdater<C1A40> LIZIZ;

                @Override // X.AbstractC2177551A3y
                public final int LIZIZ(C1A40 c1a40) {
                    return this.LIZIZ.decrementAndGet(c1a40);
                }

                {
                    this.LIZ = atomicReferenceFieldUpdaterNewUpdater;
                    this.LIZIZ = atomicIntegerFieldUpdaterNewUpdater;
                }

                @Override // X.AbstractC2177551A3y
                public final void LIZ(C1A40 c1a40, Set set) {
                    AtomicReferenceFieldUpdater<C1A40, Set<Throwable>> atomicReferenceFieldUpdater = this.LIZ;
                    while (!atomicReferenceFieldUpdater.compareAndSet(c1a40, null, set) && atomicReferenceFieldUpdater.get(c1a40) == null) {
                    }
                }
            };
            th = null;
        } catch (Throwable th) {
            th = th;
            abstractC2177551A3y = new AbstractC2177551A3y() { // from class: X.1A3z
                @Override // X.AbstractC2177551A3y
                public final int LIZIZ(C1A40 c1a40) {
                    int i;
                    synchronized (c1a40) {
                        c1a40.b--;
                        i = c1a40.b;
                    }
                    return i;
                }

                @Override // X.AbstractC2177551A3y
                public final void LIZ(C1A40 c1a40, Set set) {
                    synchronized (c1a40) {
                        if (c1a40.a == null) {
                            c1a40.a = set;
                        }
                    }
                }
            };
        }
        c = abstractC2177551A3y;
        if (th != null) {
            d.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    public C1A40(int i) {
        this.b = i;
    }
}
