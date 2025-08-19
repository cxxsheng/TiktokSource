package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractRunnableC1560600qbX implements Runnable, Comparable<AbstractRunnableC1560600qbX> {
    public CallbackRunnable _d_p;
    public final int a;
    public final C1560700qbh b;

    @Override // java.lang.Comparable
    public final int compareTo(AbstractRunnableC1560600qbX abstractRunnableC1560600qbX) {
        int i = this.a;
        int i2 = abstractRunnableC1560600qbX.a;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return 0;
    }

    public AbstractRunnableC1560600qbX(int i, C1560700qbh c1560700qbh) {
        this.a = i;
        this.b = c1560700qbh;
    }
}
