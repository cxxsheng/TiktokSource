package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0c5Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1002530c5Q implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1002540c5R a;
    public final /* synthetic */ Function0<Unit> b;

    public RunnableC1002530c5Q(C1002540c5R c1002540c5R, Function0<Unit> function0) {
        this.a = c1002540c5R;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1002540c5R c1002540c5R = this.a;
        Function0<Unit> function0 = this.b;
        synchronized (c1002540c5R) {
            if (function0 != null) {
                function0.invoke();
                c1002540c5R.LIZ = false;
            } else {
                c1002540c5R.LIZ = false;
            }
        }
    }
}
