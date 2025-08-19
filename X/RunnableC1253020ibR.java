package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ibR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1253020ibR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1253570icK a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Throwable c;

    public RunnableC1253020ibR(AbstractC1253570icK abstractC1253570icK, String str, Throwable th) {
        this.a = abstractC1253570icK;
        this.b = str;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a) {
            if (this.a.LIZ.remove(this.b) != null) {
                this.a.LJIIJ(this.c);
            }
        }
    }
}
