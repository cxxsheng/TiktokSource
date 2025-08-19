package X;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BHS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BHS {
    public final ExecutorService LIZ;

    public C1BHS(ExecutorService executor, String logTag) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.LIZ = executor;
    }
}
