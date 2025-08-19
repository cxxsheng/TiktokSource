package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Gi2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC427030Gi2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0<Unit> a;

    public RunnableC427030Gi2(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invoke();
    }
}
