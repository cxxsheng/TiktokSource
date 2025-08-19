package X;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.1Hzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380211Hzk {
    public final ReentrantReadWriteLock.WriteLock LIZ;
    public final ReentrantReadWriteLock.ReadLock LIZIZ;
    public final C2380221Hzl LIZJ;

    public C2380211Hzk() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZ = reentrantReadWriteLock.writeLock();
        this.LIZIZ = reentrantReadWriteLock.readLock();
        this.LIZJ = new C2380221Hzl();
    }

    public final int LIZ() {
        this.LIZIZ.lock();
        try {
            return this.LIZJ.LIZLLL;
        } finally {
            this.LIZIZ.unlock();
        }
    }

    public final void LIZIZ(int i, byte[] bArr) {
        if (i >= 0 && i <= bArr.length) {
            if (bArr.length != 0 && i != 0) {
                this.LIZ.lock();
                try {
                    this.LIZJ.LIZLLL(i, bArr);
                    return;
                } finally {
                    this.LIZ.unlock();
                }
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
