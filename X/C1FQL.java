package X;

import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1FQL, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FQL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1FQH a;

    @Override // java.lang.Runnable
    public final void run() {
        C1FQH c1fqh = this.a;
        if (c1fqh.c == null) {
            c1fqh.c = new CountDownTimer(c1fqh.a, C1FQH.j, this.a);
            this.a.c.start();
        }
    }

    public C1FQL(C1FQH c1fqh) {
        this.a = c1fqh;
    }
}
