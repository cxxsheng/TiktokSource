package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06EL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06EL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public C06EL(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.a.invoke();
    }
}
