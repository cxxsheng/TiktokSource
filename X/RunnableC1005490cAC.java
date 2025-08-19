package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0cAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1005490cAC implements Runnable {
    public CallbackRunnable _d_p;
    public final C1005410cA4 a;
    public final Function1<RunnableC1005490cAC, Unit> b;
    public int c;
    public volatile boolean d;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.invoke(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC1005490cAC(C1005410cA4 pollingConfig, Function1<? super RunnableC1005490cAC, Unit> block) {
        int iCoerceAtLeast;
        Intrinsics.checkNotNullParameter(pollingConfig, "pollingConfig");
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = pollingConfig;
        this.b = block;
        Integer numLIZ = pollingConfig.LIZ();
        if (numLIZ != null) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(numLIZ.intValue(), 0);
        } else {
            iCoerceAtLeast = 1000;
        }
        this.c = iCoerceAtLeast;
    }
}
