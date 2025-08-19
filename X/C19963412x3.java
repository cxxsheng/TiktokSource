package X;

import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12x3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19963412x3 {
    public final ScheduledFuture<?> LIZ;
    public final RunnableC19963612x5 LIZIZ;

    public C19963412x3(ScheduledFuture<?> future, RunnableC19963612x5 runnable) {
        Intrinsics.checkNotNullParameter(future, "future");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = future;
        this.LIZIZ = runnable;
    }
}
