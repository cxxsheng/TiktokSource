package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2334061GHx implements Runnable, Comparable<RunnableC2334061GHx> {
    public CallbackRunnable _d_p;
    public final long a;
    public final Runnable b;
    public final int c;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }

    @Override // java.lang.Comparable
    public final int compareTo(RunnableC2334061GHx runnableC2334061GHx) {
        RunnableC2334061GHx s1 = runnableC2334061GHx;
        Intrinsics.checkNotNullParameter(s1, "s1");
        int iCompare = Intrinsics.compare(this.c, s1.c);
        if (iCompare == 0) {
            return Intrinsics.compare(this.a, s1.a);
        }
        return iCompare;
    }

    public RunnableC2334061GHx(int i, long j, C0JZF runnable, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.a = j;
        this.b = runnable;
        this.c = i;
    }
}
