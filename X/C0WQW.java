package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WQW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WQW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public C0WQW(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.a.invoke();
    }
}
