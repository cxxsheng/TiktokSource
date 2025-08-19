package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.14Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20290914Ky<R> implements InterfaceC845070Wyk<R> {
    public R LIZLLL;
    public final AtomicInteger LIZ = new AtomicInteger();
    public final AtomicInteger LIZIZ = new AtomicInteger();
    public final AtomicInteger LIZJ = new AtomicInteger();
    public int LJ = 1;

    public abstract R LIZJ();

    public final boolean LIZ() {
        if (this.LIZIZ.get() >= this.LIZ.get() && this.LIZIZ.get() > 0) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        synchronized (this) {
            while (!LIZ()) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.bas186", "wafofin2", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.InterfaceC845070Wyk
    public final R doWork() {
        boolean z;
        while (true) {
            int i = this.LIZ.get();
            if (i >= this.LJ) {
                z = false;
                break;
            }
            if (this.LIZ.compareAndSet(i, i + 1)) {
                z = true;
                break;
            }
        }
        if (z) {
            this.LIZJ.compareAndSet(0, 1);
            this.LIZLLL = LIZJ();
            synchronized (this) {
                this.LIZIZ.incrementAndGet();
                notifyAll();
            }
            LIZ();
            return this.LIZLLL;
        }
        return null;
    }

    public String toString() {
        boolean z;
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(", isStarted=");
        if (this.LIZ.get() > 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", isFinished=");
        sb.append(LIZ());
        sb.append(", isCanceled=");
        sb.append(false);
        sb.append(", result=");
        R r = this.LIZLLL;
        if (r == null) {
            strRelease = "null";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(r.getClass().getSimpleName());
            sb2.append("@");
            sb2.append(Integer.toHexString(r.hashCode()));
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
