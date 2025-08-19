package X;

import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.13wY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractRunnableC20215113wY implements IRequest, Runnable, Comparable<IRequest> {
    public CallbackRunnable _d_p;
    public int mSequence;
    public final AtomicBoolean mStarted = new AtomicBoolean(false);
    public final AtomicBoolean mCanceled = new AtomicBoolean(false);
    public int mDelayTime = 0;

    public boolean needTryLocal() {
        return false;
    }

    public boolean run4Local() {
        return false;
    }

    public int getDelayTime() {
        return this.mDelayTime;
    }

    public void cancel() {
        this.mCanceled.compareAndSet(false, true);
    }

    public boolean isCanceled() {
        return this.mCanceled.get();
    }

    public AbstractRunnableC20215113wY setSequence(int i) {
        this.mSequence = i;
        return this;
    }
}
