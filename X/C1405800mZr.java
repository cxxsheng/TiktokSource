package X;

import Y.AObjectS508S0100000_29;
import com.bytedance.ies.ezdatanode.state.DataNodeState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405800mZr implements InterfaceC1406080maJ, InterfaceC1406030maE {
    public final String LIZ;
    public final ReentrantReadWriteLock LIZIZ;
    public volatile DataNodeState LIZJ;
    public final List<InterfaceC1406050maG> LIZLLL;

    @Override // X.InterfaceC1406030maE
    public final void LIZJ() {
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            LJI(new AObjectS508S0100000_29(this, 7), DataNodeState.IDLE);
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1406030maE
    public final void LJIIJ() {
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            LJI(new AObjectS508S0100000_29(this, 6), DataNodeState.LOADING);
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final void finish() {
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            LJI(null, DataNodeState.FINISHED);
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final boolean isFinished() {
        boolean z;
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            if (this.LIZJ != DataNodeState.FINISHED) {
                z = false;
            } else {
                z = true;
            }
            return z;
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final boolean isIdle() {
        boolean z;
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            if (this.LIZJ != DataNodeState.IDLE) {
                z = false;
            } else {
                z = true;
            }
            return z;
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final boolean isLoading() {
        boolean z;
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            if (this.LIZJ != DataNodeState.LOADING) {
                z = false;
            } else {
                z = true;
            }
            return z;
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final void reset() {
        ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
        lock.lock();
        try {
            LJI(null, DataNodeState.IDLE);
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final void LJFF(InterfaceC1406050maG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.add(listener);
    }

    public C1405800mZr(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = new ReentrantReadWriteLock();
        this.LIZJ = DataNodeState.IDLE;
        List<InterfaceC1406050maG> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.LIZLLL = listSynchronizedList;
    }

    public final boolean LJI(Function0<Boolean> function0, DataNodeState newState) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(newState, "newState");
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
        if (function0 != null) {
            try {
                if (!function0.invoke().booleanValue()) {
                    int i3 = 0;
                    return false;
                }
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
        if (this.LIZJ == newState) {
            for (int i4 = 0; i4 < readHoldCount; i4++) {
                lock.lock();
            }
            writeLock.unlock();
            return false;
        }
        DataNodeState dataNodeState = this.LIZJ;
        this.LIZJ = newState;
        while (i < readHoldCount) {
            lock.lock();
            i++;
        }
        writeLock.unlock();
        Iterator<T> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            ((InterfaceC1406050maG) it.next()).LIZ(this.LIZ, dataNodeState, newState);
        }
        return true;
    }
}
