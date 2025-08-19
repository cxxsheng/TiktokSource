package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final /* synthetic */ class RunnableC1700160uEd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;

    public RunnableC1700160uEd(Function0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        this.a.invoke();
    }
}
