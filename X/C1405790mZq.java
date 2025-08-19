package X;

import com.bytedance.ies.ezdatanode.state.DataNodeState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405790mZq implements InterfaceC1406080maJ {
    public final String LIZ;
    public final List<InterfaceC1405990maA> LIZIZ;
    public final ReentrantReadWriteLock LIZJ;
    public volatile DataNodeState LIZLLL;
    public final List<InterfaceC1406050maG> LJ;

    public final void LJI() {
        ReentrantReadWriteLock.ReadLock lock = this.LIZJ.readLock();
        lock.lock();
        try {
            LJIIIZ(null, LJIIIIZZ());
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final boolean isFinished() {
        boolean z;
        ReentrantReadWriteLock.ReadLock lock = this.LIZJ.readLock();
        lock.lock();
        try {
            LJI();
            if (this.LIZLLL != DataNodeState.FINISHED) {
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
        ReentrantReadWriteLock.ReadLock lock = this.LIZJ.readLock();
        lock.lock();
        try {
            LJI();
            if (this.LIZLLL != DataNodeState.IDLE) {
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
        ReentrantReadWriteLock.ReadLock lock = this.LIZJ.readLock();
        lock.lock();
        try {
            LJI();
            if (this.LIZLLL != DataNodeState.LOADING) {
                z = false;
            } else {
                z = true;
            }
            return z;
        } finally {
            lock.unlock();
        }
    }

    public final DataNodeState LJIIIIZZ() {
        List<InterfaceC1405990maA> list = this.LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC1405990maA) it.next()).isFinished()) {
                    List<InterfaceC1405990maA> list2 = this.LIZIZ;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((InterfaceC1405990maA) it2.next()).isLoading()) {
                                return DataNodeState.LOADING;
                            }
                        }
                    }
                    List<InterfaceC1405990maA> list3 = this.LIZIZ;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator<T> it3 = list3.iterator();
                        while (it3.hasNext()) {
                            if (!(!((InterfaceC1405990maA) it3.next()).isIdle())) {
                                return DataNodeState.IDLE;
                            }
                        }
                    }
                    return DataNodeState.PAUSED;
                }
            }
        }
        return DataNodeState.FINISHED;
    }

    @Override // X.InterfaceC1405990maA
    public final void finish() {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = this.LIZJ;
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
            Iterator<T> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC1405990maA) it.next()).finish();
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final void reset() {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = this.LIZJ;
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
            Iterator<T> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC1405990maA) it.next()).reset();
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // X.InterfaceC1405990maA
    public final void LJFF(InterfaceC1406050maG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ.add(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1405790mZq(String tag, List<? extends InterfaceC1405990maA> subNodeStateList) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subNodeStateList, "subNodeStateList");
        this.LIZ = tag;
        this.LIZIZ = subNodeStateList;
        this.LIZJ = new ReentrantReadWriteLock();
        this.LIZLLL = DataNodeState.IDLE;
        List<InterfaceC1406050maG> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.LJ = listSynchronizedList;
        Iterator it = subNodeStateList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1405990maA) it.next()).LJFF(new InterfaceC1406050maG() { // from class: X.0ma9
                @Override // X.InterfaceC1406050maG
                public final void LIZ(String tag2, DataNodeState prevState, DataNodeState curState) {
                    Intrinsics.checkNotNullParameter(tag2, "tag");
                    Intrinsics.checkNotNullParameter(prevState, "prevState");
                    Intrinsics.checkNotNullParameter(curState, "curState");
                    this.LIZ.LJI();
                }
            });
        }
    }

    public final boolean LJIIIZ(Function0<Boolean> function0, DataNodeState newState) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(newState, "newState");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LIZJ;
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
        if (this.LIZLLL == newState) {
            for (int i4 = 0; i4 < readHoldCount; i4++) {
                lock.lock();
            }
            writeLock.unlock();
            return false;
        }
        DataNodeState dataNodeState = this.LIZLLL;
        this.LIZLLL = newState;
        while (i < readHoldCount) {
            lock.lock();
            i++;
        }
        writeLock.unlock();
        Iterator<T> it = this.LJ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1406050maG) it.next()).LIZ(this.LIZ, dataNodeState, newState);
        }
        return true;
    }
}
