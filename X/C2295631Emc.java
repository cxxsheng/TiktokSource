package X;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Emc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295631Emc {
    public final Function4<Integer, Integer, Integer, Boolean, Boolean> LIZ;
    public final ExecutorService LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2295631Emc(Function4<? super Integer, ? super Integer, ? super Integer, ? super Boolean, Boolean> rejectAddTask, ExecutorService executor, String name) {
        Intrinsics.checkNotNullParameter(rejectAddTask, "rejectAddTask");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = rejectAddTask;
        this.LIZIZ = executor;
        this.LIZJ = name;
    }
}
