package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractRunnableC1267520iyp implements Runnable {
    public CallbackRunnable _d_p;
    public final long mInitialDelay;
    public boolean mIsLoop;
    public long mLoopInterval;

    public final long getInitialDelay() {
        return this.mInitialDelay;
    }

    public final long getLoopInterval() {
        return this.mLoopInterval;
    }

    public final boolean isLoop() {
        return this.mIsLoop;
    }

    public AbstractRunnableC1267520iyp() {
        this(0L);
    }

    public AbstractRunnableC1267520iyp(long j) {
        this(j, 0L);
    }

    public AbstractRunnableC1267520iyp(long j, long j2) {
        this.mInitialDelay = j;
        this.mLoopInterval = j2;
        if (j2 > 0) {
            this.mIsLoop = true;
        }
    }
}
