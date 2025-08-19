package X;

import com.bytedance.ies.fluent2.util.FluentExecutors;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AE2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AE2 {
    public static final C1AE2 LIZ = new C1AE2();
    public static final Executor LIZIZ = (Executor) FluentExecutors.LIZIZ.getValue();
    public static Executor LIZJ;

    static {
        Executor executor = (Executor) FluentExecutors.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(executor, "FluentExecutors.ioExecutor");
        LIZJ = executor;
    }
}
