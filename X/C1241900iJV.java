package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.logbook.collector.RecentEventType;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0iJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241900iJV {
    public static final Queue<C1241930iJY> LIZ = new LinkedList();
    public static final Queue<C1241920iJX> LIZIZ = new LinkedList();
    public static final Queue<C1241970iJc> LIZJ = new LinkedList();
    public static final ReentrantReadWriteLock LIZLLL = new ReentrantReadWriteLock();

    public static void LIZ(final String str, final RecentEventType recentEventType, final long j) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = LIZLLL;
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
            Queue<C1241930iJY> queue = LIZ;
            ((LinkedList) queue).add(new AbstractC1241980iJd(str, recentEventType, j) { // from class: X.0iJY
                public final String b;
                public final RecentEventType c;

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[t:UT]>[");
                    sb.append(this.b);
                    sb.append(' ');
                    sb.append(this.c.getStr());
                    sb.append(']');
                    return StringBuilderCache.release(sb);
                }

                {
                    super(j);
                    this.b = str;
                    this.c = recentEventType;
                }
            });
            if (((LinkedList) queue).size() > 20) {
                ((LinkedList) queue).poll();
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
