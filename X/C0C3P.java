package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0C3P, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0C3P implements Runnable {
    public CallbackRunnable _d_p;
    public final Handler a;
    public int b;
    public final Runnable c;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 1) {
            int i2 = i - 1;
            this.b = i2;
            Handler handler = this.a;
            handler.post(new C0C3P(handler, i2, this.c));
            return;
        }
        this.c.run();
    }

    public C0C3P(Handler handler, int i, Runnable runnable) {
        this.a = handler;
        this.b = i;
        this.c = runnable;
    }
}
