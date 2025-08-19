package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import rx.exceptions.Exceptions;

/* renamed from: X.1H4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356091H4q implements C1H48 {
    public final C1H48 a;
    public final C1HAL b;
    public final long c;

    @Override // X.C1H48
    public final void call() {
        if (this.b.isUnsubscribed()) {
            return;
        }
        long jLIZ = this.c - this.b.LIZ();
        if (jLIZ > 0) {
            try {
                Thread.sleep(jLIZ);
            } catch (InterruptedException e) {
                ThreadMethodProxy.currentThread().interrupt();
                Exceptions.propagate(e);
            }
        }
        if (this.b.isUnsubscribed()) {
            return;
        }
        this.a.call();
    }

    public C2356091H4q(long j, C1HAL c1hal, C1H48 c1h48) {
        this.a = c1h48;
        this.b = c1hal;
        this.c = j;
    }
}
