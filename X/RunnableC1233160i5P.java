package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0i5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1233160i5P implements Runnable, Comparable<RunnableC1233160i5P> {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final long b;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }

    @Override // java.lang.Comparable
    public final int compareTo(RunnableC1233160i5P runnableC1233160i5P) {
        RunnableC1233160i5P runnableC1233160i5P2 = runnableC1233160i5P;
        if (runnableC1233160i5P2 == null) {
            return 0;
        }
        long j = this.b - runnableC1233160i5P2.b;
        if (j > 0) {
            return 1;
        }
        if (j >= 0) {
            return 0;
        }
        return -1;
    }

    public RunnableC1233160i5P(long j, Runnable runnable) {
        this.a = runnable;
        this.b = j;
    }
}
