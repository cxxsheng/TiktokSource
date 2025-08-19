package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1FQJ, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FQJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1FQG a;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.b != null) {
            ALog.d(C1FQG.j, "mInitTimerTask mCountDownTimer: cancel");
            this.a.b.cancel();
            this.a.b = null;
        }
        String str = C1FQG.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mInitTimerTask mMillisInFuture: ");
        sb.append(this.a.a);
        ALog.d(str, StringBuilderCache.release(sb));
        C1FQG c1fqg = this.a;
        c1fqg.b = new CountDownTimer(c1fqg.a, C1FQG.l, this.a);
        this.a.b.start();
    }

    public C1FQJ(C1FQG c1fqg) {
        this.a = c1fqg;
    }
}
