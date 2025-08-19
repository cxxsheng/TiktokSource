package X;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0jcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292200jcd {
    public final ReentrantLock LIZ;
    public final Condition LIZIZ;

    public C1292200jcd() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZ = reentrantLock;
        this.LIZIZ = reentrantLock.newCondition();
    }
}
