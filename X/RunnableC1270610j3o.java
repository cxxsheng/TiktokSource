package X;

import com.bytedance.dataplatform.Worker;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0j3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1270610j3o implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ ClientDataSource b;
    public final /* synthetic */ ClientGroup c;
    public final /* synthetic */ C1270520j3f d;

    @Override // java.lang.Runnable
    public final void run() {
        Worker.run(new Runnable() { // from class: X.0j3p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC1270610j3o runnableC1270610j3o = this.a;
                runnableC1270610j3o.d.LJII.LIZIZ(runnableC1270610j3o.a, runnableC1270610j3o.b, runnableC1270610j3o.c.LIZ);
            }
        });
    }

    public RunnableC1270610j3o(C1270520j3f c1270520j3f, String str, ClientDataSource clientDataSource, ClientGroup clientGroup) {
        this.d = c1270520j3f;
        this.a = str;
        this.b = clientDataSource;
        this.c = clientGroup;
    }
}
