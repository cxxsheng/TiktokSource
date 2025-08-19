package X;

import com.ss.android.ugc.aweme.search.tasks.RunMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168870gPi {
    public final List<InterfaceCallableC1169830gRG<?>> LIZ;
    public final RunMode LIZIZ;

    public /* synthetic */ C1168870gPi(RunMode runMode) {
        this(new ArrayList(), runMode);
    }

    public C1168870gPi(List<InterfaceCallableC1169830gRG<?>> taskList, RunMode runMode) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        Intrinsics.checkNotNullParameter(runMode, "runMode");
        this.LIZ = taskList;
        this.LIZIZ = runMode;
    }
}
