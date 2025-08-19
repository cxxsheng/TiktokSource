package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K47, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K47 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public C0K47(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.a.invoke();
    }
}
