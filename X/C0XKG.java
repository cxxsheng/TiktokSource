package X;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKG {
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();

    public final void LIZ(Function0 action) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(action, "action");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LIZ;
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
            action.invoke();
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
