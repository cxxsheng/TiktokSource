package X;

import com.facebook.imagepipeline.producers.JobScheduler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0z7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class RunnableC1887940z7V implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JobScheduler a;

    @Override // java.lang.Runnable
    public void run() {
        this.a.submitJob();
    }

    public RunnableC1887940z7V(JobScheduler jobScheduler) {
        this.a = jobScheduler;
    }
}
