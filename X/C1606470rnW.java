package X;

import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1606470rnW<M> {
    public final Completable LIZ;
    public Function1<? super M, Unit> LIZIZ;
    public Scheduler LIZJ;

    public final void LIZ(Function1<? super M, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.LIZIZ = function1;
    }

    public C1606470rnW(Completable onCleared, Function1 onDestroy) {
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        Intrinsics.checkNotNullParameter(onCleared, "onCleared");
        Intrinsics.checkNotNullParameter(onDestroy, "onDestroy");
        this.LIZ = onCleared;
        this.LIZIZ = onDestroy;
        this.LIZJ = schedulerMainThread;
    }
}
