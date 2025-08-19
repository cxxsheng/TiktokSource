package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.13Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20040313Mo {
    public final int LIZ;

    public abstract void LIZJ(int i);

    public abstract boolean LIZLLL();

    public abstract boolean LJ(long j, TimeUnit timeUnit);

    public abstract void LJFF(int i);

    public int LIZIZ() {
        return this.LIZ;
    }

    public AbstractC20040313Mo(int i) {
        this.LIZ = i;
    }

    public static AbstractC20040313Mo LIZ(final int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create ABLock type: ");
            sb.append(i);
            TTVideoEngineLog.i("ABLock", StringBuilderCache.release(sb));
        }
        if (i == 0) {
            return new AbstractC20040313Mo(i) { // from class: X.13Mq
                public final ReentrantLock LIZIZ = new ReentrantLock();

                @Override // X.AbstractC20040313Mo
                public final boolean LIZLLL() {
                    return this.LIZIZ.tryLock();
                }

                @Override // X.AbstractC20040313Mo
                public final void LIZJ(int i2) {
                    this.LIZIZ.lock();
                }

                @Override // X.AbstractC20040313Mo
                public final void LJFF(int i2) {
                    this.LIZIZ.unlock();
                }

                @Override // X.AbstractC20040313Mo
                public final boolean LJ(long j, TimeUnit timeUnit) {
                    return this.LIZIZ.tryLock(j, timeUnit);
                }
            };
        }
        if (i == 1) {
            return new AbstractC20040313Mo(i) { // from class: X.12si
                @Override // X.AbstractC20040313Mo
                public final void LIZJ(int i2) {
                }

                @Override // X.AbstractC20040313Mo
                public final boolean LIZLLL() {
                    return true;
                }

                @Override // X.AbstractC20040313Mo
                public final boolean LJ(long j, TimeUnit timeUnit) {
                    return true;
                }

                @Override // X.AbstractC20040313Mo
                public final void LJFF(int i2) {
                }
            };
        }
        if (i == 2) {
            return new AbstractC20040313Mo(i) { // from class: X.12sh
                public final ReentrantReadWriteLock.ReadLock LIZIZ;
                public final ReentrantReadWriteLock.WriteLock LIZJ;

                @Override // X.AbstractC20040313Mo
                public final boolean LIZLLL() {
                    return this.LIZIZ.tryLock();
                }

                {
                    ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
                    this.LIZIZ = reentrantReadWriteLock.readLock();
                    this.LIZJ = reentrantReadWriteLock.writeLock();
                }

                @Override // X.AbstractC20040313Mo
                public final void LIZJ(int i2) {
                    if (i2 == 1) {
                        this.LIZIZ.lock();
                    } else {
                        if (i2 != 2) {
                            return;
                        }
                        this.LIZJ.lock();
                    }
                }

                @Override // X.AbstractC20040313Mo
                public final void LJFF(int i2) {
                    if (i2 == 1) {
                        this.LIZIZ.unlock();
                    } else {
                        if (i2 != 2) {
                            return;
                        }
                        this.LIZJ.unlock();
                    }
                }

                @Override // X.AbstractC20040313Mo
                public final boolean LJ(long j, TimeUnit timeUnit) {
                    return this.LIZIZ.tryLock(j, timeUnit);
                }
            };
        }
        final int i2 = 0;
        return new AbstractC20040313Mo(i2) { // from class: X.13Mq
            public final ReentrantLock LIZIZ = new ReentrantLock();

            @Override // X.AbstractC20040313Mo
            public final boolean LIZLLL() {
                return this.LIZIZ.tryLock();
            }

            @Override // X.AbstractC20040313Mo
            public final void LIZJ(int i22) {
                this.LIZIZ.lock();
            }

            @Override // X.AbstractC20040313Mo
            public final void LJFF(int i22) {
                this.LIZIZ.unlock();
            }

            @Override // X.AbstractC20040313Mo
            public final boolean LJ(long j, TimeUnit timeUnit) {
                return this.LIZIZ.tryLock(j, timeUnit);
            }
        };
    }
}
