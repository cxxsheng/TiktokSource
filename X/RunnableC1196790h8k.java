package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0h8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1196790h8k implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1196770h8i<Object> a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Function0<Unit> c;

    public RunnableC1196790h8k(C1196770h8i<Object> c1196770h8i, Object obj, Function0<Unit> function0) {
        this.a = c1196770h8i;
        this.b = obj;
        this.c = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIIIZZ(this.b);
        this.c.invoke();
    }
}
