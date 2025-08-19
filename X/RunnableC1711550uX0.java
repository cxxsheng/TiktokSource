package X;

import Y.ACallableS15S0210000_34;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0uX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1711550uX0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1725140usv a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ List<Message> c;

    public RunnableC1711550uX0(C1725140usv c1725140usv, boolean z, List<Message> list) {
        this.a = c1725140usv;
        this.b = z;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImTask.callInBackground("CheckObserver_buildTask", new ACallableS15S0210000_34(this.a, this.b, this.c, 1));
    }
}
