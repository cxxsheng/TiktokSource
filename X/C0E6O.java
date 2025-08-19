package X;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0E6O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6O<T> {
    public final ReentrantReadWriteLock.ReadLock LIZ;
    public final ReentrantReadWriteLock.WriteLock LIZIZ;
    public final Set<T> LIZJ;

    public C0E6O() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZ = reentrantReadWriteLock.readLock();
        this.LIZIZ = reentrantReadWriteLock.writeLock();
        this.LIZJ = new LinkedHashSet();
    }
}
