package X;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20215213wZ extends AbstractRunnableC20215113wY {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final IRequest.Priority b;

    @Override // com.bytedance.frameworks.baselib.network.dispatcher.IRequest
    public final IRequest.Priority getPriority() {
        return this.b;
    }

    @Override // com.bytedance.frameworks.baselib.network.dispatcher.IRequest
    public final int getSequence() {
        return this.mSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a != null && !isCanceled()) {
            this.a.run();
        }
    }

    @Override // X.AbstractRunnableC20215113wY
    public final AbstractRunnableC20215113wY setSequence(int i) {
        this.mSequence = i;
        return this;
    }

    @Override // java.lang.Comparable
    public final int compareTo(IRequest iRequest) {
        IRequest iRequest2 = iRequest;
        IRequest.Priority priority = this.b;
        IRequest.Priority priority2 = iRequest2.getPriority();
        if (priority == null) {
            priority = IRequest.Priority.NORMAL;
        }
        if (priority2 == null) {
            priority2 = IRequest.Priority.NORMAL;
        }
        if (priority == priority2) {
            return this.mSequence - iRequest2.getSequence();
        }
        return priority2.ordinal() - priority.ordinal();
    }

    public C20215213wZ(String str, IRequest.Priority priority, int i, Runnable runnable) {
        this.b = priority;
        StringUtils.isEmpty(str);
        this.mDelayTime = i;
        this.a = runnable;
    }
}
