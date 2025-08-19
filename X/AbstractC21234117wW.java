package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.17wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21234117wW {
    public boolean LIZ;
    public final ReentrantReadWriteLock LIZIZ = new ReentrantReadWriteLock();
    public final List<AbstractC21234117wW> LIZJ = new ArrayList();

    public abstract void LIZLLL();

    public abstract void onEvent(AbstractC21235117wg abstractC21235117wg);

    public final void LIZ() {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = this.LIZIZ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (!this.LIZ) {
                LIZLLL();
                this.LIZ = true;
                C21235017wf c21235017wf = new C21235017wf(this);
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((AbstractC21234117wW) it.next()).onEvent(c21235017wf);
                }
                ((ArrayList) this.LIZJ).clear();
                return;
            }
            throw new IllegalStateException("Node is destroyed");
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
