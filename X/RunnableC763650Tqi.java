package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Tqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC763650Tqi implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ ViewOnClickListenerC763630Tqg b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg = this.b;
            if (jCurrentTimeMillis >= viewOnClickListenerC763630Tqg.j) {
                viewOnClickListenerC763630Tqg.LIZLLL();
            }
        }
    }

    public RunnableC763650Tqi(ViewOnClickListenerC763630Tqg viewOnClickListenerC763630Tqg) {
        this.b = viewOnClickListenerC763630Tqg;
    }
}
