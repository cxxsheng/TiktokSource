package X;

import com.bytedance.frameworks.baselib.network.asynctask.NetworkAsyncTaskType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1A5D, reason: invalid class name */
/* loaded from: classes41.dex */
public abstract class C1A5D implements Runnable {
    public CallbackRunnable _d_p;
    public long mInitialDelay;
    public long mLoopInterval;
    public NetworkAsyncTaskType mTaskType;
    public TimeUnit mTimeUnit;

    public long getInitialDelay() {
        return this.mInitialDelay;
    }

    public long getLoopInterval() {
        return this.mLoopInterval;
    }

    public NetworkAsyncTaskType getTaskType() {
        return this.mTaskType;
    }

    public TimeUnit getTimeUnit() {
        return this.mTimeUnit;
    }

    public boolean isLoop() {
        if (this.mLoopInterval > 0) {
            return true;
        }
        return false;
    }

    public C1A5D() {
        this.mTimeUnit = TimeUnit.MILLISECONDS;
    }

    public void setTaskType(NetworkAsyncTaskType networkAsyncTaskType) {
        this.mTaskType = networkAsyncTaskType;
    }

    public C1A5D(long j) {
        this.mTimeUnit = TimeUnit.MILLISECONDS;
        this.mLoopInterval = j;
    }

    public C1A5D(long j, long j2) {
        this(j2);
        this.mInitialDelay = j;
    }

    public C1A5D(long j, long j2, TimeUnit timeUnit) {
        this(j, j2);
        this.mTimeUnit = timeUnit;
    }
}
