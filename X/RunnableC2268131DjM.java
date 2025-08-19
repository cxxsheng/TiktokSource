package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1DjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2268131DjM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC2268151DjO a;
    public final /* synthetic */ C2268111DjK b;
    public final /* synthetic */ C2268111DjK c;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.LIZ(this.b);
            C2268111DjK c2268111DjK = this.c;
            synchronized (c2268111DjK.LIZJ) {
                if (c2268111DjK.LIZIZ) {
                    return;
                }
                c2268111DjK.LIZIZ = true;
                c2268111DjK.LIZ = null;
                c2268111DjK.LIZJ.notifyAll();
                c2268111DjK.LIZLLL();
            }
        } catch (Exception unused) {
            this.c.LJ();
        }
    }

    public RunnableC2268131DjM(InterfaceC2268151DjO interfaceC2268151DjO, C2268111DjK c2268111DjK, C2268111DjK c2268111DjK2) {
        this.a = interfaceC2268151DjO;
        this.b = c2268111DjK;
        this.c = c2268111DjK2;
    }
}
