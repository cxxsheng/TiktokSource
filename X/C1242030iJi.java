package X;

import O.O;
import X.AnonymousClass0268;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242030iJi<T extends AnonymousClass0268<T>> {
    public final ConcurrentHashMap<String, C1242040iJj<T>> LIZ = new ConcurrentHashMap<>();
    public long LIZIZ;
    public final long LIZJ;

    public final synchronized void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LIZIZ < this.LIZJ * 1000) {
            return;
        }
        this.LIZIZ = jCurrentTimeMillis;
        for (Map.Entry<String, C1242040iJj<T>> entry : this.LIZ.entrySet()) {
            String key = entry.getKey();
            C1242040iJj<T> value = entry.getValue();
            if (value.LIZIZ.writeLock().tryLock()) {
                try {
                    C1242050iJk<T> c1242050iJk = value.LIZ;
                    if (c1242050iJk != null) {
                        if (c1242050iJk.LIZ(jCurrentTimeMillis)) {
                            value.LIZ = null;
                        } else {
                            while (true) {
                                C1242050iJk<T> c1242050iJk2 = c1242050iJk.LIZ;
                                if (c1242050iJk2 == null) {
                                    break;
                                }
                                if (c1242050iJk2.LIZ(jCurrentTimeMillis)) {
                                    c1242050iJk.LIZ = null;
                                    break;
                                }
                                c1242050iJk = c1242050iJk2;
                            }
                        }
                    }
                } finally {
                    value.LIZIZ.writeLock().unlock();
                }
            }
            if (value.LIZ == null) {
                this.LIZ.remove(key);
            }
        }
        C1235250i8m.LIZIZ("ConcurrentLogbookHolder", "clearExpired");
    }

    public C1242030iJi(long j) {
        this.LIZJ = j;
    }

    /* JADX WARN: Finally extract failed */
    public final synchronized void LIZ(T t2) {
        int readHoldCount;
        C1242040iJj<T> c1242040iJj = this.LIZ.get(t2.LIZ);
        if (c1242040iJj != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = c1242040iJj.LIZIZ;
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
                c1242040iJj.LIZ(t2);
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        } else {
            C1242040iJj<T> c1242040iJj2 = new C1242040iJj<>();
            c1242040iJj2.LIZ = new C1242050iJk<>(null, t2);
            this.LIZ.put(t2.LIZ, c1242040iJj2);
        }
        new StringBuilder();
        C1235250i8m.LIZIZ("ConcurrentLogbookHolder", O.C("addLog:", t2.LIZ));
    }

    public final List<T> LIZJ(String str) {
        for (Map.Entry<String, C1242040iJj<T>> entry : this.LIZ.entrySet()) {
            String key = entry.getKey();
            C1242040iJj<T> value = entry.getValue();
            if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) str, false, 2, (Object) null)) {
                ReentrantReadWriteLock.ReadLock lock = value.LIZIZ.readLock();
                lock.lock();
                try {
                    List<T> listLIZIZ = value.LIZIZ();
                    lock.unlock();
                    if (!listLIZIZ.isEmpty()) {
                        StringBuilder sb = new StringBuilder("getRelateLog:");
                        sb.append(str);
                        sb.append(", answer is ");
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                        Iterator<T> it = listLIZIZ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((AnonymousClass0268) it.next()).LJ);
                        }
                        sb.append(arrayList);
                        C1235250i8m.LIZIZ("ConcurrentLogbookHolder", sb.toString());
                    }
                    LIZIZ();
                    return listLIZIZ;
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            }
        }
        LIZIZ();
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
