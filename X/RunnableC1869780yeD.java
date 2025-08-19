package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1869780yeD implements Runnable {
    public CallbackRunnable _d_p;
    public final C1869810yeG a;
    public final Function1<String, Unit> b;
    public String c;

    @Override // java.lang.Runnable
    public final void run() {
        C1869810yeG c1869810yeG = this.a;
        if (c1869810yeG != null) {
            c1869810yeG.LIZIZ();
        }
        this.b.invoke(this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC1869780yeD(C1869810yeG c1869810yeG, Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = c1869810yeG;
        this.b = action;
    }
}
