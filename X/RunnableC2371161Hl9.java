package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Hl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class RunnableC2371161Hl9 implements Runnable, Comparable<RunnableC2371161Hl9> {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final long b;
    public final int c;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }

    @Override // java.lang.Comparable
    public final int compareTo(RunnableC2371161Hl9 runnableC2371161Hl9) {
        RunnableC2371161Hl9 runnableC2371161Hl92 = runnableC2371161Hl9;
        if (runnableC2371161Hl92 == null) {
            return 0;
        }
        int iCompare = Integer.compare(this.c, runnableC2371161Hl92.c);
        if (iCompare != 0) {
            return iCompare;
        }
        return Long.compare(this.b, runnableC2371161Hl92.b);
    }

    public RunnableC2371161Hl9(int i, long j, RunnableC2273041DrH runnableC2273041DrH) {
        this.a = runnableC2273041DrH;
        this.b = j;
        this.c = i;
    }
}
