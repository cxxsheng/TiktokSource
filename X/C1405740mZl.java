package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0mZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405740mZl<T> implements InterfaceC1405840mZv, InterfaceC1405900ma1 {
    public final InterfaceC1405840mZv<T> LIZ;
    public final String LIZIZ;
    public final CoroutineScope LIZJ;
    public final List<InterfaceC1405900ma1<T>> LIZLLL;
    public final ReentrantReadWriteLock LJ;

    @Override // X.InterfaceC1405900ma1
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1405710mZi
    public final List<T> getItems() {
        ReentrantReadWriteLock.ReadLock lock = this.LJ.readLock();
        lock.lock();
        try {
            return this.LIZ.getItems();
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405710mZi
    public final int size() {
        ReentrantReadWriteLock.ReadLock lock = this.LJ.readLock();
        lock.lock();
        try {
            return this.LIZ.size();
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405840mZv
    public final void LJIIIIZZ(DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJJ(type);
    }

    public final void LJIJJ(InterfaceC1405900ma1<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.LIZLLL).add(listener);
    }

    @Override // X.InterfaceC1405710mZi
    public final T get(int i) {
        ReentrantReadWriteLock.ReadLock lock = this.LJ.readLock();
        lock.lock();
        try {
            return this.LIZ.get(i);
        } finally {
            lock.unlock();
        }
    }

    @Override // X.InterfaceC1405710mZi
    public final int indexOf(T t2) {
        ReentrantReadWriteLock.ReadLock lock = this.LJ.readLock();
        lock.lock();
        try {
            return this.LIZ.indexOf(t2);
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void LJJ(DataNodeMutationType type) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(type, "type");
        new ArrayList();
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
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
            List<T> items = this.LIZ.getItems();
            this.LIZ.LJIIIIZZ(type);
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            LJI(this.LIZIZ, new C1405640mZb(type, getItems(), items));
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIILIIL(int i, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return LJJII(i, type);
    }

    @Override // X.InterfaceC1405710mZi
    public final boolean LJIILJJIL(List<? extends T> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        return LJIIIZ(dataList, DataNodeMutationType.REMOVE, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1405840mZv
    public final boolean LJIIZILJ(T t2, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return LJJIFFI((C1402430mUQ) t2, type);
    }

    @Override // X.InterfaceC1405840mZv
    public final void LJIL(List<? extends T> dataList, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        LJIJI(dataList, type, true);
    }

    public C1405740mZl(InterfaceC1405840mZv<T> innerDataOperator, String tag) {
        Intrinsics.checkNotNullParameter(innerDataOperator, "innerDataOperator");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = innerDataOperator;
        this.LIZIZ = tag;
        this.LIZJ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()));
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LJ = new ReentrantReadWriteLock();
    }

    @Override // X.InterfaceC1405900ma1
    public final void LJI(String tag, C1405640mZb dataChangeResult) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
        DataNodeMutationType reason = dataChangeResult.getReason();
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC1405900ma1 interfaceC1405900ma1 = (InterfaceC1405900ma1) it.next();
            if (!C1405890ma0.LIZ(reason) || interfaceC1405900ma1.LIZJ()) {
                interfaceC1405900ma1.LJI(tag, dataChangeResult);
            }
        }
    }

    @Override // X.InterfaceC1405900ma1
    public final void LJIIJ(String tag, C1405940ma5 dataChangeException) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC1405900ma1 interfaceC1405900ma1 = (InterfaceC1405900ma1) it.next();
            if (!C1405890ma0.LIZ(dataChangeException.getReason()) || interfaceC1405900ma1.LIZJ()) {
                interfaceC1405900ma1.LJIIJ(tag, dataChangeException);
            }
        }
    }

    public final boolean LJJIFFI(C1402430mUQ c1402430mUQ, DataNodeMutationType type) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(type, "type");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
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
            boolean zLJIIZILJ = this.LIZ.LJIIZILJ(c1402430mUQ, type);
            if (zLJIIZILJ) {
                LJI(this.LIZIZ, new C1405640mZb(type, getItems(), CollectionsKt__CollectionsJVMKt.listOf(c1402430mUQ)));
            }
            return zLJIIZILJ;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final boolean LJJII(int i, DataNodeMutationType type) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(type, "type");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            T t2 = this.LIZ.get(i);
            boolean zLJIILIIL = this.LIZ.LJIILIIL(i, type);
            if (zLJIILIIL) {
                ArrayList arrayList = new ArrayList();
                if (t2 != null) {
                    arrayList.add(t2);
                }
                LJI(this.LIZIZ, new C1405640mZb(type, getItems(), arrayList));
            }
            return zLJIILIIL;
        } finally {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIJ(int i, C1402430mUQ c1402430mUQ, DataNodeMutationType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return LJJI(i, c1402430mUQ, type);
    }

    @Override // X.InterfaceC1405840mZv
    public final boolean LJIIIZ(List<? extends T> dataList, DataNodeMutationType type, boolean z) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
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
            boolean zLJIIIZ = this.LIZ.LJIIIZ(dataList, type, z);
            if (zLJIIIZ && z) {
                LJI(this.LIZIZ, new C1405640mZb(type, getItems(), dataList));
            }
            return zLJIIIZ;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void LJIJI(List<? extends T> dataList, DataNodeMutationType type, boolean z) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(type, "type");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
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
            this.LIZ.LJIL(dataList, type);
            if (z) {
                LJI(this.LIZIZ, new C1405640mZb(type, getItems(), dataList));
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final boolean LJJI(int i, C1402430mUQ c1402430mUQ, DataNodeMutationType type) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(type, "type");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LJ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            boolean zLJIJ = this.LIZ.LJIJ(i, c1402430mUQ, type);
            if (zLJIJ) {
                LJI(this.LIZIZ, new C1405640mZb(type, getItems(), CollectionsKt__CollectionsJVMKt.listOf(c1402430mUQ)));
            }
            return zLJIJ;
        } finally {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }
}
