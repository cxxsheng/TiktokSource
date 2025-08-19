package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.1DjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268111DjK<TResult> {
    public static final Executor LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static final ExecutorC783520Uhf LJFF = new ExecutorC783520Uhf();
    public TResult LIZ;
    public boolean LIZIZ;
    public final Object LIZJ = new Object();
    public List<InterfaceC2268151DjO<TResult, Void>> LIZLLL = new ArrayList();

    public final boolean LIZJ() {
        boolean z;
        synchronized (this.LIZJ) {
            z = this.LIZIZ;
        }
        return z;
    }

    public final void LJ() {
        synchronized (this.LIZJ) {
            if (this.LIZIZ) {
                return;
            }
            this.LIZIZ = true;
            this.LIZJ.notifyAll();
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        synchronized (this.LIZJ) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC2268151DjO) it.next()).LIZ(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.LIZLLL = null;
        }
    }

    public static <TResult> C2268111DjK<TResult> LIZ(final Callable<TResult> callable, Executor executor) {
        final C2268111DjK<TResult> c2268111DjK = new C2268111DjK<>();
        try {
            executor.execute(new Runnable() { // from class: X.1DjN
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r2v0, types: [TResult, java.lang.Object] */
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    try {
                        C2268111DjK c2268111DjK2 = this.a;
                        ?? Call = callable.call();
                        synchronized (c2268111DjK2.LIZJ) {
                            if (c2268111DjK2.LIZIZ) {
                                return;
                            }
                            c2268111DjK2.LIZIZ = true;
                            c2268111DjK2.LIZ = Call;
                            c2268111DjK2.LIZJ.notifyAll();
                            c2268111DjK2.LIZLLL();
                        }
                    } catch (Exception unused) {
                        this.a.LJ();
                    }
                }
            });
            return c2268111DjK;
        } catch (Exception unused) {
            c2268111DjK.LJ();
            return c2268111DjK;
        }
    }

    public final void LIZIZ(final InterfaceC2268151DjO interfaceC2268151DjO, final ExecutorC783520Uhf executorC783520Uhf) {
        boolean zLIZJ;
        final C2268111DjK c2268111DjK = new C2268111DjK();
        synchronized (this.LIZJ) {
            zLIZJ = LIZJ();
            if (!zLIZJ) {
                ((ArrayList) this.LIZLLL).add(new InterfaceC2268151DjO<Object, Void>() { // from class: X.1DjL
                    @Override // X.InterfaceC2268151DjO
                    public final void LIZ(C2268111DjK c2268111DjK2) {
                        C2268111DjK c2268111DjK3 = this;
                        C2268111DjK c2268111DjK4 = c2268111DjK;
                        InterfaceC2268151DjO interfaceC2268151DjO2 = interfaceC2268151DjO;
                        Executor executor = executorC783520Uhf;
                        c2268111DjK3.getClass();
                        try {
                            executor.execute(new RunnableC2268131DjM(interfaceC2268151DjO2, c2268111DjK2, c2268111DjK4));
                        } catch (Exception unused) {
                            c2268111DjK4.LJ();
                        }
                    }
                });
            }
        }
        if (zLIZJ) {
            try {
                executorC783520Uhf.execute(new RunnableC2268131DjM(interfaceC2268151DjO, this, c2268111DjK));
            } catch (Exception unused) {
                c2268111DjK.LJ();
            }
        }
    }
}
