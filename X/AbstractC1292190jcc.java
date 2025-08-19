package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0jcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1292190jcc<K, V> {
    public final ConcurrentHashMap<String, C1292200jcd> LIZ = new ConcurrentHashMap<>();
    public final String LIZIZ = "not_support";
    public final String LIZJ = "not_pending";

    public final void LIZ(String str) {
        C1292200jcd c1292200jcdRemove = this.LIZ.remove(str);
        if (c1292200jcdRemove != null) {
            ReentrantLock reentrantLock = c1292200jcdRemove.LIZ;
            reentrantLock.lock();
            try {
                c1292200jcdRemove.LIZIZ.signalAll();
                reentrantLock.unlock();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((C1292180jcb) this).LJ);
                sb.append(": remove pending cache lock for ");
                sb.append(str);
                StringBuilderCache.release(sb);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }
}
