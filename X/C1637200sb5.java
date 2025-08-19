package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0sb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637200sb5 {
    public static volatile C1637200sb5 LIZIZ;
    public final Map<String, ReentrantLock> LIZ = new LinkedHashMap();

    public static C1637200sb5 LIZ() {
        if (LIZIZ == null) {
            synchronized (C1637200sb5.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1637200sb5();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(String str) {
        ReentrantLock reentrantLock;
        synchronized (this.LIZ) {
            reentrantLock = (ReentrantLock) ((LinkedHashMap) this.LIZ).get(str);
        }
        if (reentrantLock != null) {
            reentrantLock.unlock();
            return;
        }
        throw new IllegalStateException("lock not found");
    }
}
