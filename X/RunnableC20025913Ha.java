package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20025913Ha implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public RunnableC20025913Ha(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.a.invoke();
    }
}
