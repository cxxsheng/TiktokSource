package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC592290N4u implements Runnable {
    public CallbackRunnable _d_p;
    public final Function0<Unit> a;
    public volatile boolean b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.invoke();
    }

    public RunnableC592290N4u(Function0<Unit> once) {
        Intrinsics.checkNotNullParameter(once, "once");
        this.a = once;
    }
}
