package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC362570E3g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public RunnableC362570E3g(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.a.invoke();
    }
}
