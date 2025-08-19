package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1620660sAP implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final long b;
    public final InterfaceC1620710sAU c;
    public final InterfaceC1620720sAV d;

    @Override // java.lang.Runnable
    public final void run() {
        this.c.LIZIZ(this.b);
        this.d.LIZ(this.b, this.a);
    }

    public RunnableC1620660sAP(String runnableName, long j, InterfaceC1620710sAU runnable, InterfaceC1620720sAV callback) {
        Intrinsics.checkNotNullParameter(runnableName, "runnableName");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = runnableName;
        this.b = j;
        this.c = runnable;
        this.d = callback;
    }
}
