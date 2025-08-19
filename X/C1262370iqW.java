package X;

import Y.ACallableS414S0100000_27;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262370iqW implements InterfaceC1262360iqV {
    public final InterfaceC1262360iqV LIZ;
    public final AtomicInteger LIZIZ = new AtomicInteger();
    public volatile ScheduledFuture<?> LIZJ;
    public long LIZLLL;
    public long LJ;

    @Override // X.InterfaceC1262360iqV
    public final C969020bDN LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1262360iqV
    public final int getPriority() {
        return this.LIZ.getPriority();
    }

    @Override // X.InterfaceC1262360iqV
    public final IMemoryMonitor.Type getType() {
        return this.LIZ.getType();
    }

    @Override // X.InterfaceC1262360iqV
    public final void report() {
        this.LIZ.report();
    }

    @Override // X.InterfaceC1262360iqV
    public final void stop() {
        LIZ(false);
    }

    @Override // X.InterfaceC1262360iqV
    public final void start(String str) {
        LIZIZ(str);
    }

    @Override // X.InterfaceC1262360iqV
    public final boolean isEnable(String str) {
        return this.LIZ.isEnable(str);
    }

    public C1262370iqW(InterfaceC1262360iqV interfaceC1262360iqV) {
        this.LIZ = interfaceC1262360iqV;
    }

    @Override // X.InterfaceC1262360iqV
    public final boolean LIZ(boolean z) {
        int iMax;
        int iMax2;
        ScheduledFuture<?> scheduledFuture = this.LIZJ;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z) {
            long j = this.LJ;
            if (LIZJ() == null) {
                iMax = 0;
            } else {
                iMax = Math.max(LIZJ().LIZJ(), 100);
            }
            if (j > iMax) {
                if (LIZJ() == null) {
                    iMax2 = 0;
                } else {
                    iMax2 = Math.max(LIZJ().LIZJ(), 100);
                }
                long jMax = Math.max(iMax2, this.LJ - 500);
                this.LJ = jMax;
                long j2 = (this.LIZLLL + jMax) - jCurrentTimeMillis;
                if (j2 > 0) {
                    scheduledFuture.cancel(false);
                    this.LIZJ = ThreadPoolHelper.getScheduledExecutor().schedule(new ACallableS414S0100000_27(this, 27), j2, TimeUnit.MILLISECONDS);
                    return false;
                }
            }
        }
        scheduledFuture.cancel(false);
        this.LIZJ = null;
        if (this.LIZIZ.decrementAndGet() == 0) {
            this.LIZ.stop();
            if (this.LIZJ != null) {
                this.LIZJ.cancel(false);
                this.LIZJ = null;
            }
        }
        int i = this.LIZIZ.get();
        if (i < 0) {
            this.LIZIZ.compareAndSet(i, 0);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1262360iqV
    public final boolean LIZIZ(String str) {
        int iMin;
        int iMin2 = 0;
        if (LIZJ() == null) {
            return false;
        }
        int i = this.LIZIZ.get();
        if (i < 0) {
            this.LIZIZ.compareAndSet(i, 0);
        }
        ScheduledFuture<?> scheduledFuture = this.LIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            if (scheduledFuture.cancel(false)) {
                long j = this.LJ;
                if (LIZJ() == null) {
                    iMin = 0;
                } else {
                    iMin = Math.min(1800000, LIZJ().LIZIZ());
                }
                if (j < iMin) {
                    if (LIZJ() != null) {
                        iMin2 = Math.min(1800000, LIZJ().LIZIZ());
                    }
                    this.LJ = Math.min(iMin2, this.LJ + 1000);
                }
                this.LIZJ = ThreadPoolHelper.getScheduledExecutor().schedule(new ACallableS414S0100000_27(this, 27), (this.LJ + this.LIZLLL) - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
                return true;
            }
            return true;
        }
        int i2 = this.LIZIZ.get();
        if (i2 < 0) {
            this.LIZIZ.compareAndSet(i2, 0);
        }
        if (this.LIZIZ.getAndIncrement() == 0) {
            this.LIZ.start(str);
        }
        this.LIZLLL = jCurrentTimeMillis;
        if (LIZJ() != null) {
            iMin2 = Math.min(LIZJ().LIZIZ(), Math.max(LIZJ().LIZ(), LIZJ().LIZJ()));
        }
        this.LJ = iMin2;
        this.LIZJ = ThreadPoolHelper.getScheduledExecutor().schedule(new ACallableS414S0100000_27(this, 27), this.LJ, TimeUnit.MILLISECONDS);
        return true;
    }
}
