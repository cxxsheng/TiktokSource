package X;

import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1GG3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GG3<V> extends C1GG5<V> implements ScheduledFuture {
    public final ScheduledFuture<?> b;

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.b.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.b.getDelay(timeUnit);
    }

    @Override // X.C1GG6, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zCancel = super.cancel(z);
        if (zCancel) {
            this.b.cancel(z);
        }
        return zCancel;
    }

    public C1GG3(AbstractFuture abstractFuture, ScheduledFuture scheduledFuture) {
        super(abstractFuture);
        this.b = scheduledFuture;
    }
}
