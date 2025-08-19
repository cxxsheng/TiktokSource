package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1241450iIm<R> implements Runnable {
    public CallbackRunnable _d_p;
    public final Function0<? extends R> a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invoke();
    }

    public RunnableC1241450iIm(String key, Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = block;
    }
}
