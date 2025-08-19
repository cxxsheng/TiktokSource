package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.14cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20347614cp implements Runnable {
    public static final /* synthetic */ int d = 0;
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final Function0<Unit> b;
    public boolean c;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.c) {
            this.a.run();
            this.b.invoke();
        }
    }

    public RunnableC20347614cp(Runnable runnable, Function0 function0) {
        this.a = runnable;
        this.b = function0;
    }
}
