package X;

import Y.ACallableS113S0200000_18;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.CombinedFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.ss.android.ugc.gamora.editor.next.task.ScheduleType;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TJ9, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TJ9<T> {
    public final String LIZ;
    public final ScheduleType LIZIZ;
    public final C0TJ9<?>[] LIZJ;
    public final SettableFuture<T> LIZLLL;
    public final ACallableS113S0200000_18 LJ;
    public long LJFF;
    public long LJI;
    public C0TJ6 LJII;

    public final void LIZ(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        ArrayList arrayList = new ArrayList();
        for (C0TJ9<?> c0tj9 : this.LIZJ) {
            arrayList.add(c0tj9.LIZLLL);
        }
        this.LIZLLL.LJIILIIL(new CombinedFuture(ImmutableList.copyOf((Iterable) arrayList), executor, this.LJ));
    }

    public C0TJ9(String tag, ScheduleType schedule, Callable<T> callable, C0TJ9<?>... depTasks) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(depTasks, "depTasks");
        this.LIZ = tag;
        this.LIZIZ = schedule;
        this.LIZJ = depTasks;
        this.LIZLLL = new SettableFuture<>();
        this.LJ = new ACallableS113S0200000_18(callable, this, 10);
    }
}
